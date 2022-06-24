package com.devsaar.redux_android.activities

import android.os.Bundle
import android.view.View
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.devsaar.redux_android.R
import com.devsaar.redux_android.base.BaseActivityWithoutVM
import com.devsaar.redux_android.databinding.ActivityHomeDashboardBinding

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
        window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
        mViewBinding.navView.setupWithNavController(navController)
//        navController.addOnDestinationChangedListener { controller, destination, arguments ->
//
//            when (destination.id) {
//                R.id.homeFragment -> {
//                    mViewBinding.navView.visibility = View.VISIBLE
//                }
//                R.id.reviewsFragment -> {
//                    mViewBinding.navView.visibility = View.VISIBLE
//                }
//                R.id.yourDetailsFragment -> {
//                    mViewBinding.navView.visibility = View.VISIBLE
//                }
//                else -> {
//                    mViewBinding.navView.visibility = View.GONE
//                }
//            }
//        }
    }

    override fun setListener() {

    }

}
