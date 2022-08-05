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
import com.devsaar.redux_android.databinding.FragmentCountiesBinding
import com.devsaar.redux_android.databinding.FragmentHomeBinding
import com.devsaar.redux_android.enumclasses.Constants
import com.devsaar.redux_android.utils.Utils
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayer
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.AbstractYouTubePlayerListener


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
        if (args.weburl== Constants.ContactUsURL.value) {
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
        binding.apply {
            webView = binding.wb
            webView.apply {
                webViewClient = WebViewClient()
                loadUrl(args.weburl)
                // this will enable the javascript settings
                webView.settings.javaScriptEnabled = true
                // if you want to enable zoom feature
                webView.settings.setSupportZoom(true)
            }
        }
    }
}