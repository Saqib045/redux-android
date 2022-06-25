package com.devsaar.redux_android.activities

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import com.devsaar.redux_android.base.BaseActivityWithoutVM
import com.devsaar.redux_android.databinding.ActivitySplashBinding


class SplashActivity : BaseActivityWithoutVM<ActivitySplashBinding>() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(mViewBinding.root)
        init()
    }

    override fun getViewBinding(): ActivitySplashBinding =
        ActivitySplashBinding.inflate(layoutInflater)

    override fun init() {

        Handler(Looper.getMainLooper()).postDelayed({
            navigateAndClearBackStack(HomeDashboardActivity::class.java)
        }, 2000)


    }

    override fun setListener() {

    }

}
