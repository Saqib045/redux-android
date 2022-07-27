package com.devsaar.redux_android.models.getpostresponse

import android.os.Parcel
import android.os.Parcelable

data class GetPostMetadata(
    val meta_id: Int,
    val meta_key: String?,
    val meta_value: GetPostMetaValue?,
    val post_id: Int
) : Parcelable {
    constructor(parcel: Parcel) : this(
        parcel.readInt(),
        parcel.readString(),
        parcel.readParcelable(GetPostMetaValue::class.java.classLoader),
        parcel.readInt()
    ) {
    }

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeInt(meta_id)
        parcel.writeString(meta_key)
        parcel.writeParcelable(meta_value, flags)
        parcel.writeInt(post_id)
    }

    override fun describeContents(): Int {
        return 0
    }

    companion object CREATOR : Parcelable.Creator<GetPostMetadata> {
        override fun createFromParcel(parcel: Parcel): GetPostMetadata {
            return GetPostMetadata(parcel)
        }

        override fun newArray(size: Int): Array<GetPostMetadata?> {
            return arrayOfNulls(size)
        }
    }
}