package gz.dam.repaso

enum class Estados(val funcion:()-> Unit){
    ESTADO1({ MyViewModel.textoEnviar()}),
    ESTADO2({ MyViewModel.cuentaAtras() }),

}