package com.devsaar.redux_android.adapters

import androidx.navigation.NavController
import com.devsaar.redux_android.R
import com.devsaar.redux_android.base.BaseRecyclerViewAdapter
import com.devsaar.redux_android.databinding.IvBlogsBinding
import com.devsaar.redux_android.fragments.BlogsFragmentDirections
import com.devsaar.redux_android.fragments.EventsFragmentDirections
import com.devsaar.redux_android.models.getpostresponse.GetPostData
import com.devsaar.redux_android.utils.Utils

class PostsAdapter(val navController: NavController) :
    BaseRecyclerViewAdapter<GetPostData, IvBlogsBinding>() {
    override fun getLayout() = R.layout.iv_blogs

    override fun onBindViewHolder(
        holder: Companion.BaseViewHolder<IvBlogsBinding>,
        position: Int
    ) {
        holder.binding.apply {
            Utils.setImageViewWithCoil(items[position].banner, iv)
            tvDate.setText(Utils.newDateFormat(items[position].post_date))
            tvTitle.setText(items[position].post_title)
            cv.setOnClickListener {
                val action =
                    BlogsFragmentDirections.actionBlogsFragmentToBlogFragment(
                        items[position]
                    )
                navController.navigate(action)
            }
        }

    }
}