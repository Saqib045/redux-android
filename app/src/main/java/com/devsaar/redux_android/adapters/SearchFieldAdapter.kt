package com.devsaar.redux_android.adapters

import androidx.navigation.NavController
import com.devsaar.redux_android.R
import com.devsaar.redux_android.base.BaseRecyclerViewAdapter
import com.devsaar.redux_android.databinding.IvFilterListBinding
import com.devsaar.redux_android.models.getfilterlistingresponse.What

class SearchFieldAdapter(val navController: NavController) :
    BaseRecyclerViewAdapter<What, IvFilterListBinding>() {
    override fun getLayout() = R.layout.iv_filter_list

    override fun onBindViewHolder(
        holder: Companion.BaseViewHolder<IvFilterListBinding>,
        position: Int
    ) {
        holder.binding.apply {
            tv.setText(items[position].name)
            lLayout.setOnClickListener {
                listener?.invoke(it, items[position], position)
            }
        }

    }
}