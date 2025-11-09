package com.ucaldas.calculadoraimc

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.ucaldas.calculadoraimc.ViewModel.IMCviewModel
import com.ucaldas.calculadoraimc.uim.ImcScreen
import com.ucaldas.calculadoraimc.ui.theme.IMC_DuqueYeisonTheme
class MainActivity : ComponentActivity() {

    private val viewModel: IMCviewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {

            IMC_DuqueYeisonTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ImcScreen(viewModel = viewModel)
                }
            }
        }
    }
}