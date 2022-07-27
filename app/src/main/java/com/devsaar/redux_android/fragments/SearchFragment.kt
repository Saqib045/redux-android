package com.devsaar.redux_android.fragments

import android.os.Bundle
import android.text.Html
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ExpandableListAdapter
import android.widget.ExpandableListView
import android.widget.Toast
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.NavController
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.devsaar.redux_android.R
import com.devsaar.redux_android.adapters.CustomExpandableList
import com.devsaar.redux_android.base.BaseActivityWithoutVM
import com.devsaar.redux_android.base.BaseFragment
import com.devsaar.redux_android.base.BaseFragmentWithoutVM
import com.devsaar.redux_android.databinding.FragmentEventBinding
import com.devsaar.redux_android.databinding.FragmentEventsBinding
import com.devsaar.redux_android.databinding.FragmentHomeBinding
import com.devsaar.redux_android.databinding.FragmentShoppingBinding
import com.devsaar.redux_android.utils.Utils
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayer
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.AbstractYouTubePlayerListener


class SearchFragment : BaseFragmentWithoutVM<FragmentEventBinding>() {
    private lateinit var navController: NavController
    val args: SearchFragmentArgs by navArgs()
    var location = ""
    var startDateUTC = ""
    var endDateUTC = ""
    var webUrl = ""
    val expandableListDetail = HashMap<String, List<String>>()
    private var adapter: ExpandableListAdapter? = null
    private var titleList: List<String>? = null
    override fun getViewBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ) = FragmentEventBinding.inflate(inflater, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        init()
        setListener()

    }

    override fun init() {
        navController = findNavController()
//        initExpandList()
        setData()

    }


    override fun setListener() {
        binding.apply {
            ivBack.setOnClickListener {
                navController.navigateUp()
            }
            cLocation.setOnClickListener {
                if (location != null) {
                    Utils.openLocationOnMap(
                        Utils.getLocationFromAddress(location)?.latitude!!,
                        Utils.getLocationFromAddress(location)?.longitude!!,
                        location,
                        requireActivity()
                    )
                }
            }
        }
    }

    fun setData() {
        binding.apply {
            tvTitle.setText(args.serachData.post_title)
            setYoutubeVideo()
            if (args.serachData.post_content!!.isNotEmpty()) {
                //remove all html tags
                tvAboutValue.setText(Html.fromHtml(args.serachData.post_content).toString())
            }
            setEventDetail()
//            2022-07-28 18:30:00
            Utils.changeDateFormat("")
            tvDate.setText(

                "${Utils.changeDateFormat(startDateUTC)} to ${Utils.changeDateFormat(endDateUTC)}"
            )
            tvTime.setText(
                "${Utils.changeDateFormatToTime(startDateUTC)} to ${
                    Utils.changeDateFormatToTime(
                        endDateUTC
                    )
                }"
            )
        }

    }

    fun setYoutubeVideo() {
        if (isNetworkConnected()) {
            val videoUrl = Utils.youtubeLinkFromString(args.serachData.post_content!!)
            if (videoUrl.isNotEmpty()) {
                binding.vd.visibility = View.VISIBLE
                lifecycle.addObserver(binding.vd)
                binding.vd.addYouTubePlayerListener(object : AbstractYouTubePlayerListener() {
                    override fun onReady(youTubePlayer: YouTubePlayer) {
                        try {
                            val videoId = Utils.getYoutubeVideoId(videoUrl)
                            youTubePlayer.loadVideo(videoId!!, 5f)
                        } catch (e: Exception) {
                            Log.d("videoexception", e.toString())
                        }
                    }
                })
            }
        } else {
            showSnackBar(getString(R.string.no_internet))
        }
    }

    fun setEventDetail() {
        binding.apply {
            if (args.serachData.meta_value!!.isNotEmpty()) {
                Utils.setImageViewWithCoil(args.serachData.meta_value, ivEvent)
            }
            tvAbout.visibility = View.GONE
            tvAboutValue.visibility = View.GONE
            cDate.visibility = View.GONE

            tvTitle.setText(args.serachData.post_title)
            tvOpen.visibility = View.VISIBLE
            tvOpen.setText(args.serachData.ping_status)


            if (args.serachData.post_content != null) {
                tvAbout.visibility = View.VISIBLE
                tvAboutValue.visibility = View.VISIBLE
                tvAboutValue.setText(Html.fromHtml(args.serachData.post_content))
            }
            if (args.serachData.address != null) {
                if (args.serachData.address!!.isNotEmpty()) {
                    tvLocation.visibility = View.VISIBLE
                    location = args.serachData.address!!
                    tvLocation.setText(args.serachData.address)
                }
            }
            for (i in args.serachData.post_metadata!!) {
//                if (i.image != null) {
//                    Utils.setImageViewWithCoil(i.image, ivEvent)
//                }
//                if (i.meta_key == "_EventVenueID") {
//                    if (i.event_detail!!.trim { it <= ' ' }.isNotEmpty()) {
//                        cLocation.visibility = View.VISIBLE
//                        location = i.event_detail!!
//                        tvLocation.setText(i.event_detail)
//                    }
//                }
                if (i.meta_key == "_EventStartDateUTC") {
                    cDate.visibility = View.VISIBLE
                    startDateUTC = i.meta_value!!
                }
                if (i.meta_key == "_EventEndDateUTC") {
                    cDate.visibility = View.VISIBLE
                    endDateUTC = i.meta_value!!
                }
                if (i.meta_key == "_EventURL") {
                    cWeb.visibility = View.VISIBLE
                    webUrl = i.meta_value!!
                    tvWeb.setText(i.meta_value)
                }
            }
        }
    }



