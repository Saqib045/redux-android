package com.devsaar.redux_android.adapters

import android.content.Context
import androidx.core.content.ContextCompat
import androidx.navigation.NavController
import com.devsaar.redux_android.R
import com.devsaar.redux_android.base.BaseRecyclerViewAdapter
import com.devsaar.redux_android.databinding.IvCategoryBinding
import com.devsaar.redux_android.enumclasses.Constants
import com.devsaar.redux_android.fragments.HomeFragmentDirections
import com.devsaar.redux_android.models.getlistingcategoriesresponse.GetListingCategoriesData
import com.devsaar.redux_android.utils.Utils

class CategoriesAdapter(val navController: NavController, val context: Context) :
    BaseRecyclerViewAdapter<GetListingCategoriesData, IvCategoryBinding>() {
    override fun getLayout() = R.layout.iv_category

    override fun onBindViewHolder(
        holder: Companion.BaseViewHolder<IvCategoryBinding>,
        position: Int
    ) {
        holder.binding.apply {
            tvTitle.setText(items[position].name)
            if (items[position].name == "Counties") {
                iv.setImageResource(R.drawable.counties)
                iv.setColorFilter(
                    ContextCompat.getColor(context, R.color.white),
                    android.graphics.PorterDuff.Mode.SRC_IN
                )
            } else {
                if (items[position].name != null) {
                    Utils.setSvgImageViewWithCoil(items[position].meta_value!!, iv)
                }
                if (items[position].name == "A&amp;E") {
                    tvTitle.setText("A & E")
                }
            }
            cv.setOnClickListener {
                if (items[position].name == "Counties") {
                    val action =
                        HomeFragmentDirections.actionHomeFragmentToCountiesFragment(Constants.CountiesURL.value)
                    navController.navigate(action)
                } else {
                    val action =
                        HomeFragmentDirections.actionHomeFragmentToSubCategoriesFragment(
                            items[position]
                        )
                    navController.navigate(action)
                }
            }
        }

    }
}