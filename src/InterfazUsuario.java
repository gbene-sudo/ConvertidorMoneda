public class InterfazUsuario {
    public void IniciarMenu(){
        String menu = """
               ********************************
                    CONVERSOR DE MONEDAS                
               1) ARS -> USD
               2) USD -> ARS
               3) BRL -> USD
               4) USD -> BRL
               5) CLP -> USD
               6) USD -> CLP
               7) Salir
               
               Elija una opción valida:
              *********************************
                """;
        System.out.println(menu);
    }
}
