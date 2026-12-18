package dev.bhavna.sharedcart
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun App() {
    MaterialTheme {
        var list by remember { mutableStateOf(ShoppingList()) }
        var text by remember { mutableStateOf("") }
        Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("SharedCart", style = MaterialTheme.typography.headlineMedium)
            Text(platformName() + " • " + list.remaining + " remaining")
            OutlinedTextField(text, { text = it }, label = { Text("Item") }, modifier = Modifier.fillMaxWidth())
            Button(onClick = { list = list.add(text); text = "" }, enabled = text.isNotBlank()) { Text("Add item") }
            LazyColumn {
                items(list.items, key = { it.id }) { item ->
                    Row(Modifier.fillMaxWidth()) {
                        Checkbox(item.bought, { list = list.toggle(item.id) })
                        Text(item.name, Modifier.weight(1f).padding(top = 12.dp))
                        TextButton(onClick = { list = list.remove(item.id) }) { Text("Remove") }
                    }
                }
            }
        }
    }
}
