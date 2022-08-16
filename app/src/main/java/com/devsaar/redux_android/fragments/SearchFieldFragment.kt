package com.devsaar.redux_android.fragments

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.NavController
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.devsaar.redux_android.R
import com.devsaar.redux_android.adapters.SearchFieldAdapter
import com.devsaar.redux_android.base.BaseFragmentWithoutVM
import com.devsaar.redux_android.databinding.FragmentSearchFieldBinding
import com.devsaar.redux_android.enumclasses.Constants
import com.devsaar.redux_android.enumclasses.ResponseStatus
import com.devsaar.redux_android.models.getfilterlistingresponse.What
import com.devsaar.redux_android.network.Coroutines
import com.devsaar.redux_android.network.RetrofitClient
import com.devsaar.redux_android.sharedviewmodels.FilterSharedViewmodel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class SearchFieldFragment : BaseFragmentWithoutVM<FragmentSearchFieldBinding>() {
    private lateinit var navController: NavController
    val args: SearchFieldFragmentArgs by navArgs()
    var categoriesList = mutableListOf<What>()
    private var searchList = mutableListOf<What>()
    private var filterList = mutableListOf<What>()
    private lateinit var filterSharedViewModel: FilterSharedViewmodel
    private val searchFieldAdapter by lazy {
        SearchFieldAdapter(navController)
    }

    override fun getViewBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ) = FragmentSearchFieldBinding.inflate(inflater, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        init()
        setListener()

    }

    override fun init() {
        navController = findNavController()
        filterSharedViewModel =
            ViewModelProvider(requireActivity()).get(FilterSharedViewmodel::class.java)
        setData()
        prepareRv()
        loadGetFilterListingAPIResponse()
    }


    override fun setListener() {
        binding.apply {
            ivBack.setOnClickListener {
                navController.navigateUp()
            }

            searchFieldAdapter.listener = { view, item, position ->
                when (view.id) {
                    R.id.l_layout -> {
                        Log.d("clickcategory", categoriesList[position].term_id.toString())
                        if (args.searchcategory == Constants.What.value) {
                            filterSharedViewModel.setWhat(
                                categoriesList[position].name,
                                categoriesList[position].term_id.toString()
                            )
                        }
                        else {
                            filterSharedViewModel.setWhere(
                                categoriesList[position].name,
                                categoriesList[position].term_id.toString()
                            )
                        }
                       navController.navigateUp()
                    }
                }
            }
            etSearch.addTextChangedListener(object : TextWatcher {
                override fun afterTextChanged(s: Editable) {}
                override fun beforeTextChanged(
                    s: CharSequence, start: Int,
                    count: Int, after: Int
                ) {
                }

                override fun onTextChanged(
                    s: CharSequence, start: Int,
                    before: Int, count: Int
                ) {
                    if (s.length > -1) {
                        categoriesList.clear()
                        for (i in filterList) {
                            if (i.name.toLowerCase().contains(s.toString().lowercase())) {
                                categoriesList.add(i)
                            }
//                            if (i.name.contains(s.toString().uppercase())) {
//                                    categoriesList.add(i)
//                            }
                        }
                        searchFieldAdapter.notifyDataSetChanged()
                        Log.d("fwwfwfw",filterList.toString())

                    }
                }
            })
        }
    }

    private fun loadGetFilterListingAPIResponse() {
        setVisibility(binding.pb, binding.rvList)
        searchList.clear()
        if (isNetworkConnected()) {
            Coroutines.io {
                val request =
                    RetrofitClient.instance!!.webServices.getFilterListing()
                withContext(Dispatchers.Main) {
                    if (request.isSuccessful) {
                        request.body()!!.apply {
                            when (status) {
                                ResponseStatus.Success.value -> {
                                    setVisibility(binding.rvList, binding.pb)
                                    binding.apply {
                                        if (args.searchcategory == Constants.What.value) {
                                            for (i in data.what) {
                                                categoriesList.add(i)
                                                filterList.add(i)
                                            }
                                        } else {
                                            for (i in data.where) {
                                                categoriesList.add(i)
                                                filterList.add(i)
                                            }
                                        }

                                        searchFieldAdapter?.notifyDataSetChanged()
                                    }
                                }
                                ResponseStatus.Error.value -> {
                                    setVisibility(binding.rvList, binding.pb)
                                    showSnackBar(message)
                                }
                                else -> {
                                    setVisibility(binding.rvList, binding.pb)
                                    showSnackBar(message)
                                }
                            }
                        }
                    } else {
                        setVisibility(binding.rvList, binding.pb)
                        when (request.code()) {
                            404 -> showToast("not found")
                            500 -> showToast("server broken")
                            else -> showToast("unknown error")
                        }
                    }
                }
            }
        } else {
            setVisibility(binding.rvList, binding.pb)
            showSnackBar(getString(R.string.no_internet))
        }
    }

    fun setData() {
        binding.apply {
            tvTitle.setText(args.searchcategory)
        }
    }

    fun prepareRv() {
        binding.apply {
            rvList.adapter = searchFieldAdapter
            searchFieldAdapter.addItems(categoriesList)
        }
    }


}