package com.devsaar.redux_android.models.getsubcategoriesresponse

import android.os.Parcel
import android.os.Parcelable

data class BusinessHours(
    val Friday: Monday?,
    val Monday: Monday?,
    val Thursday: Monday?,
    val Tuesday: Monday?,
    val Wednesday: Monday?,
    val Sunday: Monday?,
    val Saturday: Monday?
) : Parcelable {
    constructor(parcel: Parcel) : this(
        parcel.readParcelable(com.devsaar.redux_android.models.getsubcategoriesresponse.Monday::class.java.classLoader),
        parcel.readParcelable(com.devsaar.redux_android.models.getsubcategoriesresponse.Monday::class.java.classLoader),
        parcel.readParcelable(com.devsaar.redux_android.models.getsubcategoriesresponse.Monday::class.java.classLoader),
        parcel.readParcelable(com.devsaar.redux_android.models.getsubcategoriesresponse.Monday::class.java.classLoader),
        parcel.readParcelable(com.devsaar.redux_android.models.getsubcategoriesresponse.Monday::class.java.classLoader),
        parcel.readParcelable(com.devsaar.redux_android.models.getsubcategoriesresponse.Monday::class.java.classLoader),
        parcel.readParcelable(com.devsaar.redux_android.models.getsubcategoriesresponse.Monday::class.java.classLoader)
    ) {
    }

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeParcelable(Friday, flags)
        parcel.writeParcelable(Monday, flags)
        parcel.writeParcelable(Thursday, flags)
        parcel.writeParcelable(Tuesday, flags)
        parcel.writeParcelable(Wednesday, flags)
        parcel.writeParcelable(Sunday, flags)
        parcel.writeParcelable(Saturday, flags)
    }

    override fun describeContents(): Int {
        return 0
    }

    companion object CREATOR : Parcelable.Creator<BusinessHours> {
        override fun createFromParcel(parcel: Parcel): BusinessHours {
            return BusinessHours(parcel)
        }

        override fun newArray(size: Int): Array<BusinessHours?> {
            return arrayOfNulls(size)
        }
    }
}