package com.krakedev.asistencias.controlador;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.krakedev.asistencias.dto.Asistencia;
import com.krakedev.asistencias.dto.RegistroAsistencia;
import com.krakedev.asistencias.servicios.ServicioAsistencia;

@RestController
@RequestMapping("/asistencias")
public class ControladorAsistencia {

    @Autowired
    private ServicioAsistencia servicioAsistencia;

    @PostMapping("/registrar/{cedula}")
    public RegistroAsistencia registrar(@PathVariable String cedula) {
        return servicioAsistencia.registrarAsistencia(cedula);
    }

    @GetMapping("/consultar/{cedula}")
    public ArrayList<Asistencia> consultar(@PathVariable String cedula) {
        return servicioAsistencia.consultarAsistencia(cedula);
    }

    @GetMapping("/listar")
    public ArrayList<RegistroAsistencia> listar() {
        return servicioAsistencia.listarRegistros();
    }
}