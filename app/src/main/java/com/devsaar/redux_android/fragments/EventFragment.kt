package com.devsaar.redux_android.fragments

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.text.Html
import android.text.TextUtils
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
import com.devsaar.redux_android.databinding.FragmentEventBinding
import com.devsaar.redux_android.utils.Utils
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayer
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.AbstractYouTubePlayerListener
import java.text.SimpleDateFormat
import java.util.*


class EventFragment : BaseFragmentWithoutVM<FragmentEventBinding>() {
    private lateinit var navController: NavController
    val args: EventFragmentArgs by navArgs()
    var startDateUTC = ""
    var endDateUTC = ""
    var location = ""
    var webUrl = ""


    override fun getViewBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ) = FragmentEventBinding.inflate(inflater, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        init()
        setListener()

    }

    override fun init() {
        navController = findNavController()
        setData()
    }


    override fun setListener() {
        binding.apply {
            ivBack.setOnClickListener {
                navController.navigateUp()
            }
            cLocation.setOnClickListener {
                Utils.openLocationOnMap(
                    Utils.getLocationFromAddress(location)?.latitude!!,
                    Utils.getLocationFromAddress(location)?.longitude!!,
                    location,
                    requireActivity()
                )
            }
            cWeb.setOnClickListener {
                var url = webUrl.contains("https://")
                if (url == false) {
                    val openURL = Intent(Intent.ACTION_VIEW)
                    openURL.data = Uri.parse("https://"+webUrl)
                    startActivity(openURL)
                } else {
                    val openURL = Intent(Intent.ACTION_VIEW)
                    openURL.data = Uri.parse(webUrl)
                    startActivity(openURL)
                }
            }
        }
    }

    fun setData() {
        binding.apply {
            tvTitle.setText(args.eventDetail.post_title)
            setYoutubeVideo()
            setEventDetail()
//            2022-07-28 18:30:00
            Utils.changeDateFormat("")
            tvDate.setText(

                "${Utils.changeDateFormat(startDateUTC)} to ${Utils.changeDateFormat(endDateUTC)}"
            )
            tvTime.setText(
                "${Utils.changeDateFormatToTime(startDateUTC)} to ${
                    Utils.changeDateFormatToTime(
                        endDateUTC
                    )
                }"
            )
            setCategories()
        }

    }

    fun setYoutubeVideo() {
        if (isNetworkConnected()) {
            val videoUrl = Utils.youtubeLinkFromString(args.eventDetail.post_content!!)
            val content=args.eventDetail.post_content.toString().replace(videoUrl,"")
            if (args.eventDetail.post_content!!.isNotEmpty()) {
                //remove all html tags
                binding.tvAboutValue.setText(Html.fromHtml(content).toString())
            }
            if (videoUrl.isNotEmpty()) {
                binding.vd.visibility = View.VISIBLE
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
        } else {
            showSnackBar(getString(R.string.no_internet))
        }
    }

    fun setEventDetail() {
        binding.apply {
            for (i in args.eventDetail.post_metadata!!) {
                if (i.image != null) {
                    Utils.setImageViewWithCoil(i.image, ivEvent)
                }
                if (i.meta_key == "_EventVenueID") {
                    if (i.event_detail!!.trim { it <= ' ' }.isNotEmpty()) {
                        cLocation.visibility = View.VISIBLE
                        location = i.event_detail!!
                        tvLocation.setText(i.event_detail)
                    }
                }
                if (i.meta_key == "_EventStartDateUTC") {
                    cDate.visibility = View.VISIBLE
                    startDateUTC = i.meta_value!!
                }
                if (i.meta_key == "_EventEndDateUTC") {
                    cDate.visibility = View.VISIBLE
                    endDateUTC = i.meta_value!!
                }
                if (i.meta_key == "_EventURL") {
                    if (i.meta_value!!.trim { it <= ' ' }.isNotEmpty()) {
                        cWeb.visibility = View.VISIBLE
                        webUrl = i.meta_value!!
                        tvWeb.setText(i.meta_value)
                    }
                }
            }
        }
    }

    private fun setCategories() {
        var categories = ""
        if (args.eventDetail.categories != null) {
            for (i in args.eventDetail.categories!!) {
                categories = categories + i + " \n "
            }
            binding.cCategories.visibility = View.VISIBLE
            binding.tvCategoriesValue.setText(categories)
        }

    }
}