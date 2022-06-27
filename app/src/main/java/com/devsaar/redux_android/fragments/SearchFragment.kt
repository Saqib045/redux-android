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


class SearchFragment : BaseFragmentWithoutVM<FragmentEventBinding>() {
    private lateinit var navController: NavController
    val args: SearchFragmentArgs by navArgs()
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
            tvAbout.visibility=View.GONE
            tvAboutValue.visibility=View.GONE
            cDate.visibility=View.GONE

            tvTitle.setText(args.serachData.post_title)
            tvOpen.visibility = View.VISIBLE
            tvOpen.setText(args.serachData.ping_status)
            if (args.serachData.address != null) {
                if (args.serachData.address!!.isNotEmpty()) {
                    tvLocation.visibility = View.VISIBLE
                    location = args.serachData.address!!
                    tvLocation.setText(args.serachData.address)
                }
            }
            if (args.serachData.meta_value!!.isNotEmpty()) {
                Utils.setImageViewWithCoil(args.serachData.meta_value, ivEvent)
            }
            if (args.serachData.post_content != null) {
                tvAbout.visibility=View.VISIBLE
                tvAboutValue.visibility=View.VISIBLE
                tvAboutValue.setText(Html.fromHtml(args.serachData.post_content))
            }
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