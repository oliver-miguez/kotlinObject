package gz.dam.repaso

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch

object MyViewModel: ViewModel() {

    val estadoActual = MutableStateFlow<Estados>(Estados.ESTADO1)
    val contador = MutableStateFlow<Int>(10)

    val textoEnviar = MutableStateFlow<String>("")

    fun cuentaAtras(){
        Log.d("View","CuentaAtras")
        viewModelScope.launch {
            Log.d("Currutina","${estadoActual.value}")
            if(estadoActual.value == Estados.ESTADO2){
                while (contador.value >= 0){
                    contador.value -= 1
                    delay(1000)
                }
                reiniciarCunetaAtras()
            }
        }

    }

    fun reiniciarCunetaAtras(){
        contador.value = 10
    }

    fun cambiarEstado(){
        if(estadoActual.value == Estados.ESTADO1){
            estadoActual.value = Estados.ESTADO2
        }else if (estadoActual.value == Estados.ESTADO2){
            estadoActual.value = Estados.ESTADO1
        }//else if(estadoActual.value == Estados.ESTADO3){
           // estadoActual.value = Estados.ESTADO1
        //}
    }


    fun textoEnviar(){
        Log.d("View","texto")
        if(estadoActual.value == Estados.ESTADO1) {
            textoEnviar.value = "Texto"
        }
    }

}