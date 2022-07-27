package com.devsaar.redux_android.fragments

import android.os.Bundle
import android.text.Html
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
import com.devsaar.redux_android.base.BaseActivityWithoutVM
import com.devsaar.redux_android.base.BaseFragment
import com.devsaar.redux_android.base.BaseFragmentWithoutVM
import com.devsaar.redux_android.databinding.FragmentEventBinding
import com.devsaar.redux_android.databinding.FragmentEventsBinding
import com.devsaar.redux_android.databinding.FragmentHomeBinding
import com.devsaar.redux_android.databinding.FragmentShoppingBinding
import com.devsaar.redux_android.utils.Utils
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayer
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.AbstractYouTubePlayerListener


class SubCategoryFragment : BaseFragmentWithoutVM<FragmentEventBinding>() {
    private lateinit var navController: NavController
    val args: SubCategoryFragmentArgs by navArgs()
    var location = ""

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
                if (location != null) {
                    Utils.openLocationOnMap(
                        Utils.getLocationFromAddress(location)?.latitude!!,
                        Utils.getLocationFromAddress(location)?.longitude!!,
                        location,
                        requireActivity()
                    )
                }
            }
        }
    }

    fun setData() {
        binding.apply {
            tvAbout.visibility = View.GONE
            tvAboutValue.visibility = View.GONE
            cDate.visibility = View.GONE
            tvTitle.setText(args.subCategoryData.post_title)
            setYoutubeVideo()
            tvOpen.visibility = View.VISIBLE
            if (args.subCategoryData.ping_status == "closed") {
                tvOpen.setTextColor(requireContext().resources.getColor(R.color.red))
            }
            tvOpen.setText(args.subCategoryData.ping_status)
            if (args.subCategoryData.address != null) {
                if (args.subCategoryData.address!!.isNotEmpty()) {
                    tvLocation.visibility = View.VISIBLE
                    location = args.subCategoryData.address!!
                    tvLocation.setText(args.subCategoryData.address)
                }
            }
            for (i in args.subCategoryData.post_metadata!!) {
                if (i.meta_key == "gallery_image_ids" && i.images != null) {
                    Utils.setImageViewWithCoil(i.images[0].guid, ivEvent)
                }
            }
            if (args.subCategoryData.post_content != null) {
                tvAbout.visibility = View.VISIBLE
                tvAboutValue.visibility = View.VISIBLE
                val content = args.subCategoryData.post_content.toString()
                tvAboutValue.setText(Utils.removeHtmlTags(content))
            }
        }
    }

    fun setYoutubeVideo() {
        if (isNetworkConnected()) {
            val videoUrl = Utils.youtubeLinkFromString(args.subCategoryData.post_content!!)
            Log.d("videurlgenerated", videoUrl.toString())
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

}