package com.devsaar.redux_android.adapters

import android.content.Context
import android.view.View
import androidx.navigation.NavController
import coil.load
import com.devsaar.redux_android.R
import com.devsaar.redux_android.base.BaseRecyclerViewAdapter
import com.devsaar.redux_android.databinding.IvBlogsBinding
import com.devsaar.redux_android.databinding.IvShoppingBinding
import com.devsaar.redux_android.fragments.BlogsFragmentDirections
import com.devsaar.redux_android.fragments.SearchListFragmentDirections
import com.devsaar.redux_android.models.getpostresponse.GetPostData
import com.devsaar.redux_android.models.getsearchlistresponse.GetSearchListData
import com.devsaar.redux_android.utils.Utils

class SearchListAdapter (val navController: NavController,val context: Context) :
    BaseRecyclerViewAdapter<GetSearchListData, IvShoppingBinding>() {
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
                if (i.images != null) {
                    Utils.setImageViewWithCoil(i.images[0].guid, iv)
                }
            }

            mainCv.setOnClickListener {
                val action =
                    SearchListFragmentDirections.actionSearchListFragmentToSearchFragment(
                        items[position]
                    )
                navController.navigate(action)
            }
        }

    }
}