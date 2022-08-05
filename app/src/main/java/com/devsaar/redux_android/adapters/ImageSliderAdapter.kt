package com.devsaar.redux_android.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import com.devsaar.redux_android.R
import com.devsaar.redux_android.utils.Utils
import com.smarteist.autoimageslider.SliderViewAdapter

    class ImageSliderAdapter(data: ArrayList<String>) : SliderViewAdapter<ImageSliderAdapter.Holder>() {
    private val dataList = data
    override fun getCount(): Int {
        return dataList.size
    }

    public class Holder(itemView: View?) : SliderViewAdapter.ViewHolder(itemView) {
        val imageView: ImageView? =itemView?.findViewById<ImageView>(R.id.iv_image)
    }

    override fun onCreateViewHolder(parent: ViewGroup?): Holder {
        val view=LayoutInflater.from(parent?.context).inflate(R.layout.slider_item,parent,false)
        return Holder(view)
    }

    override fun onBindViewHolder(viewHolder: Holder?, position: Int) {
        Utils.setImageViewWithCoil(dataList[position], viewHolder?.imageView)
    }
}