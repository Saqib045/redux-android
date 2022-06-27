package com.devsaar.redux_android.adapters

import android.content.Context
import android.view.View
import androidx.navigation.NavController
import com.devsaar.redux_android.R
import com.devsaar.redux_android.base.BaseRecyclerViewAdapter
import com.devsaar.redux_android.databinding.IvCategoryBinding
import com.devsaar.redux_android.databinding.IvEventsBinding
import com.devsaar.redux_android.databinding.IvShoppingBinding
import com.devsaar.redux_android.fragments.EventsFragmentDirections
import com.devsaar.redux_android.fragments.HomeFragmentDirections
import com.devsaar.redux_android.fragments.SubCategoriesFragmentDirections
import com.devsaar.redux_android.models.geteventsresponse.GetEventsData
import com.devsaar.redux_android.models.getlistingcategoriesresponse.GetListingCategoriesData
import com.devsaar.redux_android.models.getsubcategoriesresponse.GetSubCategoriesData
import com.devsaar.redux_android.utils.Utils

class SubCategoriesAdapter (val navController: NavController,val context: Context) :
    BaseRecyclerViewAdapter<GetSubCategoriesData, IvShoppingBinding>() {
    override fun getLayout() = R.layout.iv_shopping

    override fun onBindViewHolder(
        holder: Companion.BaseViewHolder<IvShoppingBinding>,
        position: Int
    ) {
        holder.binding.apply {
            tvTitle.setText(items[position].post_title)
            if (items[position].ping_status=="closed") {
                tvOpen.setTextColor(context.resources.getColor(R.color.red))
            }
            tvOpen.setText(items[position].ping_status)
            if (items[position].address!=null) {
                if (items[position].address!!.isNotEmpty()) {
                    tvLocation.visibility = View.VISIBLE
                    tvLocation.setText(items[position].address)
                }
            }

            for (i in items[position].post_metadata!!) {

                if (i.thumbnail_image != null) {
                    Utils.setImageViewWithCoil(i.thumbnail_image, iv)
                }
            }
            mainCv.setOnClickListener {
                val action =
                    SubCategoriesFragmentDirections.actionSubCategoriesFragmentToSubCategoryFragment(
                        items[position]
                    )
                navController.navigate(action)
            }
        }

    }
}