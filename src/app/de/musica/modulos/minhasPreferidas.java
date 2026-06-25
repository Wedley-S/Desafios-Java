package app.de.musica.modulos;

public class minhasPreferidas {
    public void inclui(Audio audio) {
        if (audio.getClassificacao() >= 6){
            System.out.println(audio.getTitulo() + "é considerado sucesso");
        } else {
            System.out.println("é uma boa escolha");
        }
    }
}
