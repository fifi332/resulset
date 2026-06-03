
public class Persoa2 {
    private String nome;
    private String dni;
    private int edade;

    // Constructor vacío (por defecto)
    public Persoa2() {
    }

    // Constructor con parámetros
    public Persoa2(String nome, String dni, int edade) {
        this.nome = nome;
        this.dni = dni;
        this.edade = edade;
    }

    // Métodos Getters y Setters
    public String getNome() {
        return this.nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDNI() {
        return this.dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public int getEdade() {
        return this.edade;
    }

    public void setEdade(int edade) {
        this.edade = edade;
    }

    /**
     * Sobrescribimos el método toString para que Java sepa cómo
     * representar este objeto en texto al hacer un System.out.println
     */
    @Override
    public String toString() {
        return "Persoa2 [Nome: " + nome + ", DNI: " + dni + ", Edade: " + edade + "]";
    }
}