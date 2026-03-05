
package com.example.walletui

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnTransactions = findViewById<Button>(R.id.btnTransactions)
        val btnSend = findViewById<Button>(R.id.btnSend)

        btnTransactions.setOnClickListener {
            startActivity(Intent(this, TransactionsActivity::class.java))
        }

        btnSend.setOnClickListener {
            startActivity(Intent(this, SendMoneyActivity::class.java))
        }
    }
}
