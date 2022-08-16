package com.devsaar.redux_android.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.NavController
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.devsaar.redux_android.R
import com.devsaar.redux_android.adapters.SubCategoriesAdapter
import com.devsaar.redux_android.base.BaseFragment
import com.devsaar.redux_android.databinding.FragmentShoppingBinding
import com.devsaar.redux_android.enumclasses.ResponseStatus
import com.devsaar.redux_android.models.getsubcategoriesresponse.SubCategoriesData
import com.devsaar.redux_android.network.RetrofitClient
import com.devsaar.redux_android.repository.Repository
import com.devsaar.redux_android.viewmodels.GetSubCategories


class SubCategoriesFragment : BaseFragment<FragmentShoppingBinding,GetSubCategories>() {
    private lateinit var navController: NavController
    val args: SubCategoriesFragmentArgs by navArgs()
    private var categoriesList = mutableListOf<SubCategoriesData>()
    private val categoriesAdapter by lazy {
        SubCategoriesAdapter(navController,requireContext())
    }

    override fun getViewBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ) = FragmentShoppingBinding.inflate(inflater, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        init()
        setListener()

    }

    override fun init() {
        navController = findNavController()
        binding.apply {
            if (args.categoryData.name=="A&amp;E") {
                binding.tvTitle.setText("A & E")
            }
            else {
                binding.tvTitle.setText(args.categoryData.name)
            }
            rvBlogs.adapter = categoriesAdapter
            categoriesAdapter.addItems(categoriesList)
        }
        callGetSubCategoriesApi()
    }


    override fun setListener() {
        binding.apply {
            ivBack.setOnClickListener {
                navController.navigateUp()
            }
            lLayout.setOnClickListener {

            }
        }
    }

    override fun getViewModel(): Class<GetSubCategories> = GetSubCategories::class.java
    private fun callGetSubCategoriesApi() {
        setVisibility(binding.pb, binding.rvBlogs)
        if (isNetworkConnected()) {
            val service = RetrofitClient.instance?.webServices

            val repository = Repository(service!!)

            viewModel = ViewModelProvider(
                this
            )[GetSubCategories::class.java]
            viewModel.getData(
                repository,args.categoryData.term_taxonomy_id,400,1
            )

            viewModel.getSubCategoriesData.observe(viewLifecycleOwner) {
                categoriesList.clear()
                it?.apply {
                    when (status) {
                        ResponseStatus.Error.value -> {
                            setVisibility(binding.rvBlogs, binding.pb)
                            showToast(message)
                        }
                        ResponseStatus.Success.value -> {
                            setVisibility(binding.rvBlogs, binding.pb)
                            for (i in data.data!!) {
                                if (i.post_title!="Bartlett Activities Center (Formerly Grammar School)") {
                                    categoriesList.add(i)
                                }
                            }
                            categoriesAdapter.notifyDataSetChanged()
                        }
                    }
                }


            }

        } else {
            showSnackBar(getString(R.string.no_internet))
            setVisibility(binding.rvBlogs, binding.pb)
        }

    }



}