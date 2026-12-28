package com.qasim.diplomacy

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { Game() }
    }
}

data class Country(val name: String, val flag: String, var power: Int, var relation: Int, var status: String = "Neutral")

@Composable
fun Game() {
    var turn by remember { mutableIntStateOf(1) }
    var gold by remember { mutableIntStateOf(1000) }
    var soldiers by remember { mutableIntStateOf(50) }
    var tanks by remember { mutableIntStateOf(5) }
    var jets by remember { mutableIntStateOf(2) }
    var message by remember { mutableStateOf("Qasim, duniya tumhara intezar kar rahi hai!") }
    val countries = remember { mutableStateListOf(
        Country("India", "IN", 120, -20),
        Country("China", "CN", 200, 40),
        Country("Iran", "IR", 80, 10),
        Country("Afghanistan", "AF", 40, 0),
        Country("USA", "US", 300, -10),
        Country("Russia", "RU", 220, 20),
        Country("Turkey", "TR", 110, 50),
        Country("Saudi Arabia", "SA", 90, 30)
    ) }
    val myPower = soldiers + tanks * 10 + jets * 25

    Column(modifier = Modifier.fillMaxSize().background(Color(0xFF0B1D2A)).verticalScroll(rememberScrollState()).padding(16.dp)) {
        Text("QASIM DIPLOMACY", color = Color.Yellow, fontSize = 28.sp, fontWeight = FontWeight.Bold)
        Text("Pakistan ke Leader: Qasim", color = Color.White, fontSize = 16.sp)
        Spacer(Modifier.height(10.dp))
        Card(colors = CardDefaults.cardColors(containerColor = Color(0xFF16344A))) {
            Column(Modifier.padding(12.dp)) {
                Text("Turn: $turn    Gold: $gold", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                Text("Soldiers: $soldiers   Tanks: $tanks   Jets: $jets", color = Color.White)
                Text("Meri Power: $myPower", color = Color.Cyan, fontWeight = FontWeight.Bold)
            }
        }
        Spacer(Modifier.height(10.dp))
        Text(message, color = Color(0xFFFFD54F), fontSize = 16.sp)
        Spacer(Modifier.height(14.dp))
        Text("ARMY BANAO", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        Row {
            Button(onClick = { if (gold >= 100) { gold -= 100; soldiers += 20; message = "20 naye soldiers bhartee ho gaye!" } else message = "Gold kam hai ji!" }) { Text("Soldier +20\n100 Gold") }
            Spacer(Modifier.width(8.dp))
            Button(onClick = { if (gold >= 200) { gold -= 200; tanks += 2; message = "2 naye tank aa gaye!" } else message = "Gold kam hai ji!" }) { Text("Tank +2\n200 Gold") }
            Spacer(Modifier.width(8.dp))
            Button(onClick = { if (gold >= 300) { gold -= 300; jets += 1; message = "1 naya fighter jet aa gaya!" } else message = "Gold kam hai ji!" }) { Text("Jet +1\n300 Gold") }
        }
        Spacer(Modifier.height(18.dp))
        Text("DUNIYA KA MAP", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        Text("Har mulk se Trade, Alliance ya Hamla karo", color = Color.LightGray)
        countries.forEach { c ->
            Spacer(Modifier.height(10.dp))
            Card(colors = CardDefaults.cardColors(containerColor = Color(0xFF1E3A4C))) {
                Column(Modifier.padding(12.dp)) {
                    Text("[${c.flag}] ${c.name}", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    Text("Power: ${c.power}   Relation: ${c.relation}   Status: ${c.status}", color = Color.LightGray)
                    Spacer(Modifier.height(8.dp))
                    Row {
                        Button(onClick = {
                            if (c.status == "Qasim ke paas") message = c.name + " pehle hi tumhara hai!"
                            else { gold += 150; c.relation += 10; message = c.name + " se trade ho gayi, +150 Gold!" }
                        }) { Text("Trade") }
                        Spacer(Modifier.width(6.dp))
                        Button(onClick = {
                            if (c.relation >= 30) { c.status = "Dost"; gold += 100; message = c.name + " tumhara dost ban gaya! +100 Gold" }
                            else { c.relation += 15; message = c.name + " kehta hai pehle relation behtar karo. Relation +15" }
                        }) { Text("Alliance") }
                        Spacer(Modifier.width(6.dp))
                        Button(colors = ButtonDefaults.buttonColors(containerColor = Color.Red), onClick = {
                            if (c.status == "Qasim ke paas") message = c.name + " pehle hi jeet chuke ho!"
                            else {
                                c.relation = -100
                                if (myPower + Random.nextInt(0, 80) > c.power) {
                                    c.status = "Qasim ke paas"; gold += 400; soldiers = (soldiers - 15).coerceAtLeast(0)
                                    message = "Jeet gaye! " + c.name + " par Qasim ka jhanda lag gaya! +400 Gold"
                                } else {
                                    c.status = "Jang"; soldiers = (soldiers - 25).coerceAtLeast(0); tanks = (tanks - 2).coerceAtLeast(0)
                                    message = c.name + " ne hamla rok diya! Army aur banao phir hamla karo."
                                }
                            }
                        }) { Text("Hamla") }
                    }
                }
            }
        }
        Spacer(Modifier.height(20.dp))
        Button(modifier = Modifier.fillMaxWidth().height(55.dp), colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E7D32)), onClick = {
            turn++; gold += 200
            countries.forEach { if (it.status == "Dost") gold += 50 }
            message = listOf("Naya saal aa gaya, tax se +200 Gold mila.", "Dost mulkon ne tohfe bheje!", "Duniya mein Qasim ki taqat ki charcha hai.", "Army ne parade ki, log khush ho gaye.").random()
        }) { Text("NEXT TURN", fontSize = 18.sp, fontWeight = FontWeight.Bold) }
        Spacer(Modifier.height(30.dp))
    }
}
