public class CodigoIdentificacion {
    private CodigoIdentificacion(){

    }
    public static boolean verificarCodigoIdentificacion(String codIdentificacion) {
        if (codIdentificacion == null || codIdentificacion.isEmpty()) {
            return false;
        }

        String[] partes = codIdentificacion.split(" ");

        if (partes.length != 5) {
            return false;
        }

        if (!partes[0].equals("ES")) {
            return false;
        }

        if (partes[1].length() != 22) {
            return false;
        }

        if (!partes[2].equals("11")) {
            return false;
        }
        if (partes[3].length() != 4 && partes[4].length() != 4) {
            return false;
        }

        try{
            Integer.parseInt(partes[1]);
            Integer.parseInt(partes[3]);
            Integer.parseInt(partes[4]);
        }catch (NumberFormatException e){
            return false;
        }
        return false;
    }
}
