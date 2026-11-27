package com.example.preven_app.ui

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.preven_app.adapters.ChatbotAdapter
import com.example.preven_app.adapters.ChatbotMessage
import com.example.preven_app.databinding.ActivityChatbotBinding
import com.example.preven_app.navigation.UiNavigation

class ChatbotActivity : AppCompatActivity() {

    private lateinit var binding: ActivityChatbotBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityChatbotBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Setup Bottom Navigation
        UiNavigation.setupBottomNav(
            this,
            binding.includeBottomNav.root.findViewById(com.example.preven_app.R.id.navInicio),
            binding.includeBottomNav.root.findViewById(com.example.preven_app.R.id.navEmergencia),
            binding.includeBottomNav.root.findViewById(com.example.preven_app.R.id.navChat),
            binding.includeBottomNav.root.findViewById(com.example.preven_app.R.id.navChatbot),
            binding.includeBottomNav.root.findViewById(com.example.preven_app.R.id.navRecursos),
            binding.includeBottomNav.root.findViewById(com.example.preven_app.R.id.navPerfil)
        )

        val defaultMessages = listOf(
            ChatbotMessage("Hola", "¡Hola! Bienvenido a Preven-app. Soy tu asistente médico virtual. ¿En qué puedo orientarte hoy?"),
            ChatbotMessage("¿Cómo prevenir infecciones?", "Para prevenir infecciones en el embarazo, mantén buena higiene personal, consume agua potable y asiste a tus controles prenatales.")
        )

        val adapter = ChatbotAdapter(defaultMessages)
        binding.rvChatbotMensajes.adapter = adapter

        // Predefined question chips click
        binding.chipPredefined1.setOnClickListener {
            val q = binding.chipPredefined1.text.toString()
            adapter.addMessage(ChatbotMessage(q, "Para prevenir infecciones, asegúrate de desinfectar alimentos y lavar tus manos constantemente."))
            binding.rvChatbotMensajes.smoothScrollToPosition(adapter.itemCount - 1)
        }

        binding.chipPredefined2.setOnClickListener {
            val q = binding.chipPredefined2.text.toString()
            adapter.addMessage(ChatbotMessage(q, "Los síntomas de alarma incluyen sangrado, dolor abdominal severo, fiebre alta o ausencia de movimientos fetales. Si presentas alguno, activa el botón de Alerta de Emergencia inmediatamente."))
            binding.rvChatbotMensajes.smoothScrollToPosition(adapter.itemCount - 1)
        }

        binding.chipPredefined3.setOnClickListener {
            val q = binding.chipPredefined3.text.toString()
            adapter.addMessage(ChatbotMessage(q, "Los centros de atención primaria atienden de lunes a viernes de 7:00 am a 5:00 pm. Las emergencias están disponibles 24/7."))
            binding.rvChatbotMensajes.smoothScrollToPosition(adapter.itemCount - 1)
        }

        binding.chipPredefined4.setOnClickListener {
            val q = binding.chipPredefined4.text.toString()
            adapter.addMessage(ChatbotMessage(q, "La salud sexual comprende el bienestar físico, mental y social. Ofrecemos orientación en métodos anticonceptivos y autocuidado."))
            binding.rvChatbotMensajes.smoothScrollToPosition(adapter.itemCount - 1)
        }

        binding.btnEnviarPregunta.setOnClickListener {
            val q = binding.etPreguntaChatbot.text.toString().trim()
            if (q.isEmpty()) {
                Toast.makeText(this, "Escribe una pregunta para el asistente", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            adapter.addMessage(ChatbotMessage(q, "Gracias por tu consulta. He registrado tu pregunta. Recuerda siempre consultar a tu médico tratante ante cualquier duda sintomática."))
            binding.etPreguntaChatbot.setText("")
            binding.rvChatbotMensajes.smoothScrollToPosition(adapter.itemCount - 1)
        }
    }
}