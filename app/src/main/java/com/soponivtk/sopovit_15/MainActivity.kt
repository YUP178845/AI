package com.soponivtk.sopovit_15

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // --- ส่วนที่ปรับปรุงใหม่ ---

        // 1. เชื่อมตัวแปรกับ ID จาก XML (ต้องชื่อตรงกับใน XML นะครับ)
        val myButton: Button = findViewById(R.id.myButton)
        val btnBack: Button = findViewById(R.id.btnBack) // เพิ่มตัวแปรสำหรับปุ่มย้อนกลับ
        val myTextView: TextView = findViewById(R.id.myTextView)

        // 2. สั่งงานปุ่ม "คลิกตรงนี้"
        myButton.setOnClickListener {
            myTextView.text = "นายโสภณวิชญ์ แก้วคง ปวช2/4 เลขที่15"
        }

        // 3. สั่งงานปุ่ม "ย้อนกลับ"
        btnBack.setOnClickListener {
            myTextView.text = "รอการกดปุ่ม..." // เปลี่ยนข้อความกลับเป็นค่าเริ่มต้น
        }

        // -----------------------
    }
}