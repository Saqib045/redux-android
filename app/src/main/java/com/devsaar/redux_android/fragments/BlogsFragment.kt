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
import com.devsaar.redux_android.R
import com.devsaar.redux_android.adapters.EventsAdapter
import com.devsaar.redux_android.adapters.PostsAdapter
import com.devsaar.redux_android.base.BaseActivityWithoutVM
import com.devsaar.redux_android.base.BaseFragment
import com.devsaar.redux_android.base.BaseFragmentWithoutVM
import com.devsaar.redux_android.databinding.FragmentBlogsBinding
import com.devsaar.redux_android.databinding.FragmentHomeBinding
import com.devsaar.redux_android.enumclasses.ResponseStatus
import com.devsaar.redux_android.models.geteventsresponse.GetEventsData
import com.devsaar.redux_android.models.getpostresponse.GetPostData
import com.devsaar.redux_android.network.RetrofitClient
import com.devsaar.redux_android.repository.Repository
import com.devsaar.redux_android.viewmodels.GetEvents
import com.devsaar.redux_android.viewmodels.GetPostList
import com.google.android.material.dialog.MaterialAlertDialogBuilder


class BlogsFragment : BaseFragment<FragmentBlogsBinding,GetPostList>() {
    private lateinit var navController: NavController
    private var postsList = mutableListOf<GetPostData>()
    private val postsAdapter by lazy {
        PostsAdapter(navController)
    }

    override fun getViewModel(): Class<GetPostList> = GetPostList::class.java

    override fun getViewBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ) = FragmentBlogsBinding.inflate(inflater, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        init()
        setListener()

    }

    override fun init() {
        navController = findNavController()
        binding.apply {
            rvBlogs.adapter = postsAdapter
            postsAdapter.addItems(postsList)
        }
        callGetPostsApi()


    }


    override fun setListener() {
        binding.apply {
            lLayout.setOnClickListener {

            }
        }
    }
    private fun callGetPostsApi() {
        setVisibility(binding.pb, binding.rvBlogs)
        if (isNetworkConnected()) {
            val service = RetrofitClient.instance?.webServices

            val repository = Repository(service!!)

            viewModel = ViewModelProvider(
                this
            )[GetPostList::class.java]
            viewModel.getData(
                repository
            )

            viewModel.getPostsData.observe(viewLifecycleOwner) {
                setVisibility(binding.rvBlogs, binding.pb)
                postsList.clear()
                it?.apply {
                    when (status) {
                        ResponseStatus.Error.value -> {
                            showToast(message)
                        }
                        ResponseStatus.Success.value -> {
                            for (i in data) {
                                postsList.add(i)
                            }
                            postsAdapter.notifyDataSetChanged()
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