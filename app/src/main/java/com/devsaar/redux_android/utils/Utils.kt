package  com.devsaar.redux_android.utils

import android.annotation.SuppressLint
import android.app.Activity
import okhttp3.*
import com.pixplicity.sharp.Sharp
import android.app.DatePickerDialog.OnDateSetListener
import android.app.TimePickerDialog
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.location.Address
import android.location.Geocoder
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.net.Uri
import android.os.Build
import android.text.Html
import android.text.Spanned
import android.util.Base64
import android.util.Config.DEBUG
import android.util.Log
import android.view.View
import android.view.WindowManager
import android.widget.*
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AlertDialog

import com.google.android.material.button.MaterialButton
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.snackbar.Snackbar
import  com.devsaar.redux_android.R
import java.io.ByteArrayOutputStream
import java.io.IOException
import java.io.InputStream
import java.math.BigDecimal
import java.nio.charset.StandardCharsets
import java.text.DateFormat
import java.text.ParseException
import java.text.SimpleDateFormat
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.*
import android.location.LocationManager
import coil.Coil
import coil.ImageLoader

import coil.load
import coil.request.ImageRequest
import com.devsaar.redux_android.activities.MyApp.Companion.context
import com.google.android.gms.maps.model.LatLng
import okhttp3.OkHttpClient
import java.util.regex.Matcher
import java.util.regex.Pattern


object Utils {


    // For bitmap Conversion from Base64
    fun decodeImage(bitmap: String): Bitmap {
        val pureBase64Encoded = bitmap.substring(bitmap.indexOf(",") + 1)
        val decodedString = Base64.decode(pureBase64Encoded, Base64.DEFAULT)
        return BitmapFactory.decodeByteArray(decodedString, 0, decodedString.size)
    }

    fun removeHtmlTags(content:String):String {
       return content.replace("/<(.|\n)*?>/g", "")
    }

    //Load youtube video id from url
    fun getYoutubeVideoId(videoUrl: String?): String? {
        val expression =
            "(?<=watch\\?v=|/videos/|embed\\/|youtu.be\\/|\\/v\\/|\\/e\\/|watch\\?v%3D|watch\\?feature=player_embedded&v=|%2Fvideos%2F|embed%\u200C\u200B2F|youtu.be%2F|%2Fv%2F)[^#\\&\\?\\n]*"
        if (videoUrl == null || videoUrl.trim { it <= ' ' }.length <= 0) {
            return null
        }
        val pattern: Pattern = Pattern.compile(expression)
        val matcher: Matcher = pattern.matcher(videoUrl)
        try {
            if (matcher.find()) return matcher.group()
        } catch (ex: ArrayIndexOutOfBoundsException) {
            ex.printStackTrace()
        }
        return null
    }

    // For Base64 Conversion from bitmap
    fun encodeImage(bm: Bitmap): String {
        var imageEncoded: String = ""
        var input: String = ""
        var imageUrlBase64: String = ""
        val baos = ByteArrayOutputStream()
        bm.compress(Bitmap.CompressFormat.JPEG, 70, baos)
        val b: ByteArray = baos.toByteArray()
        imageEncoded = Base64.encodeToString(b, Base64.DEFAULT)
        input = imageEncoded
        input = input.replace("\n", "")
        input = input.trim()
        input = "data:image/png;base64,$input"


        //loadPhotos(uri.toString());
        imageUrlBase64 = input
        Log.d("imageuri", "ImageURI:\t$imageUrlBase64")

        return imageUrlBase64
    }

    @SuppressLint("SimpleDateFormat")
    fun getCurrentMonth(): String {
        val dateFormat: DateFormat = SimpleDateFormat("MMMM")
        val date = Date()
//        Log.d("Month", dateFormat.format(date))

        return dateFormat.format(date)
    }

    @SuppressLint("SimpleDateFormat")
    fun getCurrentYear(): String {

        val dateFormat: DateFormat = SimpleDateFormat("yyyy")
        val date = Date()

        return dateFormat.format(date)
//        return Calendar.getInstance().get(Calendar.YEAR);
    }


