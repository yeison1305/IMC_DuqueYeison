package com.ucaldas.calculadoraimc.ViewModel
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.ucaldas.calculadoraimc.model.ImcResult
import java.text.DecimalFormat


class IMCviewModel : ViewModel() {
    var CampoPeso by mutableStateOf("")
    var CampoAltura by mutableStateOf("")
    var resultado by mutableStateOf(ImcResult())
    var MensajeError by mutableStateOf<String?>(null)

    fun calcularImc() {

        MensajeError = null
        val pesoDec= CampoPeso.toDoubleOrNull()
        val alturaCm = CampoAltura.toDoubleOrNull()

        if (pesoDec == null || alturaCm == null || pesoDec <= 0 || alturaCm <= 0) {
            MensajeError = "ingrese numeros mayores a cero."
            return
        }
        val alturaM = alturaCm / 100.0
        val imcCalculado = pesoDec / (alturaM * alturaM)
        var clasificacion = String()
        val color: Long

        if (imcCalculado< 18.5) {
            clasificacion = "bajo peso"
            color = 0xFFBBDEFB
        } else if (imcCalculado >= 18.5 && imcCalculado <= 24.9 ) {
            clasificacion = "peso normal"
            color = 0xFFC8E6C9

        } else if (imcCalculado >= 25.0 && imcCalculado <= 29.9) {
            clasificacion = "sobre peso"
            color = 0xFFFFF9C4
        } else {
            clasificacion = "obesidad"
            color = 0xFFFFCDD2
        }

        resultado = ImcResult(
            imc = imcCalculado,
            clasificacion = clasificacion,
            color = color
        )
    }


    fun limpiarCampos() {
        CampoPeso = ""
        CampoAltura = ""
        resultado = ImcResult()
        MensajeError = null
    }
}
