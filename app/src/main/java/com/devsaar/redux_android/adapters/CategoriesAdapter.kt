package com.devsaar.redux_android.adapters

import android.view.View
import androidx.navigation.NavController
import com.devsaar.redux_android.R
import com.devsaar.redux_android.base.BaseRecyclerViewAdapter
import com.devsaar.redux_android.databinding.IvCategoryBinding
import com.devsaar.redux_android.databinding.IvEventsBinding
import com.devsaar.redux_android.fragments.EventsFragmentDirections
import com.devsaar.redux_android.fragments.HomeFragmentDirections
import com.devsaar.redux_android.models.geteventsresponse.GetEventsData
import com.devsaar.redux_android.models.getlistingcategoriesresponse.GetListingCategoriesData
import com.devsaar.redux_android.utils.Utils

class CategoriesAdapter (val navController: NavController) :
    BaseRecyclerViewAdapter<GetListingCategoriesData, IvCategoryBinding>() {
    override fun getLayout() = R.layout.iv_category

    override fun onBindViewHolder(
        holder: Companion.BaseViewHolder<IvCategoryBinding>,
        position: Int
    ) {
        holder.binding.apply {
            tvTitle.setText(items[position].name)
            if (items[position].name != null) {
//                Utils.setSvgImageViewWithCoil(items[position].meta_value, iv)
            }
            when(items[position].name) {
                "Outdoors" -> {
                   iv.setImageResource(R.drawable.outdoors)
                }
                "Shopping" -> {
                    iv.setImageResource(R.drawable.shopping)
                }
                "Dining" -> {
                    iv.setImageResource(R.drawable.dining)
                }
                "A&amp;E" -> {
                    iv.setImageResource(R.drawable.ae)
                    tvTitle.setText("A & E")
                }
                "Historical" -> {
                    iv.setImageResource(R.drawable.historical)
                }
            }
            cv.setOnClickListener {
                val action =
                    HomeFragmentDirections.actionHomeFragmentToSubCategoriesFragment(
                        items[position]
                    )
                navController.navigate(action)
            }
        }

    }
}