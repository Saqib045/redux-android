package com.devsaar.redux_android.models.getsubcategoriesresponse

import android.os.Parcel
import android.os.Parcelable

data class Monday(
    val close: String?,
    val `open`: String?,
    val dayName: String?
) : Parcelable {
    constructor(parcel: Parcel) : this(
        parcel.readString(),
        parcel.readString(),
        parcel.readString()
    ) {
    }

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeString(close)
        parcel.writeString(open)
        parcel.writeString(dayName)
    }

    override fun describeContents(): Int {
        return 0
    }

    companion object CREATOR : Parcelable.Creator<Monday> {
        override fun createFromParcel(parcel: Parcel): Monday {
            return Monday(parcel)
        }

        override fun newArray(size: Int): Array<Monday?> {
            return arrayOfNulls(size)
        }
    }
}