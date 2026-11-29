import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// 1. Objeto Noticia que representa el evento
class Noticia {
    private String titulo;
    private String categoria;
    private String contenido;

    public Noticia(String titulo, String categoria, String contenido) {
        this.titulo = titulo;
        this.categoria = categoria;
        this.contenido = contenido;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getCategoria() {
        return categoria;
    }

    public String getContenido() {
        return contenido;
    }
}

// 2. Interfaz del Observador
interface ObservadorNoticias {
    void recibirNoticia(Noticia noticia);
}

// 3. Sujeto Concreto / Gestor de Eventos Filtrados
class PortalNoticias {
    private Map<String, List<ObservadorNoticias>> suscripciones;

    public PortalNoticias() {
        this.suscripciones = new HashMap<>();
    }

    public void suscribir(String categoria, ObservadorNoticias o) {
        String catUpper = categoria.toUpperCase();
        suscripciones.putIfAbsent(catUpper, new ArrayList<>());
        suscripciones.get(catUpper).add(o);
        System.out.println("[PORTAL] Usuario suscrito a la categoria: " + catUpper);
    }

    public void desvincular(String categoria, ObservadorNoticias o) {
        String catUpper = categoria.toUpperCase();
        if (suscripciones.containsKey(catUpper)) {
            suscripciones.get(catUpper).remove(o);
            System.out.println("[PORTAL] Usuario desvinculado de la categoria: " + catUpper);
        }
    }

    public void publicarNoticia(String titulo, String categoria, String contenido) {
        Noticia nuevaNoticia = new Noticia(titulo, categoria.toUpperCase(), contenido);
        System.out.println("\n[NUEVA PUBLICACION] Categoria: " + nuevaNoticia.getCategoria() + " | Titulo: " + nuevaNoticia.getTitulo());

        List<ObservadorNoticias> lectores = suscripciones.get(nuevaNoticia.getCategoria());
        if (lectores != null && !lectores.isEmpty()) {
            for (ObservadorNoticias lector : lectores) {
                lector.recibirNoticia(nuevaNoticia);
            }
        } else {
            System.out.println("[PORTAL] No hay lectores suscritos a esta categoria.");
        }
    }
}

// 4. Observador Concreto
class UsuarioLector implements ObservadorNoticias {
    private String nombre;

    public UsuarioLector(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public void recibirNoticia(Noticia noticia) {
        System.out.println("[BANDEJA DE " + nombre.toUpperCase() + "] Noticia recibida (" + noticia.getCategoria() + "): "
                + noticia.getTitulo() + " -> " + noticia.getContenido());
    }
}

// 5. Clase Principal Ejecutable
public class Main {
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("   SUSCRIPCION A CANALES DE NOTICIAS DIGITALES    ");
        System.out.println("==================================================\n");

        PortalNoticias portal = new PortalNoticias();

        UsuarioLector juan = new UsuarioLector("Juan");
        UsuarioLector maria = new UsuarioLector("Maria");
        UsuarioLector pedro = new UsuarioLector("Pedro");

        System.out.println("--- Gestionando suscripciones por categoria ---");
        portal.suscribir("TECNOLOGIA", juan);
        portal.suscribir("TECNOLOGIA", maria);
        portal.suscribir("DEPORTES", maria);
        portal.suscribir("DEPORTES", pedro);
        portal.suscribir("ECONOMIA", juan);

        // Publicacion 1: Tecnologia (Notifica a Juan y Maria)
        portal.publicarNoticia("Nuevo Procesador Cuantico Presentado", "TECNOLOGIA", "Se revelaron detalles del chip revolucionario.");

        // Publicacion 2: Deportes (Notifica a Maria y Pedro)
        portal.publicarNoticia("Victoria en la Final de la Copa", "DEPORTES", "El equipo local se corono campeon tras vencer 2-1.");

        // Desvincular a Maria de Deportes
        System.out.println("\n--- Cancelando suscripcion de Maria en Deportes ---");
        portal.desvincular("DEPORTES", maria);

        // Publicacion 3: Deportes (Notifica solo a Pedro)
        portal.publicarNoticia("Record Mundial de Atletismo Batido", "DEPORTES", "Un nuevo tiempo de 9.45s fue registrado.");

        // Publicacion 4: Economia (Notifica a Juan)
        portal.publicarNoticia("Baja en las Tasas de Interes", "ECONOMIA", "El Banco Central anuncio medidas de estimulo.");
    }
}