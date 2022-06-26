package com.devsaar.redux_android.models.getpostresponse

import android.os.Parcel
import android.os.Parcelable

data class MetaValue(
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

    companion object CREATOR : Parcelable.Creator<MetaValue> {
        override fun createFromParcel(parcel: Parcel): MetaValue {
            return MetaValue(parcel)
        }

        override fun newArray(size: Int): Array<MetaValue?> {
            return arrayOfNulls(size)
        }
    }
}