//    fun setExpandListData() {
//        val myFavCricketPlayers: MutableList<String> = ArrayList()
//        myFavCricketPlayers.add("MS.Dhoni")
//        myFavCricketPlayers.add("Sehwag")
//        myFavCricketPlayers.add("Shane Watson")
//        myFavCricketPlayers.add("Ricky Ponting")
//        myFavCricketPlayers.add("Shahid Afridi")
//        val myFavFootballPlayers: MutableList<String> = ArrayList()
//        myFavFootballPlayers.add("Cristiano Ronaldo")
//        myFavFootballPlayers.add("Lionel Messi")
//        myFavFootballPlayers.add("Gareth Bale")
//        myFavFootballPlayers.add("Neymar JR")
//        myFavFootballPlayers.add("David de Gea")
//        val myFavTennisPlayers: MutableList<String> = ArrayList()
//        myFavTennisPlayers.add("Roger Federer")
//        myFavTennisPlayers.add("Rafael Nadal")
//        myFavTennisPlayers.add("Andy Murray")
//        myFavTennisPlayers.add("Novak Jokovic")
//        myFavTennisPlayers.add("Sania Mirza")
//        expandableListDetail["CRICKET PLAYERS"] = myFavCricketPlayers
//        expandableListDetail["FOOTBALL PLAYERS"] = myFavFootballPlayers
//        expandableListDetail["TENNIS PLAYERS"] = myFavTennisPlayers
//    }
//
//    fun initExpandList() {
//        val listData = expandableListDetail
//        titleList = ArrayList(listData.keys)
//        adapter =
//            CustomExpandableList(requireContext(), navController,)
//        binding.expendableList.setAdapter(adapter)
//        binding.expendableList.setOnGroupExpandListener { groupPosition ->
//            Toast.makeText(
//                context,
//                (titleList as ArrayList<String>)[groupPosition] + " List Expanded.",
//                Toast.LENGTH_SHORT
//            ).show()
//        }
//        binding.expendableList.setOnGroupCollapseListener { groupPosition ->
//            Toast.makeText(
//                context,
//                (titleList as ArrayList<String>)[groupPosition] + " List Collapsed.",
//                Toast.LENGTH_SHORT
//            ).show()
//        }
//        binding.expendableList.setOnChildClickListener { _, _, groupPosition, childPosition, _ ->
//            Toast.makeText(
//                context,
//                "Clicked: " + (titleList as ArrayList<String>)[groupPosition] + " -> " + listData[(
//                        titleList as
//                                ArrayList<String>
//                        )
//                        [groupPosition]]!!.get(
//                    childPosition
//                ),
//                Toast.LENGTH_SHORT
//            ).show()
//            false
//        }
//    }
}