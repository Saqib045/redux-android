package com.devsaar.redux_android.fragments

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
import com.devsaar.redux_android.base.BaseFragmentWithoutVM
import com.devsaar.redux_android.databinding.FragmentEventBinding
import com.devsaar.redux_android.utils.Utils
import java.text.SimpleDateFormat
import java.util.*


class EventFragment : BaseFragmentWithoutVM<FragmentEventBinding>() {
    private lateinit var navController: NavController
    val args: EventFragmentArgs by navArgs()
    var startDateUTC = ""
    var endDateUTC = ""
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
        binding.apply {
            tvTitle.setText(args.eventDetail.post_title)
            if (args.eventDetail.post_content!!.isNotEmpty()) {
                tvAboutValue.setText(Html.fromHtml(args.eventDetail.post_content))
            }

            for (i in args.eventDetail.post_metadata!!) {
                if (i.image != null) {
                    Utils.setImageViewWithCoil(i.image, ivEvent)
                }
                if (i.event_detail != null) {
                    location = i.event_detail
                    tvLocation.setText(i.event_detail)
                }
                if (i.meta_key == "_EventStartDateUTC") {
                    startDateUTC = i.meta_value!!
                }
                if (i.meta_key == "_EventEndDateUTC") {
                    endDateUTC = i.meta_value!!
                }
            }

            tvDate.setText(
                "${Utils.changeDateFormat(startDateUTC)} to ${
                    Utils.changeDateFormat(
                        endDateUTC
                    )
                }"
            )
//            tvTime.setText(
//                "${Utils.changeDateFormatToTime(startDateUTC)} to ${
//                    Utils.changeDateFormatToTime(
//                        endDateUTC
//                    )
//                }"
//            )
        }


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


}