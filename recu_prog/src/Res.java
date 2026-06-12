import java.time.LocalDate;
import java.util.Objects;

public class Res {
    private String codigo_identificacion;
    private String raza;
    private char sexo;
    private double peso;
    private LocalDate data_nacemento;
    private Res pai;
    private Res nai;

    public Res(String codigo_identificacion, String raza, char sexo, double peso, LocalDate data_nacemento, Res pai, Res nai) {
        this.codigo_identificacion = codigo_identificacion;
        this.raza = raza;
        this.sexo = sexo;
        this.peso = peso;
        this.data_nacemento = data_nacemento;
        this.pai = pai;
        this.nai = nai;
    }

    public String getCodigo_identificacion() {
        return codigo_identificacion;
    }

    public void setCodigo_identificacion(String codigo_identificacion) {
        this.codigo_identificacion = codigo_identificacion;
    }

    public String getRaza() {
        return raza;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }

    public char getSexo() {
        return sexo;
    }

    public void setSexo(char sexo) {
        this.sexo = sexo;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public LocalDate getData_nacemento() {
        return data_nacemento;
    }

    public void setData_nacemento(LocalDate data_nacemento) {
        this.data_nacemento = data_nacemento;
    }

    public Res getPai() {
        return pai;
    }

    public void setPai(Res pai) {
        this.pai = pai;
    }

    public Res getNai() {
        return nai;
    }

    public void setNai(Res nai) {
        this.nai = nai;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Res res = (Res) o;
        return Objects.equals(codigo_identificacion, res.codigo_identificacion);
    }

    @Override
    public String toString() {
        return "Res{" +
                "Codigo:'" + codigo_identificacion + '\'' +
                ", raza:'" + raza + ", peso=" + peso + "kg" + ", data_nacemento=" + data_nacemento + '\'' +
                ", pai=" + pai + ", nai=" + nai + '}';
    }
}
