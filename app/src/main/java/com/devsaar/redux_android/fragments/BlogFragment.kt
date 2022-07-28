package com.devsaar.redux_android.fragments

import android.os.Build
import android.os.Bundle
import android.text.Html
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.core.text.HtmlCompat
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
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayer
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.AbstractYouTubePlayerListener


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
        webView = binding.wb
        setData()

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

    fun setData() {
        binding.apply {
            Utils.setImageViewWithCoil(args.blogDetail.banner, ivBlog)
            tvTitle.setText(args.blogDetail.post_title)
            tvDate.setText(Utils.newDateFormat(args.blogDetail.post_date))
        }
        setYoutubeVideo()
    }

    fun setYoutubeVideo() {
        if (isNetworkConnected()) {
            val videoUrl = Utils.youtubeLinkFromString(args.blogDetail.post_content!!)
            if (videoUrl.isNotEmpty()) {
                lifecycle.addObserver(binding.vd)
                binding.vd.addYouTubePlayerListener(object : AbstractYouTubePlayerListener() {
                    override fun onReady(youTubePlayer: YouTubePlayer) {
                        try {
                            val videoId = Utils.getYoutubeVideoId(videoUrl)
                            youTubePlayer.loadVideo(videoId!!, 5f)
                        } catch (e: Exception) {
                            Log.d("videoexception", e.toString())
                        }
                    }
                })
            }
            setWebView(videoUrl)
        } else {
            showSnackBar(getString(R.string.no_internet))
        }
    }

    private fun setWebView(videoUrl: String) {
        var content = args.blogDetail.post_content.toString().replace(videoUrl, "")
        content = Utils.removeHtmlTags(content)
        content=content.replace("/<img[^>]*>/g","")
        binding.tvContent.setText(Html.fromHtml(content))
//        webView.apply {
//            webViewClient = WebViewClient()
//            loadData(content, "text/html; charset=utf-8", "UTF-8")
//            settings.loadsImagesAutomatically = false
//            settings.javaScriptEnabled = true
//        }
    }

}