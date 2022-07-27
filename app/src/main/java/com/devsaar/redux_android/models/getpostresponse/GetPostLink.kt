package com.devsaar.redux_android.models.getpostresponse

import android.os.Parcel
import android.os.Parcelable

data class GetPostLink(
    val active: Boolean,
    val label: String?,
    val url: String?
) : Parcelable {
    constructor(parcel: Parcel) : this(
        parcel.readByte() != 0.toByte(),
        parcel.readString(),
        parcel.readString()
    ) {
    }

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeByte(if (active) 1 else 0)
        parcel.writeString(label)
        parcel.writeString(url)
    }

    override fun describeContents(): Int {
        return 0
    }

    companion object CREATOR : Parcelable.Creator<GetPostLink> {
        override fun createFromParcel(parcel: Parcel): GetPostLink {
            return GetPostLink(parcel)
        }

        override fun newArray(size: Int): Array<GetPostLink?> {
            return arrayOfNulls(size)
        }
    }
}