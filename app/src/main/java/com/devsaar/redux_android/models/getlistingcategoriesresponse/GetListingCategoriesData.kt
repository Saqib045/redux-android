package com.devsaar.redux_android.models.getlistingcategoriesresponse

import android.os.Parcel
import android.os.Parcelable

data class GetListingCategoriesData(
    val count: Int,
    val description: String?,
    val meta_id: Int,
    val meta_key: String?,
    val meta_value: String?,
    val name: String?,
    val parent: Int,
    val slug: String?,
    val taxonomy: String?,
    val term_group: Int,
    val term_id: Int,
    val term_order: Int,
    val term_taxonomy_id: Int
) : Parcelable {
    constructor(parcel: Parcel) : this(
        parcel.readInt(),
        parcel.readString(),
        parcel.readInt(),
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readInt(),
        parcel.readString(),
        parcel.readString(),
        parcel.readInt(),
        parcel.readInt(),
        parcel.readInt(),
        parcel.readInt()
    ) {
    }

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeInt(count)
        parcel.writeString(description)
        parcel.writeInt(meta_id)
        parcel.writeString(meta_key)
        parcel.writeString(meta_value)
        parcel.writeString(name)
        parcel.writeInt(parent)
        parcel.writeString(slug)
        parcel.writeString(taxonomy)
        parcel.writeInt(term_group)
        parcel.writeInt(term_id)
        parcel.writeInt(term_order)
        parcel.writeInt(term_taxonomy_id)
    }

    override fun describeContents(): Int {
        return 0
    }

    companion object CREATOR : Parcelable.Creator<GetListingCategoriesData> {
        override fun createFromParcel(parcel: Parcel): GetListingCategoriesData {
            return GetListingCategoriesData(parcel)
        }

        override fun newArray(size: Int): Array<GetListingCategoriesData?> {
            return arrayOfNulls(size)
        }
    }
}