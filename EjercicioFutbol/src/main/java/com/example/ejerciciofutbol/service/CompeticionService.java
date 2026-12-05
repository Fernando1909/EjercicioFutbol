package com.example.ejerciciofutbol.service;

import com.example.ejerciciofutbol.model.Equipo;

public interface CompeticionService {


    void registarPartido(Equipo team1,int golesLocal, Equipo team2, int golesVisitante);
}
