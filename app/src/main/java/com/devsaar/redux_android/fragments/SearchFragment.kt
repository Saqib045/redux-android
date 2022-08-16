package com.devsaar.redux_android.fragments

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.text.Html
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.NavController
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.devsaar.redux_android.R
import com.devsaar.redux_android.adapters.BusinessHourAdapter
import com.devsaar.redux_android.adapters.ImageSliderAdapter
import com.devsaar.redux_android.base.BaseFragmentWithoutVM
import com.devsaar.redux_android.databinding.FragmentEventBinding
import com.devsaar.redux_android.models.getsubcategoriesresponse.Monday
import com.devsaar.redux_android.utils.Utils
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayer
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.AbstractYouTubePlayerListener
import com.smarteist.autoimageslider.IndicatorView.animation.type.IndicatorAnimationType
import com.smarteist.autoimageslider.SliderAnimations
import com.smarteist.autoimageslider.SliderView


class SearchFragment : BaseFragmentWithoutVM<FragmentEventBinding>() {
    private lateinit var navController: NavController
    val args: SearchFragmentArgs by navArgs()
    var location = ""
    var startDateUTC = ""
    var endDateUTC = ""
    var webUrl = ""
    var phone = ""
    private var businessHoursList = mutableListOf<Monday>()
    var businessHoursAdapter: BusinessHourAdapter? = null
    private lateinit var sliderView: SliderView
    private val imageList = ArrayList<String>()
    private val imageSliderAdapter by lazy {
        ImageSliderAdapter(imageList)
    }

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
        setSlider()
        setData()
        setBusinessHours()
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
            cWeb.setOnClickListener {
                var url = webUrl.contains("https://")
                if (url == false) {
                    val openURL = Intent(Intent.ACTION_VIEW)
                    openURL.data = Uri.parse("https://" + webUrl)
                    startActivity(openURL)
                } else {
                    val openURL = Intent(Intent.ACTION_VIEW)
                    openURL.data = Uri.parse(webUrl)
                    startActivity(openURL)
                }
            }
            cPhone.setOnClickListener {
                MaterialAlertDialogBuilder(requireContext())
                    .setMessage("Open with")
                    .setNegativeButton("Phone") { dialog, which ->
                        Utils.makeACall(requireContext(), phone)
                    }
                    .setPositiveButton("Skype") { dialog, which ->
                        makeACallWithSkype(requireContext(), phone)
                    }
                    .show()
            }
        }
    }

    fun setData() {
        binding.apply {
            tvTitle.setText(args.serachData.post_title)
            setYoutubeVideo()
            setEventDetail()
//            2022-07-28 18:30:00
            Utils.changeDateFormat("")
//            tvDate.setText(
//
//                "${Utils.changeDateFormat(startDateUTC)} to ${Utils.changeDateFormat(endDateUTC)}"
//            )
//            tvTime.setText(
//                "${Utils.changeDateFormatToTime(startDateUTC)} to ${
//                    Utils.changeDateFormatToTime(
//                        endDateUTC
//                    )
//                }"
//            )
        }

    }

    fun setYoutubeVideo() {
        if (isNetworkConnected()) {
            val video = Utils.youtubeLinkFromString(args.serachData.post_content!!)
            val videoUrl = Utils.splitString(video, ",", true, 2)
            Log.d("videoUrl", videoUrl[0])
            var content = args.serachData.post_content.toString()
            for (i in 0..videoUrl.size - 1) {
                content = content.replace(videoUrl[i], "")
            }
            if (content.isNotEmpty()) {
                //remove all html tags
                Log.d("content", content)
                binding.tvAboutValue.setText(Html.fromHtml(content).toString())
            }
            if (videoUrl.isNotEmpty()) {
                binding.vd.visibility = View.VISIBLE
                lifecycle.addObserver(binding.vd)
                binding.vd.addYouTubePlayerListener(object : AbstractYouTubePlayerListener() {
                    override fun onReady(youTubePlayer: YouTubePlayer) {
                        try {
                            val videoId = Utils.getYoutubeVideoId(videoUrl[0])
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

            tvAbout.visibility = View.GONE
            tvAboutValue.visibility = View.GONE

            tvTitle.setText(args.serachData.post_title)
            tvOpen.visibility = View.VISIBLE
            if (args.serachData.open_status == "Closed Now!") {
                tvOpen.setTextColor(requireContext().resources.getColor(R.color.red))
            }
            tvOpen.setText(args.serachData.open_status)

            if (args.serachData.post_content != null) {
                tvAbout.visibility = View.VISIBLE
                tvAboutValue.visibility = View.VISIBLE
                tvAboutValue.setText(Html.fromHtml(args.serachData.post_content))
            }
            if (args.serachData.address != null) {
                if (args.serachData.address!!.isNotEmpty()) {
                    cLocation.visibility = View.VISIBLE
                    location = args.serachData.address!!
                    tvLocation.setText(args.serachData.address)
                }
            }
            if (args.serachData.website != null) {
                if (args.serachData.website!!.trim { it <= ' ' }.isNotEmpty()) {
                    webUrl = args.serachData.website!!
                    cWeb.visibility = View.VISIBLE
                    tvWeb.setText(args.serachData.website)
                }
            }
            if (args.serachData.phone != null) {
                if (args.serachData.phone!!.trim { it <= ' ' }.isNotEmpty()) {
                    phone = args.serachData.phone!!
                    cPhone.visibility = View.VISIBLE
                    tvPhone.setText(args.serachData.phone)
                }
            }
            cDate.visibility = View.VISIBLE
            tvDate.setText(args.serachData.open_status)
            for (i in args.serachData.post_metadata!!) {
//                if (i.meta_key == "_EventStartDateUTC") {
//                    cDate.visibility = View.VISIBLE
//                    startDateUTC = i.meta_value!!
//                }
//                if (i.meta_key == "_EventEndDateUTC") {
//                    cDate.visibility = View.VISIBLE
//                    endDateUTC = i.meta_value!!
//                }
                if (i.meta_key == "_thumbnail_id" && i.thumbnail_image != null) {
                    Utils.setImageViewWithCoil(i.thumbnail_image, ivEvent)
                }
            }
        }
    }

    fun setBusinessHours() {
        args.serachData.apply {
            if (business_hours != null) {
                if (business_hours.Monday != null) {
                    businessHoursList.add(
                        Monday(
                            business_hours.Monday.close,
                            business_hours.Monday.open,
                            "Monday"
                        )
                    )
                }
                if (business_hours.Tuesday != null) {
                    businessHoursList.add(
                        Monday(
                            business_hours.Tuesday.close,
                            business_hours.Tuesday.open,
                            "Tuesday"
                        )
                    )
                }
                if (business_hours.Wednesday != null) {
                    businessHoursList.add(
                        Monday(
                            business_hours.Wednesday.close,
                            business_hours.Wednesday.open,
                            "Wednesday"
                        )
                    )
                }
                if (business_hours.Thursday != null) {
                    businessHoursList.add(
                        Monday(
                            business_hours.Thursday.close,
                            business_hours.Thursday.open,
                            "Thursday"
                        )
                    )
                }
                if (business_hours.Friday != null) {
                    businessHoursList.add(
                        Monday(
                            business_hours.Friday.close,
                            business_hours.Friday.open,
                            "Friday"
                        )
                    )
                }
                if (business_hours.Saturday != null) {
                    businessHoursList.add(
                        Monday(
                            business_hours.Saturday.close,
                            business_hours.Saturday.open,
                            "Saturday"
                        )
                    )
                }
                if (business_hours.Sunday != null) {
                    businessHoursList.add(
                        Monday(
                            business_hours.Sunday.close,
                            business_hours.Sunday.open,
                            "Sunday"
                        )
                    )
                }
                setAdapter()
            }
        }

    }

    fun setAdapter() {
        binding.lBusinessHour.visibility = View.VISIBLE
        businessHoursAdapter = BusinessHourAdapter(navController)
        businessHoursAdapter!!.addItems(businessHoursList)
        binding.rvBusinessHour.adapter = businessHoursAdapter

    }

    fun setSlider() {
        for (i in args.serachData.post_metadata!!) {
            if (i.meta_key == "gallery_image_ids" && i.images != null) {
                for (j in 0..i.images.size - 1) {
                    imageList.add(i.images[j].guid!!)
                }
                Utils.setVisibility(binding.isSlider, binding.ivEvent)
            }
        }
        sliderView = binding.isSlider
        sliderView.apply {
            setSliderAdapter(imageSliderAdapter)
            setIndicatorAnimation(IndicatorAnimationType.WORM)
            setSliderTransformAnimation(SliderAnimations.DEPTHTRANSFORMATION)
            startAutoCycle()
        }
    }
    fun makeACallWithSkype(ct: Context, number: String) {
        try {
            val sky = Intent("android.intent.action.VIEW")
            sky.data = Uri.parse("skype:$number")
            Log.d("UTILS", "tel:$number")
            ct.startActivity(sky)
        } catch (e: ActivityNotFoundException) {
            Log.e("SKYPE CALL", "Skype failed", e)
        }
    }
}