    fun changeStatusBarColor(statusBarColor: Int, myActivityReference: Activity) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            val window = myActivityReference.window
            window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS)
            window.statusBarColor = statusBarColor
        }
    }

    fun getLocationFromAddress(strAddress: String): Address? {
        val coder = Geocoder(context)
        val address = coder.getFromLocationName(strAddress, 5)
        if (!address.isEmpty()) {
            return address[0]
        }
        return null
    }


    fun getAddressfromLocation(latLng: LatLng): Address? {
        val coder = Geocoder(context)
        val address = coder.getFromLocation(latLng.latitude, latLng.longitude, 1)
        if (!address.isEmpty()) {
            return address[0]
        }
        return null
    }

    //open location on map
    fun openLocationOnMap(latitude: Double, longitude: Double, title: String, context: Context) {
        val geoUri =
            "http://maps.google.com/maps?q=loc:" + latitude + "," + longitude + " (" + title + ")"
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(geoUri))
        context.startActivity(intent)
    }

    @SuppressLint("SimpleDateFormat")
    fun changeDateFormat(date: String?): String? {
//        String date="Mar 10, 2016 6:30:00 PM";
        var date = date
        @SuppressLint("SimpleDateFormat") var spf = SimpleDateFormat(DATE_FORMAT)
        val newDate: Date?
        return try {
            newDate = spf.parse(date)
            spf = SimpleDateFormat("dd MMM")
            if (DEBUG && newDate == null) {
                error("Assertion failed")
            }
            date = spf.format(newDate)
            date
        } catch (e: ParseException) {
            e.printStackTrace()
            ""
        }
    }

    //Input  : 2022-07-04 21:00:00
    //Output : Aug 8,2022
    @SuppressLint("SimpleDateFormat")
    fun newDateFormat(date: String?): String? {
        var date = date
        @SuppressLint("SimpleDateFormat") var spf = SimpleDateFormat(DATE_FORMAT)
        val newDate: Date?
        return try {
            newDate = spf.parse(date)
            spf = SimpleDateFormat("MMM dd, yyyy")
            if (DEBUG && newDate == null) {
                error("Assertion failed")
            }
            date = spf.format(newDate)
            date
        } catch (e: ParseException) {
            e.printStackTrace()
            ""
        }
    }


    //Input  : 2022-07-04 21:00:00
    //Output : 9:59 AM
    @SuppressLint("SimpleDateFormat")
    fun changeDateFormatToTime(date: String?): String? {
        var date = date
        @SuppressLint("SimpleDateFormat") var spf =
            SimpleDateFormat("yyyy-MM-dd hh:mm:ss", Locale("en_US"))
        val newDate: Date?
        return try {
            newDate = spf.parse(date)
            spf = SimpleDateFormat("hh:mm a")

            date = spf.format(newDate)
            date
        } catch (e: ParseException) {
            e.printStackTrace()
            ""
        }
    }

    fun sharePost(ct: Context?, postLink: String) {
        try {
            val shareIntent = Intent(Intent.ACTION_SEND)
            shareIntent.type = "text/plain"
            shareIntent.putExtra(Intent.EXTRA_SUBJECT, ct!!.resources.getString(R.string.app_name))
            var shareMessage = "\nCheck out this interesting post\n\n"
            shareMessage =
                """${shareMessage}$postLink
                
                Trumpetmedia.org
                 """.trimIndent()
            shareIntent.putExtra(Intent.EXTRA_TEXT, shareMessage)
            ct.startActivity(Intent.createChooser(shareIntent, "Share via"))
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun goToNextScreenWithFinish(cls: Class<*>?, ct: Context) {
        val intent = Intent(ct, cls)
        ct.startActivity(intent)
        (ct as Activity).finish()
    }


    fun goToNextScreenWithoutFinish(cls: Class<*>?, ct: Context) {
        val intent = Intent(ct, cls)
        ct.startActivity(intent)
    }

    //    const val DATE_FORMAT = "E MMM d, yyyy"
//    2022-07-28 18:30:00
    const val DATE_FORMAT = "yyyy-MM-dd HH:mm:ss"

    @SuppressLint("SimpleDateFormat")
    var dateFormat = SimpleDateFormat("E MMM d, yyyy")

    @RequiresApi(Build.VERSION_CODES.KITKAT)
    fun getJsonFromAssets(context: Context, fileName: String?): String? {
        return try {
            val `is` = context.assets.open(fileName!!)
            val size = `is`.available()
            val buffer = ByteArray(size)
            `is`.read(buffer)
            `is`.close()
            String(buffer, StandardCharsets.UTF_8)
        } catch (e: IOException) {
            e.printStackTrace()
            return null
        }
    }

    fun formatTimeStamp(time: Long): String? {
        var time = time
        val SECOND_MILLIS = 1000
        val MINUTE_MILLIS = 60 * SECOND_MILLIS
        val HOUR_MILLIS = 60 * MINUTE_MILLIS
        val DAY_MILLIS = 24 * HOUR_MILLIS
        if (time < 1000000000000L) {
            time *= 1000
        }
        val now = System.currentTimeMillis()
        if (time > now || time <= 0) {
            return null
        }
        val diff = now - time
        return when {
            diff < MINUTE_MILLIS -> {
                "Just now"
            }
            diff < 2 * MINUTE_MILLIS -> {
                "A minute ago"
            }
            diff < 50 * MINUTE_MILLIS -> {
                (diff / MINUTE_MILLIS).toString() + " minutes ago"
            }
            diff < 90 * MINUTE_MILLIS -> {
                "An hour ago"
            }
            diff < 24 * HOUR_MILLIS -> {
                (diff / HOUR_MILLIS).toString() + " hours ago"
            }
            diff < 48 * HOUR_MILLIS -> {
                "Yesterday"
            }
            else -> {
                (diff / DAY_MILLIS).toString() + "  days ago"
            }
        }
    }

    fun getBitmapFromAsset(strName: String?): Bitmap {
        val assetManager = context.assets
        var istr: InputStream? = null
        try {
            istr = assetManager.open(strName!!)
        } catch (e: IOException) {
            e.printStackTrace()
        }
        return BitmapFactory.decodeStream(istr)
    }

    fun makeACall(ct: Context, phoneNumber: String) {
        val intent = Intent(Intent.ACTION_DIAL)
        intent.data = Uri.parse("tel:$phoneNumber")
        ct.startActivity(intent)
    }

    fun sendMessage(ct: Context, phoneNumber: String) {
        val intent = Intent(Intent.ACTION_VIEW, Uri.fromParts("sms", phoneNumber, null))
        ct.startActivity(intent)
    }

    fun sendEmail(ct: Context, mail: String) {
        val intent = Intent(
            Intent.ACTION_SENDTO,
            Uri.parse("mailto:$mail")
        )
        ct.startActivity(Intent.createChooser(intent, "Email"))
    }


    fun navigateToDirection(ct: Context, currentLatLng: LatLng, destinationLatLng: LatLng) {
        val intent = Intent(
            Intent.ACTION_VIEW,
            Uri.parse("http://maps.google.com/maps?saddr=" + currentLatLng.latitude + "," + currentLatLng.longitude + "&daddr=" + destinationLatLng.latitude + "," + destinationLatLng.longitude)
        )
        ct.startActivity(intent)
    }

    //Formatting TimeStamp to 'EEE MMM dd yyyy (HH:mm:ss)'
    //Input  : 2018-05-23 9:59:01
    //Output : Wed May 23 2018 (9:59:01)
    fun formatDate(dateStr: String?): String {
        try {
//            SimpleDateFormat fmt = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//            Mon Dec 21, 2020
            @SuppressLint("SimpleDateFormat")
//            val fmt = SimpleDateFormat("EEE MMM dd, yyyy")
//            val fmt = SimpleDateFormat("EEE MMM dd, yyyy")
            val fmt = SimpleDateFormat("yyyy-MM-dd")
            val date = fmt.parse(dateStr)

            @SuppressLint("SimpleDateFormat")
            val fmtOut = SimpleDateFormat("MMM dd yyyy")
            return fmtOut.format(date)
        } catch (e: ParseException) {
        }
        return ""
    }

    fun getMonth(dateStr: String): String {
        try {
            @SuppressLint("SimpleDateFormat")
            val fmt = SimpleDateFormat("MMM yyyy")
            val date = fmt.parse(dateStr)

            @SuppressLint("SimpleDateFormat")
            val fmtOut = SimpleDateFormat("MM")
            return fmtOut.format(date)
        } catch (e: ParseException) {
        }
        return ""
    }

    fun getYear(dateStr: String): String {
        try {
            @SuppressLint("SimpleDateFormat")
            val fmt = SimpleDateFormat("MMM yyyy")
            val date = fmt.parse(dateStr)

            @SuppressLint("SimpleDateFormat")
            val fmtOut = SimpleDateFormat("yyyy")
            return fmtOut.format(date)
        } catch (e: ParseException) {
        }
        return ""
    }

    fun reverseDateFormat(dateStr: String?): String {
        try {
//            SimpleDateFormat fmt = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//            Mon Dec 21, 2020
            @SuppressLint("SimpleDateFormat") val fmt = SimpleDateFormat("yyyy-MM-dd")
            val date = fmt.parse(dateStr)
            @SuppressLint("SimpleDateFormat") val fmtOut = SimpleDateFormat("EEE MMM dd, yyyy")
            return fmtOut.format(date)
        } catch (e: ParseException) {
        }
        return ""
    }

    fun roundDecimal(d: Float, decimalPlace: Int): BigDecimal {
        var bd = BigDecimal(d.toString())
        bd = bd.setScale(decimalPlace, BigDecimal.ROUND_HALF_UP)
        return bd
    }


    val currentDate: String
        @SuppressLint("SimpleDateFormat")
        get() = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val current = LocalDateTime.now()
            val formatter = DateTimeFormatter.ofPattern(DATE_FORMAT)
            current.format(formatter)
        } else {
            val date = Date()
            val formatter = SimpleDateFormat(DATE_FORMAT)
            formatter.format(date)
        }

    //2020-05-09
    fun selectDate(ct: Context?, etDate: MaterialButton) {
        val myCalendar = Calendar.getInstance()
        val date =
            OnDateSetListener { view: DatePicker?, year: Int, monthOfYear: Int, dayOfMonth: Int ->
                // TODO Auto-generated method stub
                myCalendar[Calendar.YEAR] = year
                myCalendar[Calendar.MONTH] = monthOfYear
                myCalendar[Calendar.DAY_OF_MONTH] = dayOfMonth
                updateLabel(etDate, myCalendar)
            }
        android.app.DatePickerDialog(
            ct!!, date, myCalendar[Calendar.YEAR], myCalendar[Calendar.MONTH],
            myCalendar[Calendar.DAY_OF_MONTH]
        ).show()
    }

    //2020-05-09 slecet date on click editetxt
    fun selectDateEt(ct: Context?, etDate: EditText) {
        val myCalendar = Calendar.getInstance()
        val date =
            OnDateSetListener { view: DatePicker?, year: Int, monthOfYear: Int, dayOfMonth: Int ->
                // TODO Auto-generated method stub
                myCalendar[Calendar.YEAR] = year
                myCalendar[Calendar.MONTH] = monthOfYear
                myCalendar[Calendar.DAY_OF_MONTH] = dayOfMonth
                updateLabel(etDate, myCalendar)
            }
        android.app.DatePickerDialog(
            ct!!, date, myCalendar[Calendar.YEAR], myCalendar[Calendar.MONTH],
            myCalendar[Calendar.DAY_OF_MONTH]
        ).show()
    }

    fun selectDate(ct: Context?, etDate: EditText) {
        val myCalendar = Calendar.getInstance()
        val date =
            OnDateSetListener { view: DatePicker?, year: Int, monthOfYear: Int, dayOfMonth: Int ->
                // TODO Auto-generated method stub
                myCalendar[Calendar.YEAR] = year
                myCalendar[Calendar.MONTH] = monthOfYear
                myCalendar[Calendar.DAY_OF_MONTH] = dayOfMonth
                updateLabel(etDate, myCalendar)
            }
        android.app.DatePickerDialog(
            ct!!, date, myCalendar[Calendar.YEAR], myCalendar[Calendar.MONTH],
            myCalendar[Calendar.DAY_OF_MONTH]
        ).show()
    }

    fun selectDate(ct: Context?, tvDate: TextView) {
        val myCalendar = Calendar.getInstance()
        val date =
            OnDateSetListener { view: DatePicker?, year: Int, monthOfYear: Int, dayOfMonth: Int ->
                // TODO Auto-generated method stub
                myCalendar[Calendar.YEAR] = year
                myCalendar[Calendar.MONTH] = monthOfYear
                myCalendar[Calendar.DAY_OF_MONTH] = dayOfMonth
                updateLabel(tvDate, myCalendar)
            }
        android.app.DatePickerDialog(
            ct!!, date, myCalendar[Calendar.YEAR], myCalendar[Calendar.MONTH],
            myCalendar[Calendar.DAY_OF_MONTH]
        ).show()
    }

    fun selectTime(ct: Context?, tvTime: TextView) {
        val mcurrentTime = Calendar.getInstance()
        val hour = mcurrentTime[Calendar.HOUR_OF_DAY]
        val minute = mcurrentTime[Calendar.MINUTE]
        val mTimePicker: TimePickerDialog = TimePickerDialog(
            ct,
            { _, selectedHour, selectedMinute -> tvTime.text = "$selectedHour:$selectedMinute" },
            hour,
            minute,
            true
        ) //Yes 24 hour time

        mTimePicker.show()
    }


    fun isInternetAvailable(): Boolean {
        var result = false
        val connectivityManager =
            context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            val networkCapabilities = connectivityManager.activeNetwork ?: return false
            val actNw =
                connectivityManager.getNetworkCapabilities(networkCapabilities) ?: return false
            result = when {
                actNw.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) -> true
                actNw.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR) -> true
                actNw.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET) -> true
                else -> false
            }
        } else {
            connectivityManager.run {
                connectivityManager.activeNetworkInfo?.run {
                    result = when (type) {
                        ConnectivityManager.TYPE_WIFI -> true
                        ConnectivityManager.TYPE_MOBILE -> true
                        ConnectivityManager.TYPE_ETHERNET -> true
                        else -> false
                    }

                }
            }
        }

        return result
    }

    fun isLocationEnabled(): Boolean {
        val lm = context.getSystemService(Context.LOCATION_SERVICE) as LocationManager
        var gps_enabled = false
        var network_enabled = false

        try {
            gps_enabled = lm.isProviderEnabled(LocationManager.GPS_PROVIDER)
        } catch (ex: java.lang.Exception) {
        }

        try {
            network_enabled = lm.isProviderEnabled(LocationManager.NETWORK_PROVIDER)
        } catch (ex: java.lang.Exception) {
        }
        if (gps_enabled && network_enabled) {
            return true
        }
        return false
    }

    fun notInternetDialog(c: Context?): AlertDialog.Builder {
        val builder: AlertDialog.Builder = AlertDialog.Builder(c!!)
        builder.setTitle("No Internet Connection")
        builder.setMessage("You need to have Mobile Data or wifi to access this. Press ok to Exit")
        builder.setPositiveButton(
            "Ok"
        ) { dialog, _ -> dialog.cancel() }
        return builder
    }


    fun updateLabel(et: MaterialButton, myCalendar: Calendar) {
        val sdf = SimpleDateFormat(DATE_FORMAT, Locale.US)
        et.text = sdf.format(myCalendar.time)
    }

    fun updateLabel(tv: TextView, myCalendar: Calendar) {
        val sdf = SimpleDateFormat(DATE_FORMAT, Locale.US)
        tv.text = sdf.format(myCalendar.time)
    }


    fun navigateAndClearBackStack(cls: Class<*>?, ct: Context) {
        val intent = Intent(ct, cls)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK)
        ct.startActivity(intent)
        (ct as Activity).finish()
    }

    fun splitString(
        string: String,
        delimiter: String,
        ignoreCase: Boolean,
        limit: Int
    ): List<String> {
        val split = string.split(delimiter, ignoreCase = ignoreCase, limit = limit)
        return split
    }

    fun showSnackBar(view: View, msg: String?) {
        //findViewById(android.R.id.content)
        Snackbar.make(view, msg!!, Snackbar.LENGTH_SHORT)
            .show()
    }


    fun setVisibility(visible: View, gone: View) {
        visible.visibility = View.VISIBLE
        gone.visibility = View.GONE
    }

    fun showToast(msg: String?) {
        Toast.makeText(context, msg, Toast.LENGTH_LONG).show()
    }

    fun shareApp(ct: Context?) {
        try {
            val shareIntent = Intent(Intent.ACTION_SEND)
            shareIntent.type = "text/plain"
            shareIntent.putExtra(
                Intent.EXTRA_SUBJECT,
                ct!!.resources.getString(R.string.app_name)
            )
            var shareMessage = "\nLet me recommend you this application\n\n"
            shareMessage =
                """
                  ${shareMessage}https://play.google.com/store/apps/details?id=${context.packageName}
                  
                  """.trimIndent()
            shareIntent.putExtra(Intent.EXTRA_TEXT, shareMessage)
            ct.startActivity(Intent.createChooser(shareIntent, "Choose one"))
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    @Suppress("DEPRECATION")
    fun getSpannedText(text: String): Spanned? {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            Html.fromHtml(text, Html.FROM_HTML_MODE_COMPACT);
        } else {
            Html.fromHtml(text);
        }
    }

    fun showMaterialDialog(context: Context, title: String?, message: String?) {
        MaterialAlertDialogBuilder(context)
            .setTitle(title)
            .setMessage(message)
            .setPositiveButton(context.resources.getString(R.string.ok)) { dialog, which ->
                // Respond to positive button press
                dialog.dismiss()
            }
            .show()
    }


    fun showShortToast(msg: String?) {
        Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
    }


//    fun setImageWithCoil(
//        imgUrl: String?,
//        ivImage: ShapeableImageView?,
//    ) {
//        ivImage!!.load(imgUrl) {
//            target(
//                onStart = { placeholder ->
//                    // Handle the placeholder drawable.
//                },
//                onSuccess = { result ->
//                    ivImage.load(result)
//                    // Handle the successful result.
//                },
//                onError = { error ->
//                    ivImage.load(R.drawable.ic_launcher_background)
//
//                    // Handle the error drawable.
//                }
//            )
//
//        }
//    }
//    fun setRoundImageWithCoil(
//    imgUrl: String?,
//    ivImage: RoundedImageView?,
//    ) {
//        ivImage!!.load(imgUrl) {
//            target(
//                onStart = { placeholder ->
//                    // Handle the placeholder drawable.
//                },
//                onSuccess = { result ->
//                    ivImage.load(result)
//                    // Handle the successful result.
//                },
//                onError = { error ->
//                    ivImage.load(R.drawable.ic_launcher_background)
//
//                    // Handle the error drawable.
//                }
//            )
//
//        }
//    }

//    fun setProfileImageWithCoil(
//        imgUrl: String?,
//        ivImage: CircleImageView?,
//    ) {
//        ivImage!!.load(imgUrl) {
//            target(
//                onStart = { placeholder ->
//                    // Handle the placeholder drawable.
//                },
//                onSuccess = { result ->
//                    ivImage.load(result)
//                    // Handle the successful result.
//                },
//                onError = { error ->
//                    ivImage.load(R.drawable.profilepic)
//
//                    // Handle the error drawable.
//                }
//            )
//
//        }
//    }

    fun setImageViewWithCoil(
        imgUrl: String?,
        ivImage: ImageView?,
    ) {
        ivImage!!.load(imgUrl) {
            target(
                onStart = { placeholder ->
                    // Handle the placeholder drawable.
                },
                onSuccess = { result ->
                    ivImage.load(result)
                    // Handle the successful result.
                },
                onError = { error ->
                    ivImage.load(R.drawable.imagecomingsoon)

                    // Handle the error drawable.
                }
            )

        }
    }

    fun youtubeLinkFromString(text: String): String {
        val regex =
            "http(?:s?):\\/\\/(?:www\\.)?youtu(?:be\\.com\\/watch\\?v=|\\.be\\/)([\\w\\-\\_]*)(&(amp;)?\u200C\u200B[\\w\\?\u200C\u200B=]*)?".toRegex()
        val a: Sequence<MatchResult> = regex.findAll(text, 0)
        val url = a.map { it.groupValues[0] }.joinToString()
        return url
    }

    private var httpClient: OkHttpClient? = null

    fun setSvgImageViewWithCoil(url: String, ivImage: ImageView) {
        // on below line we are checking
        // if http client is null
        if (httpClient == null) {
            // if it is null on below line
            // we are initializing our http client.
            httpClient =
                OkHttpClient.Builder().cache(Cache(context.cacheDir, 5 * 1024 * 1014) as Cache)
                    .build() as OkHttpClient
        }
        // on below line we are creating a variable for our request and initialing it.
        var request: Request = Request.Builder().url(url).build()

        // on below line we are making a call to the http request on below lnie.
        httpClient!!.newCall(request).enqueue(object : Callback {
            override fun onFailure(call: Call?, e: IOException?) {
                // we are adding a default image if we gets any
                // error while loading image from url.
                ivImage.setImageResource(R.drawable.ae)
            }

            @Throws(IOException::class)
            override fun onResponse(call: Call?, response: Response) {
                // sharp is a library which will load stream which we generated
                // from url in our target image view.
                val stream: InputStream = response.body()!!.byteStream()
                Sharp.loadInputStream(stream).into(ivImage)
                stream.close()
            }
        })
    }


}