package com.miniuber.driver.model;

import jakarta.persistence.*;

@Entity
public class Driver {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    private String auto;
    private int cantidadViajes;
    private int nivelEstrellas;
    private int edad;
    @Enumerated(EnumType.STRING)
    private DriverStatus estado = DriverStatus.DESCONECTADO;

    //getter y setter de ID
    public Long getId(){
        return id;
    }
    public void setId(Long id){
        this.id=id;
    }
    //getter y setter de NOMBRE
    public String getNombre(){
        return nombre;
    }
    public void setNombre(String nombre){
        this.nombre=nombre;
    }
    //getter y setter de AUTO
    public String getAuto(){
        return auto;
    }
    public void setAuto(String auto){
        this.auto=auto;
    }
    //getter y setter de cantidadViajes
    public int getCantidadViajes(){
        return cantidadViajes;
    }
    public void setCantidadViajes(int cantidadViajes){
        this.cantidadViajes=cantidadViajes;
    }
    //getter y setter de nivelEstrellas
    public int getNivelEstrellas(){
        return nivelEstrellas;
    }
    public void setNivelEstrellas(int nivelEstrellas){
        this.nivelEstrellas=nivelEstrellas;
    }
    //getter y setter de edad
    public int getEdad(){
        return edad;
    }
    public void setEdad(int edad){
        this.edad=edad;
    }
    //getter y setter de estado
    public DriverStatus getEstado(){
        return estado;
    }
    public void setEstado(DriverStatus estado){
        this.estado=estado;
    }
}


