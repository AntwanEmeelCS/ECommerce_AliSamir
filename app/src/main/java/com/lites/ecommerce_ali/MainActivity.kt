package com.lites.ecommerce_ali

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.lifecycleScope
import com.lites.ecommerce_ali.core.network.NetworkModule
import com.lites.ecommerce_ali.core.resources.Ecommerce_aliTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Ecommerce_aliTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
        val networkModule= NetworkModule();
        val commerceService=networkModule.provideCommerceService(networkModule.provideRetrofit(networkModule.provideClient()));
        //create coroutine scope
        lifecycleScope.launch {
            commerceService.getCategories()
            Log.d("Test API", "After commerce service")
        }
        Log.d("Test API", "Hello Route!")
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Ecommerce_aliTheme {
        Greeting("Android")
    }
}