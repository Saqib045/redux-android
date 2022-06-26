package com.devsaar.redux_android.models.getpostresponse

import android.os.Parcel
import android.os.Parcelable

data class PostsMetadata(
    val meta_id: Int,
    val meta_key: String?,
    val meta_value: MetaValue?,
    val post_id: Int
) : Parcelable {
    constructor(parcel: Parcel) : this(
        parcel.readInt(),
        parcel.readString(),
        parcel.readParcelable(MetaValue::class.java.classLoader),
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

    companion object CREATOR : Parcelable.Creator<PostsMetadata> {
        override fun createFromParcel(parcel: Parcel): PostsMetadata {
            return PostsMetadata(parcel)
        }

        override fun newArray(size: Int): Array<PostsMetadata?> {
            return arrayOfNulls(size)
        }
    }
}