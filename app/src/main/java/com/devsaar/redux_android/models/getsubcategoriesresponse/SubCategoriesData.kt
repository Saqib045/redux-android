package com.devsaar.redux_android.models.getsubcategoriesresponse

import android.os.Parcel
import android.os.Parcelable

data class SubCategoriesData(
    val ID: Int,
    val address: String?,
    val business_hours: BusinessHours?,
    val comment_count: Int,
    val comment_status: String?,
    val count: Int,
    val description: String?,
    val guid: String?,
    val latitude: String?,
    val longitude: String?,
    val menu_order: Int,
    val meta_id: Int,
    val meta_key: String?,
    val meta_value: String?,
    val object_id: Int,
    val parent: Int,
    val phone: String?,
    val ping_status: String?,
    val pinged: String?,
    val post_author: Int,
    val post_content: String?,
    val post_content_filtered: String?,
    val post_date: String?,
    val post_date_gmt: String?,
    val post_excerpt: String?,
    val post_metadata: List<GetSubCategoriesPostMetadata>?,
    val post_mime_type: String?,
    val post_modified: String?,
    val post_modified_gmt: String?,
    val post_name: String?,
    val post_parent: Int,
    val post_password: String?,
    val post_status: String?,
    val post_title: String?,
    val post_type: String?,
    val taxonomy: String?,
    val term_id: Int,
    val term_order: Int,
    val term_taxonomy_id: Int,
    val to_ping: String?,
    val website: String?,
    val open_status:String?
) : Parcelable {
    constructor(parcel: Parcel) : this(
        parcel.readInt(),
        parcel.readString(),
        parcel.readParcelable(BusinessHours::class.java.classLoader),
        parcel.readInt(),
        parcel.readString(),
        parcel.readInt(),
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readInt(),
        parcel.readInt(),
        parcel.readString(),
        parcel.readString(),
        parcel.readInt(),
        parcel.readInt(),
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readInt(),
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.createTypedArrayList(GetSubCategoriesPostMetadata),
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readInt(),
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readInt(),
        parcel.readInt(),
        parcel.readInt(),
        parcel.readString(),
        parcel.readString(),
        parcel.readString()
    ) {
    }

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeInt(ID)
        parcel.writeString(address)
        parcel.writeParcelable(business_hours, flags)
        parcel.writeInt(comment_count)
        parcel.writeString(comment_status)
        parcel.writeInt(count)
        parcel.writeString(description)
        parcel.writeString(guid)
        parcel.writeString(latitude)
        parcel.writeString(longitude)
        parcel.writeInt(menu_order)
        parcel.writeInt(meta_id)
        parcel.writeString(meta_key)
        parcel.writeString(meta_value)
        parcel.writeInt(object_id)
        parcel.writeInt(parent)
        parcel.writeString(phone)
        parcel.writeString(ping_status)
        parcel.writeString(pinged)
        parcel.writeInt(post_author)
        parcel.writeString(post_content)
        parcel.writeString(post_content_filtered)
        parcel.writeString(post_date)
        parcel.writeString(post_date_gmt)
        parcel.writeString(post_excerpt)
        parcel.writeTypedList(post_metadata)
        parcel.writeString(post_mime_type)
        parcel.writeString(post_modified)
        parcel.writeString(post_modified_gmt)
        parcel.writeString(post_name)
        parcel.writeInt(post_parent)
        parcel.writeString(post_password)
        parcel.writeString(post_status)
        parcel.writeString(post_title)
        parcel.writeString(post_type)
        parcel.writeString(taxonomy)
        parcel.writeInt(term_id)
        parcel.writeInt(term_order)
        parcel.writeInt(term_taxonomy_id)
        parcel.writeString(to_ping)
        parcel.writeString(website)
        parcel.writeString(open_status)
    }

    override fun describeContents(): Int {
        return 0
    }

    companion object CREATOR : Parcelable.Creator<SubCategoriesData> {
        override fun createFromParcel(parcel: Parcel): SubCategoriesData {
            return SubCategoriesData(parcel)
        }

        override fun newArray(size: Int): Array<SubCategoriesData?> {
            return arrayOfNulls(size)
        }
    }
}