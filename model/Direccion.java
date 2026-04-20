package model;

public class Direccion {
    private String calle;
    private int numero;
    private int pisoDepartamento;
    private String codigoPostal;
    private String ciudad;
    private String estado;
    private String pais;
    private String referencia;

    public Direccion(String calle, int numero, String ciudad, String estado, String pais, String codigoPostal) {
        this.calle = calle;
        this.numero = numero;
        this.ciudad = ciudad;
        this.estado = estado;
        this.pais = pais;
        this.codigoPostal = codigoPostal;
    }

    public String formatoEnvio() {
        StringBuilder formato = new StringBuilder();
        formato.append(calle).append(" ").append(numero);
        if (pisoDepartamento > 0) {
            formato.append(", Piso ").append(pisoDepartamento);
        }
        formato.append("\n").append(ciudad).append(", ").append(estado);
        formato.append("\n").append(pais).append(" - CP: ").append(codigoPostal);
        return formato.toString();
    }

    public boolean comparar(Direccion otra) {
        return this.calle.equals(otra.calle) && 
               this.numero == otra.numero && 
               this.ciudad.equals(otra.ciudad);
    }

    // Getters y Setters
    public String getCalle() {
        return calle;
    }

    public void setCalle(String calle) {
        this.calle = calle;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public int getPisoDepartamento() {
        return pisoDepartamento;
    }

    public void setPisoDepartamento(int pisoDepartamento) {
        this.pisoDepartamento = pisoDepartamento;
    }

    public String getCodigoPostal() {
        return codigoPostal;
    }

    public void setCodigoPostal(String codigoPostal) {
        this.codigoPostal = codigoPostal;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public String getReferencia() {
        return referencia;
    }

    public void setReferencia(String referencia) {
        this.referencia = referencia;
    }
}