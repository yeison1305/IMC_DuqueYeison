package com.ucaldas.calculadoraimc.uim

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ucaldas.calculadoraimc.ViewModel.IMCviewModel
import java.text.DecimalFormat

@Composable
fun ImcScreen(viewModel: IMCviewModel) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
         text = "Calculadore corporal",
            fontSize = 19.sp,
            modifier = Modifier.padding(bottom = 21.dp)
        )


        Text(text = "Peso kg", modifier = Modifier.fillMaxWidth())
        OutlinedTextField(
            value = viewModel.CampoPeso,
            onValueChange = { viewModel.CampoPeso = it },
         label = { Text("Ingresa tu peso") },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
         modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(text = "Altura cm", modifier = Modifier.fillMaxWidth())
        OutlinedTextField(
            value = viewModel.CampoAltura,
            onValueChange = { viewModel.CampoAltura = it },
            label = { Text("Ingresa tu altura") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(21.dp))

        viewModel.MensajeError?.let { error ->
            Text(
                text = error,
                color = MaterialTheme.colorScheme.error,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(bottom = 22.dp)
            )
        }


        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(
                onClick = { viewModel.calcularImc() },
                modifier = Modifier.weight(1f)
            ) {
            Text(text = "Calcular peso")
            }

            Spacer(modifier = Modifier.width(16.dp))

            Button(
                onClick = { viewModel.limpiarCampos() },
                modifier = Modifier.weight(1f)
            ) {
            Text(text = "LIMPIAR")
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        if (viewModel.resultado.imc > 0) {


            val df = DecimalFormat("#.##")
            val imcFormateado = df.format(viewModel.resultado.imc)

            Text(
            text = "Tu IMC es: $imcFormateado",
                fontSize = 20.sp,
                style = MaterialTheme.typography.headlineSmall
            )

            Spacer(modifier = Modifier.height(16.dp))


            Text(
           text = "Clasificación: ${viewModel.resultado.clasificacion}",
                fontSize = 20.sp,
                style = MaterialTheme.typography.headlineSmall,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                   .background(Color(viewModel.resultado.color))
                    .padding(16.dp)
            )
        }
    }
}