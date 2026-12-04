package com.example.examen_corte2

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.examen_corte2.models.Encuesta
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.postgrest.postgrest
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class estadisticasActivity : AppCompatActivity() {

    private lateinit var txtP1R1: TextView
    private lateinit var txtP1R2: TextView
    private lateinit var txtP1R3: TextView
    private lateinit var txtP1R4: TextView

    private lateinit var txtP2R1: TextView
    private lateinit var txtP2R2: TextView
    private lateinit var txtP2R3: TextView
    private lateinit var txtP2R4: TextView

    private lateinit var txtP3R1: TextView
    private lateinit var txtP3R2: TextView
    private lateinit var txtP3R3: TextView
    private lateinit var txtP3R4: TextView

    private lateinit var txtP4R1: TextView
    private lateinit var txtP4R2: TextView
    private lateinit var txtP4R3: TextView
    private lateinit var txtP4R4: TextView

    private lateinit var txtP5R1: TextView
    private lateinit var txtP5R2: TextView
    private lateinit var txtP5R3: TextView

    private lateinit var txtTotal: TextView

    private val supabaseClient: SupabaseClient by lazy {
        createSupabaseClient(
            supabaseUrl = "https://rwoxndihpjemerihgyfr.supabase.co",
            supabaseKey = "sb_publishable_8UjV_pdGwWiF-FR2dJUY9g_uuHEGuI_"
        ) {
            install(Postgrest)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_estadisticas)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        txtP1R1 = findViewById(R.id.txtP1R1)
        txtP1R2 = findViewById(R.id.txtP1R2)
        txtP1R3 = findViewById(R.id.txtP1R3)
        txtP1R4 = findViewById(R.id.txtP1R4)

        txtP2R1 = findViewById(R.id.txtP2R1)
        txtP2R2 = findViewById(R.id.txtP2R2)
        txtP2R3 = findViewById(R.id.txtP2R3)
        txtP2R4 = findViewById(R.id.txtP2R4)

        txtP3R1 = findViewById(R.id.txtP3R1)
        txtP3R2 = findViewById(R.id.txtP3R2)
        txtP3R3 = findViewById(R.id.txtP3R3)
        txtP3R4 = findViewById(R.id.txtP3R4)

        txtP4R1 = findViewById(R.id.txtP4R1)
        txtP4R2 = findViewById(R.id.txtP4R2)
        txtP4R3 = findViewById(R.id.txtP4R3)
        txtP4R4 = findViewById(R.id.txtP4R4)

        txtP5R1 = findViewById(R.id.txtP5R1)
        txtP5R2 = findViewById(R.id.txtP5R2)
        txtP5R3 = findViewById(R.id.txtP5R3)

        txtTotal = findViewById(R.id.txtTotal)
        val btnSalir = findViewById<Button>(R.id.btnSalir)

        loadEstadisticas()

        btnSalir.setOnClickListener {
            finish()
        }
    }

    private fun loadEstadisticas() {
        txtTotal.text = "Cargando estadísticas..."

        CoroutineScope(Dispatchers.IO).launch {
            try {
                val encuestas = supabaseClient.postgrest["encuesta"]
                    .select()
                    .decodeList<Encuesta>()

                val totalEncuestas = encuestas.size

                var p1r1 = 0; var p1r2 = 0; var p1r3 = 0; var p1r4 = 0
                var p2r1 = 0; var p2r2 = 0; var p2r3 = 0; var p2r4 = 0
                var p3r1 = 0; var p3r2 = 0; var p3r3 = 0; var p3r4 = 0
                var p4r1 = 0; var p4r2 = 0; var p4r3 = 0; var p4r4 = 0
                var p5r1 = 0; var p5r2 = 0; var p5r3 = 0

                for (encuesta in encuestas) {
                    when (encuesta.frecuencia) {
                        1 -> p1r1++
                        2 -> p1r2++
                        3 -> p1r3++
                        4 -> p1r4++
                    }

                    when (encuesta.calidad_audio) {
                        1 -> p2r1++
                        2 -> p2r2++
                        3 -> p2r3++
                        4 -> p2r4++
                    }

                    when (encuesta.atencion) {
                        1 -> p3r1++
                        2 -> p3r2++
                        3 -> p3r3++
                        4 -> p3r4++
                    }

                    when (encuesta.higiene) {
                        1 -> p4r1++
                        2 -> p4r2++
                        3 -> p4r3++
                        4 -> p4r4++
                    }

                    when (encuesta.sala) {
                        1 -> p5r1++
                        2 -> p5r2++
                        3 -> p5r3++
                    }
                }

                runOnUiThread {
                    txtTotal.text = "Total de encuestas: $totalEncuestas"

                    txtP1R1.text = "1 vez al mes: $p1r1"
                    txtP1R2.text = "1 vez cada semana: $p1r2"
                    txtP1R3.text = "Más de una vez a la semana: $p1r3"
                    txtP1R4.text = "Casi nunca: $p1r4"

                    txtP2R1.text = "Malo: $p2r1"
                    txtP2R2.text = "Regular: $p2r2"
                    txtP2R3.text = "Bueno: $p2r3"
                    txtP2R4.text = "Excelente: $p2r4"

                    txtP3R1.text = "Malo: $p3r1"
                    txtP3R2.text = "Regular: $p3r2"
                    txtP3R3.text = "Bueno: $p3r3"
                    txtP3R4.text = "Excelente: $p3r4"

                    txtP4R1.text = "Malo: $p4r1"
                    txtP4R2.text = "Regular: $p4r2"
                    txtP4R3.text = "Bueno: $p4r3"
                    txtP4R4.text = "Excelente: $p4r4"

                    txtP5R1.text = "3D: $p5r1"
                    txtP5R2.text = "Sala normal: $p5r2"
                    txtP5R3.text = "Macro XE: $p5r3"
                }
            } catch (e: Exception) {
                e.printStackTrace()
                runOnUiThread {
                    txtTotal.text = "Error al cargar estadísticas"
                    Toast.makeText(this@estadisticasActivity, "Error: ${e.localizedMessage}", Toast.LENGTH_LONG).show()
                }
            }
        }
    }
}