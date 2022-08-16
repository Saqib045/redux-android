package com.devsaar.redux_android.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.View.OnFocusChangeListener
import android.view.ViewGroup
import android.widget.ArrayAdapter
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.NavController
import androidx.navigation.fragment.findNavController
import com.devsaar.redux_android.R
import com.devsaar.redux_android.adapters.CategoriesAdapter
import com.devsaar.redux_android.base.BaseFragment
import com.devsaar.redux_android.databinding.FragmentHomeBinding
import com.devsaar.redux_android.enumclasses.Constants
import com.devsaar.redux_android.enumclasses.ResponseStatus
import com.devsaar.redux_android.models.getlistingcategoriesresponse.GetListingCategoriesData
import com.devsaar.redux_android.network.RetrofitClient
import com.devsaar.redux_android.repository.Repository
import com.devsaar.redux_android.sharedviewmodels.FilterSharedViewmodel
import com.devsaar.redux_android.viewmodels.GetListingCategories


class HomeFragment : BaseFragment<FragmentHomeBinding, GetListingCategories>() {
    private lateinit var navController: NavController
    private var categoriesList = mutableListOf<GetListingCategoriesData>()
    private lateinit var filterSharedViewModel: FilterSharedViewmodel
    private var setData = false
    var what = ""
    var where = ""
    var whatId = ""
    var whereId = ""
    private val categoriesAdapter by lazy {
        CategoriesAdapter(navController, requireContext())
    }

    override fun getViewBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ) = FragmentHomeBinding.inflate(inflater, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        init()
        setListener()

    }

    override fun init() {
        navController = findNavController()
        filterSharedViewModel =
            ViewModelProvider(requireActivity()).get(FilterSharedViewmodel::class.java)
        binding.apply {
            rvCategories.adapter = categoriesAdapter
            categoriesAdapter.addItems(categoriesList)
        }
        if (setData == false) {
            setData = true
            callGetCategoriesApi()
        }
    }


    override fun setListener() {
        binding.apply {
            lContactUs.setOnClickListener {
                val action = HomeFragmentDirections.actionHomeFragmentToCountiesFragment(
                    Constants.ContactUsURL.value
                )
                navController.navigate(action)
            }
            btnSearch.setOnClickListener {
                validateSearchData()
            }
            etWhere.setOnClickListener {
                val action = HomeFragmentDirections.actionHomeFragmentToSearchFieldFragment(Constants.Where.value)
                navController.navigate(action)
            }
            etWhat.setOnClickListener {
                val action = HomeFragmentDirections.actionHomeFragmentToSearchFieldFragment(Constants.What.value)
                navController.navigate(action)
            }
//            handleSearchEdittext()
        }
    }

    override fun getViewModel(): Class<GetListingCategories> = GetListingCategories::class.java
    private fun callGetCategoriesApi() {
        setVisibility(binding.pb, binding.rvCategories)
        if (isNetworkConnected()) {
            val service = RetrofitClient.instance?.webServices

            val repository = Repository(service!!)

            viewModel = ViewModelProvider(
                this
            )[GetListingCategories::class.java]
            viewModel.getData(
                repository
            )

            viewModel.getListingCategoriesData.observe(viewLifecycleOwner) {
                categoriesList.clear()
                it?.apply {
                    when (status) {
                        ResponseStatus.Error.value -> {
                            setVisibility(binding.rvCategories, binding.pb)
                            showToast(message)
                        }
                        ResponseStatus.Success.value -> {
                            setVisibility(binding.rvCategories, binding.pb)
                            for (i in data) {
                                if (i.name != "Belton") {
                                    categoriesList.add(i)
                                }
                            }
                            setStaticData()
                            categoriesAdapter.notifyDataSetChanged()
                        }
                    }
                }


            }

        } else {
            showSnackBar(getString(R.string.no_internet))
            setVisibility(binding.rvCategories, binding.pb)
        }

    }


    private fun validateSearchData() {
        binding.apply {
            if (isEmpty(etWhat) && isEmpty(etWhere)) {
                showSnackBar("Please select WHAT or WHERE")
            } else {
                val action = HomeFragmentDirections.actionHomeFragmentToSearchListFragment(
                    whatId, whereId
                )
                navController.navigate(action)
            }
        }
    }

    override fun onStart() {
        super.onStart()
        val whatItems = listOf(
            "Bartlett",
            "Historical",
            "Belton",
            "Outdoors",
            "Shopping",
            "Dining",
            "A&E",
            "Buckholts",
            "Cameron",
            "Copperas Cove",
            "Evant",
            "Fort Hood"
        )
        val whatAdapter =
            ArrayAdapter(requireContext(), R.layout.iv_drop_down_list, R.id.tv, whatItems)
        binding.etWhat.setAdapter(whatAdapter)
        val whereItems = listOf("City", "Temple,Tx", "Evant,Tx", "TX", "Bartlett,Tx", "Kempner,Tx")
        val whereAdapter =
            ArrayAdapter(requireContext(), R.layout.iv_drop_down_list, R.id.tv, whereItems)
        binding.etWhat.threshold = 1
        binding.etWhere.threshold = 1
        binding.etWhere.setAdapter(whereAdapter)
    }

    private fun handleSearchEdittext() {
        binding.apply {
            etWhat.setOnFocusChangeListener(OnFocusChangeListener { v, hasFocus ->
                if (hasFocus)
                    etWhat.setHint("")
                else
                    etWhat.setHint("")
            })
            etWhere.setOnFocusChangeListener(OnFocusChangeListener { v, hasFocus ->
                if (hasFocus)
                    etWhere.setHint("")
                else
                    etWhere.setHint("")
            })
        }
    }

    private fun setStaticData() {
        categoriesList.add(
            GetListingCategoriesData(
                0,
                null,
                0,
                null,
                null,
                "Counties",
                0,
                null,
                null,
                0,
                0,
                0,
                0

            )
        )

    }

    private fun setDataInWhatWhere() {
        filterSharedViewModel.what.observe(viewLifecycleOwner, Observer {
            what = it
        })
        filterSharedViewModel.where.observe(viewLifecycleOwner, Observer {
            where = it
        })
        filterSharedViewModel.whatId.observe(viewLifecycleOwner, Observer {
            whatId = it
        })
        filterSharedViewModel.whereId.observe(viewLifecycleOwner, Observer {
            whereId = it
        })

        binding.apply {
            etWhat.setText(what)
            etWhat.setHint("")
            etWhere.setText(where)
            etWhere.setHint("")
        }

    }

    override fun onResume() {
        setDataInWhatWhere()
        super.onResume()
    }
}