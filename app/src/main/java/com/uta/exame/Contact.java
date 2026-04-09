package com.uta.exame;
import java.io.Serializable;
public class Contact implements Serializable {
    private String nombre;
    private String telefono;
    private String email;
    private String calle;
    private String ciudad;
    private String estado;
    private String zip;

    public Contact() {
    }

    public Contact(String nombre, String telefono, String email,
                   String calle, String ciudad, String estado, String zip) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.email = email;
        this.calle = calle;
        this.ciudad = ciudad;
        this.estado = estado;
        this.zip = zip;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCalle() {
        return calle;
    }

    public void setCalle(String calle) {
        this.calle = calle;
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

    public String getZip() {
        return zip;
    }

    public void setZip(String zip) {
        this.zip = zip;
    }

    @Override
    public String toString() {
        return nombre + "\nTel: " + telefono + "\nEmail: " + email;
    }
}