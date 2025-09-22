
public class Celular {

    private String modelo;
    private String marca;
    private String cor;
    private String sistemaOperacional;
    private float versao;
    private int memoria;
    private float tamanhoTela;
    private float preco;
    private boolean ligado;

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getModelo() {
        return modelo;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getMarca() {
        return marca;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public String getCor() {
        return cor;
    }

    public void setSistemaOperacional(String sistemaOperacional) {
        this.sistemaOperacional = sistemaOperacional;
    }

    public String getsistemaOperacional() {
        return sistemaOperacional;
    }

    public void setVersao(float versao) {
        this.versao = versao;
    }

    public float getVersao() {
        return versao;
    }

    public void setMemoria(int memoria) {
        this.memoria = memoria;
    }

    public int getMemoria() {
        return memoria;
    }

    public void setTamanhoTela(float tamanhoTela) {
        this.tamanhoTela = tamanhoTela;
    }

    public float getTamanhoTela() {
        return tamanhoTela;
    }

    public void setPreco(float preco) {
        this.preco = preco;
    }

    public float getPreco() {
        return preco;
    }

    public void setLigado(boolean ligado) {
        this.ligado = ligado;
    }

    public boolean getLigado() {
        return ligado;
    }

    void mostrarStatus(boolean ligadodesligado) {
        if (ligadodesligado != true) {

            System.out.format("O celular esta desligado");
        } else {
            System.out.format("O celular esta ligado");
        }
    }
}
