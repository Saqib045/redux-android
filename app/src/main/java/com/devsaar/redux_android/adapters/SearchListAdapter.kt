package com.devsaar.redux_android.adapters

import android.view.View
import androidx.navigation.NavController
import com.devsaar.redux_android.R
import com.devsaar.redux_android.base.BaseRecyclerViewAdapter
import com.devsaar.redux_android.databinding.IvBlogsBinding
import com.devsaar.redux_android.databinding.IvShoppingBinding
import com.devsaar.redux_android.fragments.BlogsFragmentDirections
import com.devsaar.redux_android.fragments.SearchListFragmentDirections
import com.devsaar.redux_android.models.getpostresponse.GetPostData
import com.devsaar.redux_android.models.getsearchlistresponse.GetSearchListData
import com.devsaar.redux_android.utils.Utils

class SearchListAdapter (val navController: NavController) :
    BaseRecyclerViewAdapter<GetSearchListData, IvShoppingBinding>() {
    override fun getLayout() = R.layout.iv_shopping

    override fun onBindViewHolder(
        holder: Companion.BaseViewHolder<IvShoppingBinding>,
        position: Int
    ) {
        holder.binding.apply {
            tvTitle.setText(items[position].post_title)
            tvOpen.setText(items[position].ping_status)
            if (items[position].address!=null) {
                if (items[position].address!!.isNotEmpty()) {
                    tvLocation.visibility = View.VISIBLE
                    tvLocation.setText(items[position].address)
                }
            }
            if(items[position].meta_value!!.isNotEmpty()) {
                Utils.setImageViewWithCoil(items[position].meta_value,iv)
            }

            cv.setOnClickListener {
                val action =
                    SearchListFragmentDirections.actionSearchListFragmentToSearchFragment(
                        items[position]
                    )
                navController.navigate(action)
            }
        }

    }
}