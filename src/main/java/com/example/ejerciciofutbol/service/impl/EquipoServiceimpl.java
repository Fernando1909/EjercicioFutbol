package com.example.ejerciciofutbol.service.impl;

import com.example.ejerciciofutbol.model.Equipo;
import com.example.ejerciciofutbol.service.EquipoService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@Service
public class EquipoServiceimpl  implements EquipoService {

    private List<Equipo> equipos = new ArrayList<>();

    @Override
    public Equipo buscarEquipo(String nombre) {
        Equipo resultado = null;
        Iterator<Equipo> iterator = equipos.iterator();
        while (iterator.hasNext()) {
            iterator.next();
            if (nombre.equals(iterator.next().getNombre())) {
                resultado = iterator.next();
            }
        }
      return  resultado;
    }

    @Override
    public Equipo eliminarEquipo(String nombre) {
        Equipo resultado = null;

        Iterator<Equipo> iterator = equipos.iterator();

        while (iterator.hasNext()) {
            iterator.next();
            if (nombre.equals(iterator.next().getNombre())) {
                resultado = iterator.next();
                iterator.remove();
            }
        }

        return resultado;
    }

    @Override
    public void RegistrarEquipo(Equipo equipo) {
        this.equipos.add(equipo);
    }


    @Override
    public List<Equipo> listarEquipos() {
        return equipos;
    }

}
