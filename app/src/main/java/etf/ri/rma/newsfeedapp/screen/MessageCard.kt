package etf.ri.rma.newsfeedapp.screen

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.*

@Composable
fun MessageCard(message: String) {
    Box(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(text = message)
    }
}
