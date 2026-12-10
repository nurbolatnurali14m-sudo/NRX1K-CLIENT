package com.nxr1k.client

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.graphics.Color
import android.view.Gravity

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setBackgroundColor(Color.rgb(15, 15, 25))
        layout.setPadding(30, 30, 30, 30)

        val title = TextView(this)
        title.text = "NXR1K CLIENT"
        title.textSize = 28f
        title.setTextColor(Color.WHITE)
        title.gravity = Gravity.CENTER

        layout.addView(title)

        val button = Button(this)
        button.text = "ЗАПУСТИТЬ MINECRAFT"

        button.setOnClickListener {
            val intent = packageManager
                .getLaunchIntentForPackage("com.mojang.minecraftpe")

            if (intent != null) {
                startActivity(intent)
            }
        }

        layout.addView(button)

        setContentView(layout)
    }
}
