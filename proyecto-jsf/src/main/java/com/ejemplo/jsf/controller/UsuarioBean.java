package com.ejemplo.jsf.controller;

import com.ejemplo.jsf.model.Usuario;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Named("usuarioBean")
@SessionScoped
public class UsuarioBean implements Serializable {

    private String nombre;
    private String correo;
    private List<Usuario> usuarios = new ArrayList<>();

    // Acción: agregar usuario
    public String registrar() {
        Usuario nuevo = new Usuario(nombre, correo);
        usuarios.add(nuevo);
        nombre = "";
        correo = "";
        return "lista.xhtml?faces-redirect=true";
    }

    public List<Usuario> getUsuarios() {
        return usuarios;
    }

    // Getters y Setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }
}
