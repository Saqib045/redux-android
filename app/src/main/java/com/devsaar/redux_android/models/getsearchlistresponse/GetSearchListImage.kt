package com.devsaar.redux_android.models.getsearchlistresponse

import android.os.Parcel
import android.os.Parcelable

data class GetSearchListImage(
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

    companion object CREATOR : Parcelable.Creator<GetSearchListImage> {
        override fun createFromParcel(parcel: Parcel): GetSearchListImage {
            return GetSearchListImage(parcel)
        }

        override fun newArray(size: Int): Array<GetSearchListImage?> {
            return arrayOfNulls(size)
        }
    }
}