package com.example.ejerciciofutbol.service;

import com.example.ejerciciofutbol.model.Equipo;

import java.util.List;

public interface EquipoService {

    public List<Equipo> listarEquipos();

    public void RegistrarEquipo(Equipo equipo);

    public Equipo buscarEquipo(String nombre);

    public Equipo eliminarEquipo(String nombre);

}
