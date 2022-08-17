package com.devsaar.redux_android.fragments

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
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


class SubCategoryFragment : BaseFragmentWithoutVM<FragmentEventBinding>() {
    private lateinit var navController: NavController
    val args: SubCategoryFragmentArgs by navArgs()
    var location = ""
    var webUrl = ""
    var phone = ""
    private lateinit var sliderView: SliderView
    private val imageList = ArrayList<String>()
    private val imageSliderAdapter by lazy {
        ImageSliderAdapter(imageList)
    }
    private var businessHoursList = mutableListOf<Monday>()
    var businessHoursAdapter: BusinessHourAdapter? = null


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
                val openURL = Intent(Intent.ACTION_VIEW)
                openURL.data = Uri.parse(webUrl)
                startActivity(openURL)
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
            tvTitle.setText(args.subCategoryData.post_title)
            tvOpen.visibility = View.VISIBLE
            cDate.visibility = View.VISIBLE
            tvDate.setText(args.subCategoryData.open_status)
            tvOpen.setText(args.subCategoryData.open_status)
            if (args.subCategoryData.open_status == "Closed Now!") {
                tvOpen.setTextColor(requireContext().resources.getColor(R.color.red))
            }
            tvOpen.setText(args.subCategoryData.open_status)
            if (args.subCategoryData.address != null) {
                if (args.subCategoryData.address!!.isNotEmpty()) {
                    cLocation.visibility = View.VISIBLE
                    location = args.subCategoryData.address!!
                    tvLocation.setText(args.subCategoryData.address)
                }
            }

            if (args.subCategoryData.post_content != null) {
                tvAbout.visibility = View.VISIBLE
                tvAboutValue.visibility = View.VISIBLE
                val content = args.subCategoryData.post_content.toString()
                tvAboutValue.setText(Utils.removeHtmlTags(content))
            }
            if (args.subCategoryData.website != null) {
                if (args.subCategoryData.website!!.trim { it <= ' ' }.isNotEmpty()) {
                    webUrl = args.subCategoryData.website!!
                    cWeb.visibility = View.VISIBLE
                    tvWeb.setText(args.subCategoryData.website)
                }
            }
            if (args.subCategoryData.phone != null) {
                if (args.subCategoryData.phone!!.trim { it <= ' ' }.isNotEmpty()) {
                    phone = args.subCategoryData.phone!!
                    cPhone.visibility = View.VISIBLE
                    tvPhone.setText(args.subCategoryData.phone)
                }
            }
        }
        setYoutubeVideo()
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


    fun setBusinessHours() {
        args.subCategoryData.apply {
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
        for (i in args.subCategoryData.post_metadata!!) {
            if (i.meta_key == "gallery_image_ids" && i.images != null) {
                for (j in 0..i.images.size - 1) {
                    imageList.add(i.images[j].guid!!)
                }
                Utils.setVisibility(binding.isSlider, binding.ivEvent)
            }
            if (i.meta_key == "_thumbnail_id" && i.thumbnail_image != null) {
                Utils.setImageViewWithCoil(i.thumbnail_image, binding.ivEvent)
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