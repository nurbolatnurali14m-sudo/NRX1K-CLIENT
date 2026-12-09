package com.nxr1k.client
import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Button
import android.widget.Toast
class MainActivity : Activity() {
 override fun onCreate(savedInstanceState: Bundle?) {
  super.onCreate(savedInstanceState)
  val page = LinearLayout(this).apply { orientation=LinearLayout.VERTICAL; gravity=Gravity.CENTER; setPadding(28,32,28,32); setBackgroundColor(Color.rgb(14,12,22)) }
  val title=TextView(this).apply { text="NXR1K CLIENT"; textSize=30f; setTextColor(Color.rgb(153,76,255)); typeface=Typeface.create("sans-serif-black",Typeface.BOLD); gravity=Gravity.CENTER }
  val sub=TextView(this).apply { text="Apollo-inspired launcher\\nMinecraft PE • Android"; textSize=15f; setTextColor(Color.LTGRAY); gravity=Gravity.CENTER; setPadding(0,12,0,32) }
  val launch=Button(this).apply { text="ОТКРЫТЬ MINECRAFT"; setTextColor(Color.WHITE); setBackgroundColor(Color.rgb(153,76,255)); setOnClickListener { val i=packageManager.getLaunchIntentForPackage("com.mojang.minecraftpe"); if(i!=null) startActivity(i) else Toast.makeText(this@MainActivity,"Minecraft PE не найден",Toast.LENGTH_LONG).show() } }
  val note=TextView(this).apply { text="\\nВерсия 1.0\\nЭто стартовое приложение-лаунчер.\\nМеню поверх игры и игровые функции пока не подключены."; textSize=13f; setTextColor(Color.GRAY); gravity=Gravity.CENTER }
  page.addView(title,LinearLayout.LayoutParams(-1,-2)); page.addView(sub,LinearLayout.LayoutParams(-1,-2)); page.addView(launch,LinearLayout.LayoutParams(-1,-2)); page.addView(note,LinearLayout.LayoutParams(-1,-2)); setContentView(page)
 }
}
