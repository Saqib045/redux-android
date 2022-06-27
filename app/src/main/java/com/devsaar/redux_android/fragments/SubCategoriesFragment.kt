package com.devsaar.redux_android.fragments

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.NavController
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.devsaar.redux_android.R
import com.devsaar.redux_android.adapters.CategoriesAdapter
import com.devsaar.redux_android.adapters.SubCategoriesAdapter
import com.devsaar.redux_android.base.BaseActivityWithoutVM
import com.devsaar.redux_android.base.BaseFragment
import com.devsaar.redux_android.base.BaseFragmentWithoutVM
import com.devsaar.redux_android.databinding.FragmentHomeBinding
import com.devsaar.redux_android.databinding.FragmentShoppingBinding
import com.devsaar.redux_android.enumclasses.ResponseStatus
import com.devsaar.redux_android.models.getsubcategoriesresponse.GetSubCategoriesData
import com.devsaar.redux_android.models.getsubcategoriesresponse.GetSubCategoriesResponse
import com.devsaar.redux_android.network.RetrofitClient
import com.devsaar.redux_android.repository.Repository
import com.devsaar.redux_android.viewmodels.GetSubCategories
import com.google.android.material.dialog.MaterialAlertDialogBuilder


class SubCategoriesFragment : BaseFragment<FragmentShoppingBinding,GetSubCategories>() {
    private lateinit var navController: NavController
    val args: SubCategoriesFragmentArgs by navArgs()
    private var categoriesList = mutableListOf<GetSubCategoriesData>()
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
                repository,args.categoryData.term_taxonomy_id
            )

            viewModel.getSubCategoriesData.observe(viewLifecycleOwner) {
                setVisibility(binding.rvBlogs, binding.pb)
                categoriesList.clear()
                it?.apply {
                    when (status) {
                        ResponseStatus.Error.value -> {
                            showToast(message)
                        }
                        ResponseStatus.Success.value -> {
                            for (i in data) {
                                categoriesList.add(i)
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