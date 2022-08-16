package com.devsaar.redux_android.fragments

import android.graphics.Bitmap
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.navigation.NavController
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.devsaar.redux_android.R
import com.devsaar.redux_android.base.BaseFragmentWithoutVM
import com.devsaar.redux_android.databinding.FragmentCountiesBinding
import com.devsaar.redux_android.enumclasses.Constants


class CountiesFragment : BaseFragmentWithoutVM<FragmentCountiesBinding>() {
    private lateinit var navController: NavController
    val args: CountiesFragmentArgs by navArgs()
    private lateinit var webView: WebView
    override fun getViewBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ) = FragmentCountiesBinding.inflate(inflater, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        init()
        setListener()

    }

    override fun init() {
        navController = findNavController()
        if (args.weburl == Constants.ContactUsURL.value) {
            binding.tvTitle.setText(resources.getString(R.string.contact_us))
        }
        loadPage()
    }


    override fun setListener() {
        binding.apply {
            ivBack.setOnClickListener {
                navController.navigateUp()
            }

        }
    }


    override fun onDestroy() {
        webView.destroy()
        super.onDestroy()
    }

    private fun loadPage() {
        binding.pb.visibility = View.VISIBLE
        binding.apply {
            webView = binding.wb
            webView.apply {
                webViewClient = object : WebViewClient() {

                    override fun onPageStarted(view: WebView, url: String, favicon: Bitmap?) {
                        super.onPageStarted(view, url, favicon)
                        view.visibility = View.INVISIBLE
                    }

                    override fun onPageFinished(view: WebView, url: String) {
                        super.onPageFinished(view, url)
                        view.visibility = View.VISIBLE
                        binding.pb.visibility = View.GONE
                    }
                }
                webView.loadUrl(args.weburl)
                // this will enable the javascript settings
                webView.settings.javaScriptEnabled = true
                // if you want to enable zoom feature
                webView.settings.setSupportZoom(true)
                val settings = webView.settings
                settings.domStorageEnabled = true
            }
        }

    }

}