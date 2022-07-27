package com.devsaar.redux_android.models.getpostresponse

import android.os.Parcel
import android.os.Parcelable

data class GetPostData(
    val current_page: Int,
    val `data`: List<PostData>?,
    val first_page_url: String?,
    val from: Int,
    val last_page: Int,
    val last_page_url: String?,
    val links: List<GetPostLink>?,
    val next_page_url: String?,
    val path: String?,
    val per_page: Int,
    val prev_page_url: String?,
    val to: Int,
    val total: Int
) : Parcelable {
    constructor(parcel: Parcel) : this(
        parcel.readInt(),
        parcel.createTypedArrayList(PostData),
        parcel.readString(),
        parcel.readInt(),
        parcel.readInt(),
        parcel.readString(),
        parcel.createTypedArrayList(GetPostLink),
        parcel.readString(),
        parcel.readString(),
        parcel.readInt(),
        parcel.readString(),
        parcel.readInt(),
        parcel.readInt()
    ) {
    }

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeInt(current_page)
        parcel.writeTypedList(data)
        parcel.writeString(first_page_url)
        parcel.writeInt(from)
        parcel.writeInt(last_page)
        parcel.writeString(last_page_url)
        parcel.writeTypedList(links)
        parcel.writeString(next_page_url)
        parcel.writeString(path)
        parcel.writeInt(per_page)
        parcel.writeString(prev_page_url)
        parcel.writeInt(to)
        parcel.writeInt(total)
    }

    override fun describeContents(): Int {
        return 0
    }

    companion object CREATOR : Parcelable.Creator<GetPostData> {
        override fun createFromParcel(parcel: Parcel): GetPostData {
            return GetPostData(parcel)
        }

        override fun newArray(size: Int): Array<GetPostData?> {
            return arrayOfNulls(size)
        }
    }
}