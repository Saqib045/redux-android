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
        binding.apply {
            Utils.setImageViewWithCoil(args.blogDetail.banner, ivBlog)
            tvTitle.setText(args.blogDetail.post_title)
            tvDate.setText(Utils.newDateFormat(args.blogDetail.post_date))
            webView = binding.wb

            if (isNetworkConnected()) {
                val videoUrl = Utils.youtubeLinkFromString(args.blogDetail.post_content!!)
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
                val content = args.blogDetail.post_content.toString().replace(videoUrl, "")

                webView.apply {
                    settings.javaScriptEnabled = true
                    webViewClient = WebViewClient()
                    loadData(content, "text/html; charset=utf-8", "UTF-8")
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

        }
    }


    override fun onDestroy() {
        webView.destroy()
        super.onDestroy()
    }


}