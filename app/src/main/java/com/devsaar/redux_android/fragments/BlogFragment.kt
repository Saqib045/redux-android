package com.devsaar.redux_android.fragments

import android.os.Bundle
import android.text.Html
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.NavController
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.devsaar.redux_android.R
import com.devsaar.redux_android.base.BaseActivityWithoutVM
import com.devsaar.redux_android.base.BaseFragment
import com.devsaar.redux_android.base.BaseFragmentWithoutVM
import com.devsaar.redux_android.databinding.FragmentBlogBinding
import com.devsaar.redux_android.databinding.FragmentBlogsBinding
import com.devsaar.redux_android.databinding.FragmentHomeBinding
import com.devsaar.redux_android.utils.Utils
import com.google.android.material.dialog.MaterialAlertDialogBuilder


class BlogFragment : BaseFragmentWithoutVM<FragmentBlogBinding>() {
    private lateinit var navController: NavController
    val args: BlogFragmentArgs by navArgs()
    private lateinit var webView: WebView


    override fun getViewBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ) = FragmentBlogBinding.inflate(inflater, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        init()
        setListener()

    }

    override fun init() {
        navController = findNavController()
        binding.apply {
            Utils.setImageViewWithCoil(args.blogDetail.banner, ivBlog)
            tvTitle.setText(args.blogDetail.post_title)
            tvDate.setText(Utils.newDateFormat(args.blogDetail.post_date))
//            if (args.blogDetail.post_content!!.isNotEmpty()) {
//                tvAboutValue.setText(Html.fromHtml(args.blogDetail.post_content))
//            }
            webView = binding.wb

            if (isNetworkConnected()) {
               webView.apply {
                    settings.javaScriptEnabled = true
                    webViewClient = WebViewClient()
                    loadData(args.blogDetail.post_content!!, "text/html; charset=utf-8", "UTF-8")
                }
            } else {
                showSnackBar(getString(R.string.no_internet))
            }
        }

    }


    override fun setListener() {
        binding.apply {
            ivBack.setOnClickListener {
                navController.navigateUp()
            }
//            ivExit.setOnClickListener {
//                logOut()
//            }
//            categoriesAdapter.listener = { view, item, position ->
//                when (view.id) {
//                    R.id.cv -> {
//                        Log.d("transferdata", categoriesList[position].name.toString())
//                        val action =
//                            HomeFragmentDirections.actionHomeFragmentToProductsOffersLlistFragment(
//                                categoriesList[position]
//                            )
//                        navController.navigate(action)
//                    }
//                }
//            }
        }
    }


    override fun onDestroy() {
        webView.destroy()
        super.onDestroy()
    }


}