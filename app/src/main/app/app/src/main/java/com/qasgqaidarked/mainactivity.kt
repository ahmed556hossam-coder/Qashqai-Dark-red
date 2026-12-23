package com.qashqaidarkred 

 import android.app.Activity 
 import android.app.AlertDialog 
 import android.content.Intent 
 import android.graphics.Color 
 import android.graphics.Typeface 
 import android.os.Bundle 
 import android.view.Gravity 
 import android.view.View 
 import android.widget.GridLayout 
 import android.widget.LinearLayout 
 import android.widget.TextView 
 import java.text.SimpleDateFormat 
 import java.util.Date 
 import java.util.Locale 

 class MainActivity : Activity() { 

 private val bg = Color.rgb(8, 9, 11) 
 private val panel = Color.rgb(24, 24, 29) 
 private val red = Color.rgb(145, 22, 43) 
 private val white = Color.WHITE 

 override fun onCreate(savedInstanceState: Bundle?) { 
 super.onCreate(savedInstanceState) 

 window.decorView.systemUiVisibility = 
 View.SYSTEM_UI_FLAG_FULLSCREEN or 
 View.SYSTEM_UI_FLAG_HIDE_NAVIGATION or 
 View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY 

 val root = LinearLayout(this).apply { 
 orientation = LinearLayout.VERTICAL 
 setPadding(28, 20, 28, 16) 
 setBackgroundColor(bg) 
 } 

 val header = TextView(this).apply { 
 text = "QASHQAI DARK RED" 
 textSize = 26f 
 setTextColor(white) 
 typeface = Typeface.DEFAULT_BOLD 
 gravity = Gravity.CENTER 
 } 
 root.addView(header) 

 val date = TextView(this).apply { 
 text = SimpleDateFormat( 
 "EEEE • dd MMMM yyyy", 
 Locale.getDefault() 
 ).format(Date()) 
 textSize = 12f 
 setTextColor(Color.LTGRAY) 
 gravity = Gravity.CENTER 
 setPadding(0, 8, 0, 20) 
 } 
 root.addView(date) 

 val grid = GridLayout(this).apply { 
 columnCount = 3 
 rowCount = 2 
 } 

 val apps = listOf( 
 "RADIO" to "radio", 
 "BLUETOOTH" to "bluetooth", 
 "MUSIC" to "music", 
 "NAVI" to "navi", 
 "ZLINK / CARPLAY" to "zlink", 
 "SETTINGS" to "settings" 
 ) 

 apps.forEach { (title, keyword) -> 

 val tile = TextView(this).apply { 
 text = "◆\n$title" 
 textSize = 17f 
 gravity = Gravity.CENTER 
 setTextColor(white) 
 typeface = Typeface.DEFAULT_BOLD 
 setBackgroundColor(panel) 
 setPadding(12, 22, 12, 22) 

 setOnClickListener { 
 openApp(keyword) 
 } 
 } 

 val params = GridLayout.LayoutParams().apply { 
 width = 0 
 height = 0 
 columnSpec = GridLayout.spec( 
 GridLayout.UNDEFINED, 1f 
 ) 
 rowSpec = GridLayout.spec( 
 GridLayout.UNDEFINED, 1f 
 ) 
 setMargins(8, 8, 8, 8) 
 } 

 grid.addView(tile, params) 
 } 

 root.addView( 
 grid, 
 LinearLayout.LayoutParams( 
 LinearLayout.LayoutParams.MATCH_PARENT, 
 0, 
 1f 
 ) 
 ) 

 setContentView(root) 
 } 

 private fun openApp(keyword: String) { 

 if (keyword == "settings") { 
 startActivity( 
 Intent(android.provider.Settings.ACTION_SETTINGS) 
 ) 
 return 
 } 

 val pm = packageManager 
 val intent = Intent(Intent.ACTION_MAIN) 
 intent.addCategory(Intent.CATEGORY_LAUNCHER) 

 val apps = pm.queryIntentActivities(intent, 0) 

 val found = apps.firstOrNull { 
 val name = it.loadLabel(pm) 
 .toString() 
 .lowercase(Locale.ROOT) 

 name.contains(keyword) 
 } 

 if (found != null) { 
 pm.getLaunchIntentForPackage( 
 found.activityInfo.packageName 
 )?.let { 
 startActivity(it) 
 } 
 } else { 
 AlertDialog.Builder(this) 
 .setMessage("App not found: $keyword") 
 .setPositiveButton("OK", null) 
 .show() 
 } 
 } 
 } 
