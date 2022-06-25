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
import com.devsaar.redux_android.databinding.FragmentHomeBinding
import com.devsaar.redux_android.databinding.FragmentShoppingBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder


class ShoppingFragment : BaseFragmentWithoutVM<FragmentShoppingBinding>() {
    private lateinit var navController: NavController
//    private var categoriesList = mutableListOf<GetCategoriesData>()
//    private val categoriesAdapter by lazy {
//        CategoriesAdapter(navController)
//    }

    override fun getViewBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ) = FragmentShoppingBinding.inflate(inflater, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        init()
        setListener()

    }

    override fun init() {
        navController = findNavController()
        binding.apply {
//            binding.tvName.setText("${SharedPrefHelper.instance?.getLoginUserData?.name}!")
//            rvCategories.adapter = categoriesAdapter
//            categoriesAdapter.addItems(categoriesList)
        }
//        callGetCategoriesApi()
    }


    override fun setListener() {
        binding.apply {
            ivBack.setOnClickListener {
                navController.navigateUp()
            }
            lLayout.setOnClickListener {
                val action =
                    ShoppingFragmentDirections.actionShoppingFragmentToShopFragment()
                navController.navigate(action)
            }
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

//    override fun getViewModel(): Class<GetCategories> = GetCategories::class.java
//    private fun callGetCategoriesApi() {
//        setVisibility(binding.pb, binding.rvCategories)
//        if (isNetworkConnected()) {
//            val service = RetrofitClient.instance?.webServices
//
//            val repository = Repository(service!!)
//
//            viewModel = ViewModelProvider(
//                this
//            )[GetCategories::class.java]
//            viewModel.getData(
//                repository
//            )
//
//            viewModel.getCategoriesData.observe(viewLifecycleOwner) {
//                setVisibility(binding.rvCategories, binding.pb)
//                categoriesList.clear()
//                it?.apply {
//                    when (status) {
//                        ResponseStatus.Error.value -> {
//                            showToast(message)
//                        }
//                        ResponseStatus.Success.value -> {
//                            for (i in data) {
//                                categoriesList.add(i)
//                            }
//                            categoriesAdapter.notifyDataSetChanged()
//                        }
//                    }
//                }
//
//
//            }
//
//        } else {
//            showSnackBar(getString(R.string.no_internet))
//            setVisibility(binding.rvCategories, binding.pb)
//        }
//
//    }



}