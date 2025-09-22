
public class App {

    public static void main(String[] args) throws Exception {

        Celular celularA = new Celular();

        celularA.setModelo("Note");
        celularA.setMarca("Samsung");
        celularA.setCor("Azul");
        celularA.setSistemaOperacional("Android");
        celularA.setVersao(4.0f);
        celularA.setMemoria(264);
        celularA.setTamanhoTela(7.1f);
        celularA.setPreco(899.9f);
        celularA.setLigado(true);

        celularA.mostrarStatus(true);
    }
}
