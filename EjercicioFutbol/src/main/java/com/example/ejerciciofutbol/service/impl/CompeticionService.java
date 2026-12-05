package com.example.ejerciciofutbol.service.impl;

import com.example.ejerciciofutbol.model.Equipo;
import com.example.ejerciciofutbol.model.Partido;

import java.util.ArrayList;

public class CompeticionService implements com.example.ejerciciofutbol.service.CompeticionService {
    private ArrayList<Partido> partidos = new ArrayList<>();

    @Override
    public void registarPartido(Equipo team1, int GolesLocal,  Equipo team2, int golesVisitante) {
        if (!team1.equals(team2)) {
            Partido partido = new Partido(team1, GolesLocal, team2, golesVisitante);
            partidos.add(partido);
        }
    }


}
