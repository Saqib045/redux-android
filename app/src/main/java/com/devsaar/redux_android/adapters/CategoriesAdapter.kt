package com.devsaar.redux_android.adapters

import androidx.navigation.NavController
import com.devsaar.redux_android.R
import com.devsaar.redux_android.base.BaseRecyclerViewAdapter

import com.devsaar.redux_android.utils.Utils

//class CategoriesAdapter (val navController: NavController) : BaseRecyclerViewAdapter<GetCategoriesData, IvCategoryBinding>() {
//    override fun getLayout() = R.layout.iv_category
//
//    override fun onBindViewHolder(
//        holder: Companion.BaseViewHolder<IvCategoryBinding>,
//        position: Int
//    ) {
//        holder.binding.apply {
//            Utils.setImageViewWithCoil(items[position].pic,iv)
//            tv.setText(items[position].name)
//            cv.setOnClickListener {
//                listener?.invoke(it, items[position], position)
//            }
//        }
//
//    }
//}