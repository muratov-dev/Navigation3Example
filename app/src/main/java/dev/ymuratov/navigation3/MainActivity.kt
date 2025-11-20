package dev.ymuratov.navigation3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val backStack = remember { mutableStateListOf<Screen>(Screen.RouteA) }
            NavDisplay(backStack = backStack, onBack = { backStack.removeLastOrNull() }, entryProvider = entryProvider {
                entry<Screen.RouteA> {
                    RouteAContainer(modifier = Modifier.background(color = Color.LightGray)) { itemId ->
                        backStack.add(Screen.RouteB(itemId))
                    }
                }
                entry<Screen.RouteB> { key ->
                    RouteBContainer(modifier = Modifier.background(color = Color.LightGray), itemId = key.id)
                }
            })
        }
    }
}