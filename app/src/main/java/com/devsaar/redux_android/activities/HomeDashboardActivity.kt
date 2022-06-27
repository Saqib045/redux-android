package com.devsaar.redux_android.activities

import android.os.Build
import android.os.Bundle
import android.view.View
import android.view.Window
import android.view.WindowManager
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.devsaar.redux_android.R
import com.devsaar.redux_android.base.BaseActivityWithoutVM
import com.devsaar.redux_android.databinding.ActivityHomeDashboardBinding


class HomeDashboardActivity : BaseActivityWithoutVM<ActivityHomeDashboardBinding>() {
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
        if (Build.VERSION.SDK_INT >= 21) {
            val window = this.window
            window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS)
            window.clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS)
            window.statusBarColor = this.resources.getColor(R.color.purple_500)
        }
        navController = navFragment.navController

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
