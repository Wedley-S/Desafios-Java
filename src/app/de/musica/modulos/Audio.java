package app.de.musica.modulos;

public class Audio {
    private String titulo;
    private int totalReproducao;
    private int totalcurtida;
    private int classificacao;

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getTotalReproducao() {
        return totalReproducao;
    }

    public int getTotalcurtida() {
        return totalcurtida;
    }

    public int getClassificacao() {
        return classificacao;
    }

    public void curtir(){
        this.totalcurtida++;
    }

    public void reproduz(){
        this.totalReproducao++;
    }
}
