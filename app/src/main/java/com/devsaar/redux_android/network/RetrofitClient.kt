package com.devsaar.redux_android.network

import com.devsaar.redux_android.R
import com.devsaar.redux_android.interfaces.APIService
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit


class RetrofitClient() {

    val webServices: APIService
        get() = retrofit!!.create(APIService::class.java)

    companion object {
        private var retrofit: Retrofit? = null
        private var mInstance: RetrofitClient? = null

        @get:Synchronized
        val instance: RetrofitClient?
            get() {
                if (mInstance == null) {
                    mInstance = RetrofitClient()
                }
                return mInstance
            }


    }

    init {
        val client: OkHttpClient = OkHttpClient.Builder()
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .writeTimeout(30, TimeUnit.SECONDS)
            .build()

        retrofit = Retrofit.Builder()
            .baseUrl(com.devsaar.redux_android.activities.MyApp.context.getString(R.string.BASE_URL))
            .addConverterFactory(GsonConverterFactory.create())
            .client(client)
            .build()
    }


}