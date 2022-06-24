package com.devsaar.redux_android.adapters

import androidx.navigation.NavController
import com.devsaar.redux_android.R
import com.devsaar.redux_android.base.BaseRecyclerViewAdapter
import com.devsaar.redux_android.utils.Utils

//class OffersAdapter(val navController: NavController) :
//    BaseRecyclerViewAdapter<GetOffersData, IvLayoutOfferBinding>() {
//    override fun getLayout() = R.layout.iv_layout_offer
//
//    override fun onBindViewHolder(
//        holder: Companion.BaseViewHolder<IvLayoutOfferBinding>,
//        position: Int
//    ) {
//        holder.binding.apply {
//            Utils.setImageViewWithCoil(items[position].pic, iv)
//            offerData = items[position]
//            cv.setOnClickListener {
//                listener?.invoke(it, items[position], position)
//            }
//        }
//
//    }
//}