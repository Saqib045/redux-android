package com.devsaar.redux_android.fragments

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.NavController
import androidx.navigation.fragment.findNavController
import com.devsaar.redux_android.R
import com.devsaar.redux_android.base.BaseActivityWithoutVM
import com.devsaar.redux_android.base.BaseFragment
import com.devsaar.redux_android.base.BaseFragmentWithoutVM
import com.devsaar.redux_android.databinding.FragmentBlogsBinding
import com.devsaar.redux_android.databinding.FragmentHomeBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder


class BlogsFragment : BaseFragmentWithoutVM<FragmentBlogsBinding>() {
    private lateinit var navController: NavController


    override fun getViewBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ) = FragmentBlogsBinding.inflate(inflater, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        init()
        setListener()

    }

    override fun init() {
        navController = findNavController()
        binding.apply {
            lLayout.setOnClickListener {
                val action =
                    BlogsFragmentDirections.actionBlogsFragmentToBlogFragment()
                navController.navigate(action)
            }
        }

    }


    override fun setListener() {
        binding.apply {
//            ivExit.setOnClickListener {
//                logOut()
//            }
//            categoriesAdapter.listener = { view, item, position ->
//                when (view.id) {
//                    R.id.cv -> {
//                        Log.d("transferdata", categoriesList[position].name.toString())
//                        val action =
//                            HomeFragmentDirections.actionHomeFragmentToProductsOffersLlistFragment(
//                                categoriesList[position]
//                            )
//                        navController.navigate(action)
//                    }
//                }
//            }
        }
    }





}