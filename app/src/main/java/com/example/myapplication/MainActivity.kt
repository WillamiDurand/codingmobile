package com.example.myapplication



import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.Toast

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val botao = findViewById<Button>(R.id.btnMensagem)

        botao.setOnClickListener {
            Toast.makeText(this, "Olá, você clicou no botão!", Toast.LENGTH_SHORT).show()
        }
    }
}
