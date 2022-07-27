package com.devsaar.redux_android.models.geteventsresponse

import android.os.Parcel
import android.os.Parcelable

data class GetEventsPostMetadata(
    val event_detail: String?,
    val image: String?,
    val meta_id: Int,
    val meta_key: String?,
    val meta_value: String?,
    val post_id: Int
) : Parcelable {
    constructor(parcel: Parcel) : this(
        parcel.readString(),
        parcel.readString(),
        parcel.readInt(),
        parcel.readString(),
        parcel.readString(),
        parcel.readInt()
    ) {
    }

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeString(event_detail)
        parcel.writeString(image)
        parcel.writeInt(meta_id)
        parcel.writeString(meta_key)
        parcel.writeString(meta_value)
        parcel.writeInt(post_id)
    }

    override fun describeContents(): Int {
        return 0
    }

    companion object CREATOR : Parcelable.Creator<GetEventsPostMetadata> {
        override fun createFromParcel(parcel: Parcel): GetEventsPostMetadata {
            return GetEventsPostMetadata(parcel)
        }

        override fun newArray(size: Int): Array<GetEventsPostMetadata?> {
            return arrayOfNulls(size)
        }
    }
}