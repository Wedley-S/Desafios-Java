package app.de.musica.principal;

import app.de.musica.modulos.Musica;
import app.de.musica.modulos.Podcast;
import app.de.musica.modulos.minhasPreferidas;

public class Main {
    public static void main(String[] args) {
        Musica minhaMusica = new Musica();
        minhaMusica.setAlbum("Soft Descent");
        minhaMusica.setCantor("Gustavo Santaolla");

        for (int i = 0; i < 1000; i++){
            minhaMusica.reproduz();
        }

        for (int i = 0; i < 50; i++){
            minhaMusica.curtir();
        }

        Podcast meuPodcast = new Podcast();
        meuPodcast.setTitulo("Bolha Dev");
        meuPodcast.setApresentador("Gustavo Santaolla");

        for (int i = 0; i < 100; i++){
            meuPodcast.reproduz();
        }

        for (int i = 0; i < 150; i++){
            meuPodcast.curtir();
        }

        minhasPreferidas preferidas = new minhasPreferidas();
        preferidas.inclui(meuPodcast);
        preferidas.inclui(minhaMusica);
    }
}
