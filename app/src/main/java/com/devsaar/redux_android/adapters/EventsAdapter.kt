package com.devsaar.redux_android.adapters

import android.view.View
import androidx.navigation.NavController
import com.devsaar.redux_android.R
import com.devsaar.redux_android.base.BaseRecyclerViewAdapter
import com.devsaar.redux_android.databinding.IvEventsBinding
import com.devsaar.redux_android.fragments.EventsFragmentDirections
import com.devsaar.redux_android.models.geteventsresponse.GetEventsData

import com.devsaar.redux_android.utils.Utils

class EventsAdapter(val navController: NavController) :
    BaseRecyclerViewAdapter<GetEventsData, IvEventsBinding>() {
    override fun getLayout() = R.layout.iv_events

    override fun onBindViewHolder(
        holder: Companion.BaseViewHolder<IvEventsBinding>,
        position: Int
    ) {
        holder.binding.apply {
            tvTitle.setText(items[position].post_title)
            if (items[position].post_metadata != null) {

                for (i in items[position].post_metadata!!) {

                    if (i.image != null) {
                        Utils.setImageViewWithCoil(i.image, iv)
                    }

                    if (i.meta_key == "_EventStartDateUTC") {
                        tvMonth.setText("${Utils.changeDateFormat(i.meta_value)}")
                    }
                    if (i.event_detail!=null) {
                        if (i.event_detail.isNotEmpty()) {
                            tvDetail.visibility = View.VISIBLE
                            tvDetail.setText(i.event_detail)
                        }
                    }

                }
            }
            mainCv.setOnClickListener {
                val action =
                    EventsFragmentDirections.actionEventsFragmentToEventFragment(
                        items[position]
                    )
                navController.navigate(action)
            }
        }

    }
}