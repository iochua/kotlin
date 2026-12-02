package com.example.practica7

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.practica7.models.User
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.postgrest.postgrest
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class activitySupabase : AppCompatActivity() {
    private lateinit var txtResultado: TextView
    private lateinit var btnCargarUsuarios: Button
    private lateinit var progressBar: ProgressBar
    private lateinit var btnAgregar: Button
    private lateinit var btnActualizar: Button
    private lateinit var btnElimminar: Button

    private val supabaseClient: SupabaseClient by lazy {
        createSupabaseClient(
            supabaseUrl = "https://exeerlxsgreiigbojnml.supabase.co",
            supabaseKey = "sb_publishable_sOl1dFlPsj0JlcUknyuf4Q_qekmIQ1B"
        ) {
            install(Postgrest)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_supabase)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        txtResultado = findViewById(R.id.txtResultado)
        btnCargarUsuarios = findViewById(R.id.btnCargarUsuarios)
        progressBar = findViewById(R.id.progressBar)
        btnAgregar = findViewById(R.id.btnAgregar)
        btnActualizar = findViewById(R.id.btnActualizar)
        btnElimminar = findViewById(R.id.btnEliminar)

        btnCargarUsuarios.setOnClickListener {
            loadUsers()
        }

        btnAgregar.setOnClickListener {
            val newUser = User(
                user = "upsin",
                email = "upsin@upsin.com",
                password = "upsin"
            )
            addUser(newUser)
        }

        btnActualizar.setOnClickListener {
            val usuario = User(
                id = 6,
                user = "upsin2",
                email = "upsin2@upsin.com",
                password = "123456"
            )
            updateUser(usuario)
        }

        btnElimminar.setOnClickListener {
            deleteUser(2)
        }
    }

    private fun loadUsers() {
        progressBar.visibility = View.VISIBLE
        btnCargarUsuarios.isActivated = false
        txtResultado.text= ""

        CoroutineScope(Dispatchers.IO).launch {
            try {
                val users = supabaseClient.postgrest["users"]
                    .select()
                    .decodeList<User>()

                val resultText = if (users.isEmpty()) {
                    "No hay usuarios"
                } else {
                    users.joinToString("\n") { "${it.user} (Email: ${it.email})" }
                }

                runOnUiThread {
                    progressBar.visibility = View.GONE
                    btnCargarUsuarios.isEnabled = true
                    txtResultado.text = resultText
                }
            } catch (e: Exception) {
                e.printStackTrace()
                runOnUiThread {
                    txtResultado.text = "Error: ${e.localizedMessage}"
                }
            }
        }
    }
    private fun addUser(newUser: User) {
        progressBar.visibility = View.VISIBLE
        btnAgregar.isEnabled = false
        txtResultado.text = "Agregado usuario..."

        CoroutineScope(Dispatchers.IO).launch {
            try {
                val result = supabaseClient.postgrest["users"]
                    .insert(newUser)

                runOnUiThread {
                    txtResultado.text = "Usuario agregado con exito"
                }
            } catch (e: Exception) {
                runOnUiThread {
                    txtResultado.text = "Error: ${e.localizedMessage}"
                }
            } finally {
                runOnUiThread {
                    progressBar.visibility = View.GONE
                    btnAgregar.isEnabled = true
                }
            }
        }
    }

    private fun updateUser(user: User){
        progressBar.visibility = View.VISIBLE
        btnActualizar.isEnabled = false
        txtResultado.text = "Actualizando usuario..."

        CoroutineScope(Dispatchers.IO).launch {
            try {
                supabaseClient.postgrest["users"]
                    .update(user){
                        filter {
                            eq("id", user.id!!)
                        }
                    }
                runOnUiThread {
                    txtResultado.text = "Usuario actualizado con exito"
                }
            } catch (e: Exception) {
                runOnUiThread {
                    txtResultado.text = "Error: ${e.localizedMessage}"
                }
            } finally {
                progressBar.visibility = View.GONE
                btnActualizar.isEnabled = true
            }
        }
    }

    private fun deleteUser(userId: Long) {
        progressBar.visibility = View.VISIBLE
        btnElimminar.isEnabled = false
        txtResultado.text = "Eliminando usario..."

        CoroutineScope(Dispatchers.IO).launch {
            try {
                val result = supabaseClient.postgrest["users"]
                    .delete {
                        filter {
                            eq("id", userId)
                        }
                    }
                runOnUiThread {
                    txtResultado.text = "Usuario eliminado con exito"
                }
            } catch (e: Exception) {
                runOnUiThread {
                    txtResultado.text = "Error: ${e.localizedMessage}"
                }
            }finally {
                runOnUiThread {
                    progressBar.visibility = View.GONE
                    btnElimminar.isEnabled = true
                }
            }
        }
    }
}