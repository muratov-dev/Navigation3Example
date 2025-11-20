package dev.ymuratov.navigation3

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun RouteAContainer(modifier: Modifier = Modifier, navigateToB: (String) -> Unit = {}) {
    RouteAContent(modifier = modifier, navigateToB = navigateToB)
}

@Composable
private fun RouteAContent(modifier: Modifier = Modifier, navigateToB: (String) -> Unit = {}) {
    Scaffold(modifier = modifier) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            repeat(10) { itemId ->
                Box(
                    modifier = Modifier
                        .padding(horizontal = 16.dp)
                        .fillMaxWidth()
                        .background(color = Color.White, RoundedCornerShape(8.dp))
                        .clip(RoundedCornerShape(8.dp))
                        .clickable { navigateToB(itemId.toString()) }
                        .padding(horizontal = 8.dp, vertical = 4.dp)) {
                    Text(text = "Item $itemId")
                }
            }
        }
    }
}