package com.example.menusencompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material.icons.rounded.Menu
import androidx.compose.material.icons.rounded.Search
import com.example.menusencompose.ui.theme.MenusEnComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MenusEnComposeTheme {
                AppNavHost()
            }
        }
    }
}

@Composable
fun AppNavHost() {
    val navController = rememberNavController()
    var fabCount by remember { mutableStateOf(0) }

    NavHost(navController = navController, startDestination = "home") {
        composable("home") {
            CustomScaffold(
                onProfileClick = { navController.navigate("profile") },
                onBottomNav = { route -> navController.navigate(route) },
                onFabClick = { fabCount++ },
                fabCount = fabCount
            )
        }
        composable("profile") { ProfileScreen(onBack = { navController.popBackStack() }) }
        composable("screenA") { SimpleScreen(title = "Vista A", onBack = { navController.popBackStack() }) }
        composable("screenB") { SimpleScreen(title = "Vista B", onBack = { navController.popBackStack() }) }
        composable("screenC") { SimpleScreen(title = "Vista C", onBack = { navController.popBackStack() }) }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomScaffold(
    onProfileClick: () -> Unit,
    onBottomNav: (String) -> Unit,
    onFabClick: () -> Unit,
    fabCount: Int
) {
    Scaffold(
        topBar = { CustomTopBar(onProfileClick) },
        bottomBar = { CustomBottomBar(onBottomNav) },
        floatingActionButton = { CustomFAB(onFabClick) }
    ) { padding ->
        CustomContent(padding = padding, fabCount = fabCount)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomTopBar(onProfileClick: () -> Unit) {
    TopAppBar(
        navigationIcon = {
            IconButton(onClick = { }) {
                Icon(imageVector = Icons.Rounded.Menu, contentDescription = "Menu")
            }
        },
        title = { Text(text = "Menú Compose - Lab06") },
        actions = {
            IconButton(onClick = { }) {
                Icon(imageVector = Icons.Rounded.Search, contentDescription = "Buscar")
            }
            IconButton(onClick = onProfileClick) {
                Icon(imageVector = Icons.Outlined.AccountCircle, contentDescription = "Perfil")
            }
        }
    )
}

@Composable
fun CustomBottomBar(onBottomNav: (String) -> Unit) {
    BottomAppBar {
        Row(
            Modifier.fillMaxWidth().padding(horizontal = 8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            IconButton(onClick = { onBottomNav("screenA") }) { Icon(Icons.Filled.Home, contentDescription = "A") }
            IconButton(onClick = { onBottomNav("screenB") }) { Icon(Icons.Filled.Favorite, contentDescription = "B") }
            IconButton(onClick = { onBottomNav("screenC") }) { Icon(Icons.Filled.Settings, contentDescription = "C") }
            IconButton(onClick = { onBottomNav("profile") }) { Icon(Icons.Filled.Person, contentDescription = "Perfil") }
        }
    }
}

@Composable
fun CustomFAB(onClick: () -> Unit) {
    FloatingActionButton(onClick = onClick) {
        Text(fontSize = 20.sp, text = "+")
    }
}

@Composable
fun CustomContent(padding: PaddingValues, fabCount: Int) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(padding)
            .padding(16.dp),
        verticalArrangement = Arrangement.Top
    ) {
        Text(text = "Contenido principal de la app", style = MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(12.dp))
        Text(text = "Veces que presionaste FAB: $fabCount", style = MaterialTheme.typography.bodyLarge)
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = "Coloca aquí tu contenido: listas, tarjetas, etc.")
    }
}

@Composable
fun ProfileScreen(onBack: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(text = "Perfil de usuario", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = "Nombre: Juan Pérez")
        Spacer(modifier = Modifier.height(12.dp))
        Button(onClick = onBack) { Text("Regresar") }
    }
}

@Composable
fun SimpleScreen(title: String, onBack: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(text = title, style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(12.dp))
        Button(onClick = onBack) { Text("Volver") }
    }
}
