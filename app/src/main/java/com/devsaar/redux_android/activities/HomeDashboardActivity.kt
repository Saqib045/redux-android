package com.devsaar.redux_android.activities

import android.os.Build
import android.os.Bundle
import android.view.View
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.devsaar.redux_android.R
import com.devsaar.redux_android.base.BaseActivityWithoutVM
import com.devsaar.redux_android.databinding.ActivityHomeDashboardBinding
import com.devsaar.redux_android.utils.Utils

class HomeDashboardActivity: BaseActivityWithoutVM<ActivityHomeDashboardBinding>() {
    private lateinit var navController: NavController
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(mViewBinding.root)
        init()
        setListener()
    }

    override fun getViewBinding(): ActivityHomeDashboardBinding =
        ActivityHomeDashboardBinding.inflate(layoutInflater)

    override fun init() {
        val navFragment =
            supportFragmentManager.findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        navController = navFragment.navController
//        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
//            window.setDecorFitsSystemWindows(false)
//        } else {
//            window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_FULLSCREEN
//        }
        mViewBinding.navView.setupWithNavController(navController)
        navController.addOnDestinationChangedListener { controller, destination, arguments ->

            when (destination.id) {
                R.id.homeFragment -> {
                    mViewBinding.navView.visibility = View.VISIBLE
                }
                R.id.eventsFragment -> {
                    mViewBinding.navView.visibility = View.VISIBLE
                }
                R.id.blogsFragment -> {
                    mViewBinding.navView.visibility = View.VISIBLE
                }
                else -> {
                    mViewBinding.navView.visibility = View.GONE
                }
            }
        }
    }

    override fun setListener() {

    }

}
