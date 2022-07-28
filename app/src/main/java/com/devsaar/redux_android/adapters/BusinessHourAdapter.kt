package com.devsaar.redux_android.adapters

import androidx.navigation.NavController
import com.devsaar.redux_android.R
import com.devsaar.redux_android.base.BaseRecyclerViewAdapter
import com.devsaar.redux_android.databinding.IvBlogsBinding
import com.devsaar.redux_android.databinding.IvBusinessHourBinding
import com.devsaar.redux_android.fragments.BlogsFragmentDirections
import com.devsaar.redux_android.models.getpostresponse.PostData
import com.devsaar.redux_android.models.getsubcategoriesresponse.Monday
import com.devsaar.redux_android.utils.Utils

class BusinessHourAdapter(val navController: NavController) :
    BaseRecyclerViewAdapter<Monday, IvBusinessHourBinding>() {
    override fun getLayout() = R.layout.iv_business_hour

    override fun onBindViewHolder(
        holder: Companion.BaseViewHolder<IvBusinessHourBinding>,
        position: Int
    ) {
        holder.binding.apply {
            tvDay.setText(items[position].dayName)
            tvOpen.setText("${items[position].open}-${items[position].close}")
        }

    }
}