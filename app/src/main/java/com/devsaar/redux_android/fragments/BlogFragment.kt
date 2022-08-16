package com.devsaar.redux_android.fragments

import android.os.Bundle
import android.util.Log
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
import com.devsaar.redux_android.databinding.FragmentBlogBinding
import com.devsaar.redux_android.utils.Utils
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayer
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.AbstractYouTubePlayerListener
import java.util.regex.Matcher
import java.util.regex.Pattern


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
//        content = Utils.removeHtmlTags(content)
//        binding.tvContent.setText(Html.fromHtml(content))
        val patternImg = Pattern
                .compile("<img(.+?)src=\"(.+?)\"(.+?)(onload=\"(.+?)\")?([^\"]+?)>")
        val m: Matcher = patternImg.matcher(content)
        while (m.find()) {
            content = m.replaceAll("")
        }
        webView.apply {
            settings.javaScriptEnabled = true
            webViewClient = WebViewClient()
            loadDataWithBaseURL(null,"<html>\n" +
                    "<head>\n" +
                    "  <title>Ishana Dashboard</title>\n" +
                    "  <meta charset=\"utf-8\">\n" +
                    "  <meta http-equiv=\"X-UA-Compatible\" content=\"IE=edge\">\n" +
                    "  <meta name=\"viewport\" content=\"width=device-width, initial-scale=1\">\n" +
                    "  \n" +
                    "</head>\n" +
                    "<body> ${content} </body>\n" +
                    "</html>", "text/html; charset=utf-8", "UTF-8",null)
//            settings.loadsImagesAutomatically = false
            settings.javaScriptEnabled = true
            webView.settings.setSupportZoom(true)
            val settings = webView.settings
            settings.domStorageEnabled = true
        }
    }

}