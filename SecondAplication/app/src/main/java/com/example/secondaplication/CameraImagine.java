package com.example.secondaplication;

public class CameraImagine {
    private String titlu;
    private String urlImagine;
    private String urlWeb;

    public CameraImagine(String titlu, String urlImagine, String urlWeb) {
        this.titlu = titlu;
        this.urlImagine = urlImagine;
        this.urlWeb = urlWeb;
    }

    public String getTitlu() {
        return titlu;
    }

    public String getUrlImagine() {
        return urlImagine;
    }

    public String getUrlWeb() {
        return urlWeb;
    }
}
