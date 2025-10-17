package com.example.mylistview;
public class Encapsulador {

    private int idImagen;
    private String titulo;
    private String textoContenido;
    private boolean favorito;

    public Encapsulador(int idImagen, String titulo, String textoContenido, boolean favorito) {
        this.idImagen = idImagen;
        this.titulo = titulo;
        this.textoContenido = textoContenido;
        this.favorito = favorito;
    }

    // Métodos "getters" para acceder a los atributos
    public int get_idimagen() { return idImagen; }
    public String get_textoTitulo() { return titulo; }
    public String get_textoContenido() { return textoContenido; }
    public boolean get_checkbox() { return favorito; }
}
