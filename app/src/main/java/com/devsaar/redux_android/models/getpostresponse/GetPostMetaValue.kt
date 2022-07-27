package com.devsaar.redux_android.models.getpostresponse

import android.os.Parcel
import android.os.Parcelable

data class GetPostMetaValue(
    val lp_post_banner: String?
) : Parcelable {
    constructor(parcel: Parcel) : this(parcel.readString()) {
    }

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeString(lp_post_banner)
    }

    override fun describeContents(): Int {
        return 0
    }

    companion object CREATOR : Parcelable.Creator<GetPostMetaValue> {
        override fun createFromParcel(parcel: Parcel): GetPostMetaValue {
            return GetPostMetaValue(parcel)
        }

        override fun newArray(size: Int): Array<GetPostMetaValue?> {
            return arrayOfNulls(size)
        }
    }
}