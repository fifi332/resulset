import java.time.LocalDate;

public class Animal {
    private String codigoIdentificacion;
    private String raza;
    private char sexo;
    private LocalDate dataNacemento;
    private double peso;

    public Animal(String codigoIdentificacion, String raza, char sexo, LocalDate dataNacemento, double peso) {
        this.codigoIdentificacion = codigoIdentificacion;
        this.raza = raza;
        this.sexo = sexo;
        this.dataNacemento = dataNacemento;
        this.peso = peso;
    }

    public String getCodigoIdentificacion() { return codigoIdentificacion; }
    public String getRaza() { return raza; }
    public char getSexo() { return sexo; }
    public LocalDate getDataNacemento() { return dataNacemento; }
    public double getPeso() { return peso; }
    public void setPeso(double peso) { this.peso = peso; }
    public String toString() { return "Animal"; }
}
