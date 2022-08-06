package com.devsaar.redux_android.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.NavController
import androidx.navigation.fragment.findNavController
import com.devsaar.redux_android.R
import com.devsaar.redux_android.adapters.EventsAdapter
import com.devsaar.redux_android.base.BaseFragment
import com.devsaar.redux_android.databinding.FragmentEventsBinding
import com.devsaar.redux_android.enumclasses.ResponseStatus
import com.devsaar.redux_android.models.geteventsresponse.GetEventsData
import com.devsaar.redux_android.network.RetrofitClient
import com.devsaar.redux_android.repository.Repository
import com.devsaar.redux_android.viewmodels.GetEvents


class EventsFragment : BaseFragment<FragmentEventsBinding, GetEvents>() {
    private lateinit var navController: NavController
    private var eventsList = mutableListOf<GetEventsData>()
    private val eventsAdapter by lazy {
        EventsAdapter(navController)
    }

    override fun getViewModel(): Class<GetEvents> = GetEvents::class.java

    override fun getViewBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ) = FragmentEventsBinding.inflate(inflater, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        init()
        setListener()

    }

    override fun init() {
        navController = findNavController()
        binding.apply {
            rvEvents.adapter = eventsAdapter
            eventsAdapter.addItems(eventsList)
        }
        callGetEventsApi()

    }


    override fun setListener() {
        binding.apply {
//            lLayout.setOnClickListener {
//                val action =
//                    EventsFragmentDirections.actionEventsFragmentToEventFragment()
//                navController.navigate(action)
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

    private fun callGetEventsApi() {
        setVisibility(binding.pb, binding.rvEvents)
        if (isNetworkConnected()) {
            val service = RetrofitClient.instance?.webServices

            val repository = Repository(service!!)

            viewModel = ViewModelProvider(
                this
            )[GetEvents::class.java]
            viewModel.getData(
                repository,400,1
            )

            viewModel.getEventsData.observe(viewLifecycleOwner) {
                eventsList.clear()
                it?.apply {
                    when (status) {
                        ResponseStatus.Error.value -> {
                            showToast(message)
                            setVisibility(binding.rvEvents, binding.pb)
                        }
                        ResponseStatus.Success.value -> {
                            setVisibility(binding.rvEvents, binding.pb)
                            for (i in data) {
                                eventsList.add(i)
                            }
                            eventsAdapter.notifyDataSetChanged()
                        }
                    }
                }


            }

        } else {
            showSnackBar(getString(R.string.no_internet))
            setVisibility(binding.rvEvents, binding.pb)
        }

    }


}