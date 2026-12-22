package Clinica.OO;

public enum Especialidade {
    CLINICO_GERAL(150),
    PEDIATRA(200),
    CARDIOLOGISTA(300);

    private int valor;

    private Especialidade(int valor) {
        this.valor = valor;
    }

    public int getValor() {
        return valor;
    }

    

}
