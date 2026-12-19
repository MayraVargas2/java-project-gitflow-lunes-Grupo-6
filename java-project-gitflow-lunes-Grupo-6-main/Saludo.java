public class Saludo {
    public String generarSaludo(String nombre) {
        return generarSaludo(nombre, "es");
    }

    public String generarSaludo(String nombre, String idioma) {
        String objetivo = (nombre == null || nombre.isEmpty()) ? "Invitado" : nombre;
        if (idioma == null) {
            return "¡Hola, " + objetivo + "!";
        }
        switch (idioma.toLowerCase()) {
            case "es":
                return "¡Hola, " + objetivo + "!";
            case "en":
                return "Hello, " + objetivo + "!";
            case "fr":
                return "Bonjour, " + objetivo + "!";
            default:
                return "¡Hola, " + objetivo + "!";
        }
    }
}