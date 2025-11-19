package gz.dam.repaso

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun UI (viewModel: MyViewModel){

    Menu(viewModel)
}


@Composable
fun Menu(viewModel: MyViewModel){
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center){
        Column(Modifier.padding(16.dp)) {
            Row{
                MostrarEstado(viewModel)
            }
            Row{
                BotonEstado(viewModel)
            }
            Row{
                BotonFunciones(viewModel)
            }
        }
    }
}

@Composable
fun MostrarEstado(viewModel: MyViewModel){
    val estados = viewModel.estadoActual.collectAsState().value
    Text(
        text = "Estado actual: $estados"
    )
}

@Composable
fun BotonEstado(viewModel: MyViewModel){

    Button(
        onClick = {viewModel.cambiarEstado()}
    ) {
        Text("Siguiente Estado")
    }
}

@Composable
fun BotonFunciones(viewModel: MyViewModel){

    val estadoActual  = viewModel.estadoActual.collectAsState().value
    val funcion = estadoActual.funcion
    val cuenta = viewModel.contador.collectAsState().value
    val texto = viewModel.textoEnviar.collectAsState().value

    // Boton de la funciones
    Button(
        onClick = funcion
    ) {
        Text(
            text = "Funcion:"
        )
    }

    // Areas de texto donde muestro el contador o el mensaje generado
    Text(
        "Cuenta: $cuenta"
    )
    Text(
        text = "\r Texto: $texto"
    )
}


@Preview(showBackground = true)
@Composable
fun previewUI(){
    UI(viewModel = MyViewModel)
}