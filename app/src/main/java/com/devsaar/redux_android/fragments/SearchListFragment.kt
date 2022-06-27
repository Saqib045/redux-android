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
import com.devsaar.redux_android.adapters.SearchListAdapter
import com.devsaar.redux_android.base.BaseActivityWithoutVM
import com.devsaar.redux_android.base.BaseFragment
import com.devsaar.redux_android.base.BaseFragmentWithoutVM
import com.devsaar.redux_android.databinding.FragmentHomeBinding
import com.devsaar.redux_android.databinding.FragmentShoppingBinding
import com.devsaar.redux_android.enumclasses.ResponseStatus
import com.devsaar.redux_android.models.getsearchlistresponse.GetSearchListData
import com.devsaar.redux_android.network.RetrofitClient
import com.devsaar.redux_android.repository.Repository
import com.devsaar.redux_android.utils.Utils
import com.devsaar.redux_android.viewmodels.GetSearchList
import com.google.android.material.dialog.MaterialAlertDialogBuilder


class SearchListFragment : BaseFragment<FragmentShoppingBinding,GetSearchList>() {
    private lateinit var navController: NavController
    val args: SearchListFragmentArgs by navArgs()
    private var blogsList = mutableListOf<GetSearchListData>()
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
            binding.tvTitle.setText("Search")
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
            lLayout.setOnClickListener {

            }
        }
    }

    override fun getViewModel(): Class<GetSearchList> = GetSearchList::class.java
    private fun callSearchListApi() {
        setVisibility(binding.pb, binding.rvBlogs)
        if (isNetworkConnected()) {
            val service = RetrofitClient.instance?.webServices

            val repository = Repository(service!!)

            viewModel = ViewModelProvider(
                this
            )[GetSearchList::class.java]
            viewModel.getData(
                repository,args.whatValue,args.whereValue
            )

            viewModel.geGetSearchListData.observe(viewLifecycleOwner) {
                setVisibility(binding.rvBlogs, binding.pb)
                blogsList.clear()
                it?.apply {
                    when (status) {
                        ResponseStatus.Error.value -> {
                            showToast(message)
                        }
                        ResponseStatus.Success.value -> {
                            for (i in data) {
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