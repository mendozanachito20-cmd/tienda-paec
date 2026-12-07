package tienda.paec.ui;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.InputStream;
import java.net.URI;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/** Carga imágenes desde una URL, un archivo local o el paquete de recursos del proyecto. */
final class ImagenUtil {

    private ImagenUtil() {
    }

    static BufferedImage cargar(String valor, String... recursos) {
        BufferedImage imagen = desdeUrlOArchivo(valor);
        if (imagen != null) {
            return imagen;
        }
        for (String recurso : recursos) {
            imagen = desdeRecurso(recurso);
            if (imagen != null) {
                return imagen;
            }
        }
        return null;
    }

    static BufferedImage desdeUrlOArchivo(String valor) {
        if (valor == null || valor.isBlank()) {
            return null;
        }
        String texto = valor.trim();
        try {
            if (texto.startsWith("http://") || texto.startsWith("https://")) {
                try (InputStream entrada = URI.create(texto).toURL().openStream()) {
                    return ImageIO.read(entrada);
                }
            }
            File archivo = new File(texto);
            if (archivo.isFile()) {
                return ImageIO.read(archivo);
            }
        } catch (Exception ignorado) {
            // se intenta con los recursos
        }
        return null;
    }

    static BufferedImage desdeRecurso(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            return null;
        }
        String limpio = nombre.trim().replace('\\', '/');
        try (InputStream entrada = ImagenUtil.class.getResourceAsStream("/tienda/paec/recursos/" + limpio)) {
            if (entrada != null) {
                BufferedImage imagen = ImageIO.read(entrada);
                if (imagen != null) {
                    return imagen;
                }
            }
        } catch (Exception ignorado) {
            // se intenta desde el sistema de archivos
        }
        for (File candidato : candidatos(limpio)) {
            if (candidato.isFile()) {
                try {
                    return ImageIO.read(candidato);
                } catch (Exception ignorado) {
                    // siguiente candidato
                }
            }
        }
        return null;
    }

    /** Rutas alternativas para que la imagen también cargue en la vista de Diseño de NetBeans. */
    private static List<File> candidatos(String nombre) {
        List<File> lista = new ArrayList<>();
        lista.add(new File("src/main/resources/tienda/paec/recursos/" + nombre));
        try {
            File clases = new File(ImagenUtil.class.getProtectionDomain().getCodeSource().getLocation().toURI());
            if (clases.isFile()) {
                clases = clases.getParentFile();
            }
            if (clases != null && clases.isDirectory()) {
                lista.add(new File(clases, "tienda/paec/recursos/" + nombre));
                File raiz = clases.getParentFile() == null ? null : clases.getParentFile().getParentFile();
                if (raiz != null) {
                    lista.add(new File(raiz, "src/main/resources/tienda/paec/recursos/" + nombre));
                }
            }
        } catch (Exception ignorado) {
            // sin respaldo por clase compilada
        }
        return lista;
    }

    /** Convierte "Suéter tejido de lana" en "sueter-tejido-de-lana". */
    static String slug(String texto) {
        if (texto == null) {
            return "";
        }
        String plano = Normalizer.normalize(texto, Normalizer.Form.NFD).replaceAll("\\p{M}+", "");
        return plano.toLowerCase(Locale.ROOT)
                .replaceAll("[^a-z0-9]+", "-")
                .replaceAll("(^-+)|(-+$)", "");
    }
}
