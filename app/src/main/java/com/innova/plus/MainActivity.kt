package com.innova.plus

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { InnovaApp() }
    }
}

@Composable
fun InnovaApp() {
    var lang by remember { mutableStateOf("fr") }
    var question by remember { mutableStateOf("") }
    var messages by remember { mutableStateOf(listOf("Bonjour Adou ! Je suis INNOVA IA. Que veux-tu apprendre aujourd'hui ?")) }
    var scope = rememberCoroutineScope()

    val welcome = when(lang) {
        "baoule" -> "Bisa mi, n'sekle ?"
        "dioula" -> "I ka nininkali ke ?"
        "en" -> "Ask me anything !"
        else -> "Pose-moi une question !"
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp).background(Color(0xFFFFF7ED))) {
        Text("INNOVA PLUS", style = MaterialTheme.typography.headlineMedium, color = Color(0xFF0A7A42))
        Text("Apprendre. Innover. Grandir.", color = Color(0xFFFF6B00))

        Spacer(modifier = Modifier.height(12.dp))

        Row {
            Button(onClick = { lang = "fr" }) { Text("FR") }
            Spacer(modifier = Modifier.width(4.dp))
            Button(onClick = { lang = "baoule" }) { Text("Baoulé") }
            Spacer(modifier = Modifier.width(4.dp))
            Button(onClick = { lang = "dioula" }) { Text("Dioula") }
            Spacer(modifier = Modifier.width(4.dp))
            Button(onClick = { lang = "en" }) { Text("EN") }
        }

        Spacer(modifier = Modifier.height(12.dp))
        Text(welcome, color = Color.Black)

        LazyColumn(modifier = Modifier.weight(1f).padding(vertical = 8.dp)) {
            items(messages) { msg ->
                Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp), shape = RoundedCornerShape(12.dp)) {
                    Text(msg, modifier = Modifier.padding(12.dp))
                }
            }
        }

        Row {
            TextField(value = question, onValueChange = { question = it }, modifier = Modifier.weight(1f), placeholder = { Text("Écris ta question...") })
            Spacer(modifier = Modifier.width(8.dp))
            Button(onClick = {
                if (question.isNotBlank()) {
                    val q = question
                    messages = messages + "Toi : $q"
                    question = ""
                    scope.launch {
                        // Ici on branchera la vraie IA Vercel plus tard
                        delay(800)
                        val rep = when(lang) {
                            "baoule" -> "Yô n'woun, a yô sran ! On va apprendre ensemble."
                            "dioula" -> "A ka nyi, an ben kalan ke gnongon !"
                            "en" -> "Great question ! Let's learn step by step."
                            else -> "Super question ! On va décomposer ça étape par étape. Veux-tu un exemple ?"
                        }
                        messages = messages + "INNOVA IA : $rep"
                    }
                }
            }) { Text("Envoyer") }
        }

        Spacer(modifier = Modifier.height(12.dp))
        Text("📚 Learning : Leçon 3 - Les fractions")
        Text("✅ Tâches du jour : Lire leçon 3")
    }
}