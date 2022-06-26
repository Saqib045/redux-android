package com.devsaar.redux_android.models.getsubcategoriesresponse

import android.os.Parcel
import android.os.Parcelable
import com.devsaar.redux_android.models.getsearchlistresponse.GetSearchListImage

data class GetSubCategoriesPostMetadata(
    val images: List<GetSearchListImage>?,
    val meta_id: Int,
    val meta_key: String?,
    val meta_value: String?,
    val post_id: Int,
    val thumbnail_image: String?
) : Parcelable {
    constructor(parcel: Parcel) : this(
        parcel.createTypedArrayList(GetSearchListImage),
        parcel.readInt(),
        parcel.readString(),
        parcel.readString(),
        parcel.readInt(),
        parcel.readString()
    ) {
    }

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeTypedList(images)
        parcel.writeInt(meta_id)
        parcel.writeString(meta_key)
        parcel.writeString(meta_value)
        parcel.writeInt(post_id)
        parcel.writeString(thumbnail_image)
    }

    override fun describeContents(): Int {
        return 0
    }

    companion object CREATOR : Parcelable.Creator<GetSubCategoriesPostMetadata> {
        override fun createFromParcel(parcel: Parcel): GetSubCategoriesPostMetadata {
            return GetSubCategoriesPostMetadata(parcel)
        }

        override fun newArray(size: Int): Array<GetSubCategoriesPostMetadata?> {
            return arrayOfNulls(size)
        }
    }
}