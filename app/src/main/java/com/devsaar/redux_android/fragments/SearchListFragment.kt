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
import com.devsaar.redux_android.adapters.SearchListAdapter
import com.devsaar.redux_android.base.BaseFragment
import com.devsaar.redux_android.databinding.FragmentShoppingBinding
import com.devsaar.redux_android.enumclasses.ResponseStatus
import com.devsaar.redux_android.models.getsubcategoriesresponse.SubCategoriesData
import com.devsaar.redux_android.network.RetrofitClient
import com.devsaar.redux_android.repository.Repository
import com.devsaar.redux_android.utils.Utils
import com.devsaar.redux_android.viewmodels.GetSearchList


class SearchListFragment : BaseFragment<FragmentShoppingBinding,GetSearchList>() {
    private lateinit var navController: NavController
    val args: SearchListFragmentArgs by navArgs()
    private var blogsList = mutableListOf<SubCategoriesData>()
    private val searchListAdapter by lazy {
        SearchListAdapter(navController,requireContext())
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
            binding.tvTitle.setText(getString(R.string.tv_search))
            rvBlogs.adapter = searchListAdapter
            searchListAdapter.addItems(blogsList)
        }
        callSearchListApi()
    }


    override fun setListener() {
        binding.apply {
            ivBack.setOnClickListener {
                navController.navigateUp()
            }
        }
    }

    override fun getViewModel(): Class<GetSearchList> = GetSearchList::class.java
    private fun callSearchListApi() {
        setVisibility(binding.pb, binding.rvBlogs)
        if (isNetworkConnected()) {
            val service = RetrofitClient.instance?.webServices

            val repository = Repository(service!!)
//            repository,args.whatValue,args.whereValue
            viewModel = ViewModelProvider(
                this
            )[GetSearchList::class.java]
            viewModel.getData(
                repository,args.whatValue,args.whereValue,400,1
            )

            viewModel.geGetSearchListData.observe(viewLifecycleOwner) {
                blogsList.clear()
                it?.apply {
                    when (status) {
                        ResponseStatus.Error.value -> {
                            setVisibility(binding.rvBlogs, binding.pb)
                            showToast(message)
                        }
                        ResponseStatus.Success.value -> {
                            setVisibility(binding.rvBlogs, binding.pb)
                            for (i in data!!) {
                                blogsList.add(i)
                            }
                            if (blogsList.isEmpty()) {
                                Utils.setVisibility(binding.tvNoData,binding.rvBlogs)
                            }
                            searchListAdapter.notifyDataSetChanged()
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