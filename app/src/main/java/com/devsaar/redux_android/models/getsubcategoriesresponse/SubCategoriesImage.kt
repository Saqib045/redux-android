package com.devsaar.redux_android.models.getsubcategoriesresponse

import android.os.Parcel
import android.os.Parcelable

data class SubCategoriesImage(
    val guid: String?
) : Parcelable {
    constructor(parcel: Parcel) : this(parcel.readString()) {
    }

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeString(guid)
    }

    override fun describeContents(): Int {
        return 0
    }

    companion object CREATOR : Parcelable.Creator<SubCategoriesImage> {
        override fun createFromParcel(parcel: Parcel): SubCategoriesImage {
            return SubCategoriesImage(parcel)
        }

        override fun newArray(size: Int): Array<SubCategoriesImage?> {
            return arrayOfNulls(size)
        }
    }
}