package com.krakedev.asistencias.controlador;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.krakedev.asistencias.dto.Estudiante;
import com.krakedev.asistencias.servicios.ServicioEstudiantes;

@RestController
@RequestMapping("/estudiantes")
public class ControladorEstudiantes {

    @Autowired
    private ServicioEstudiantes servicioEstudiantes;

    @PostMapping("/agregar")
    public void agregar(@RequestBody Estudiante estudiante) {
        servicioEstudiantes.agregar(estudiante);
    }

    @GetMapping("/buscar/{cedula}")
    public Estudiante buscar(@PathVariable String cedula) {
        return servicioEstudiantes.buscarPorCedula(cedula);
    }

    @DeleteMapping("/eliminar/{cedula}")
    public void eliminar(@PathVariable String cedula) {
        servicioEstudiantes.eliminar(cedula);
    }

    @PutMapping("/actualizar/{cedula}")
    public void actualizar(@PathVariable String cedula,
                           @RequestBody Estudiante nuevo) {
        servicioEstudiantes.actualizar(cedula, nuevo);
    }

    @GetMapping("/listar")
    public ArrayList<Estudiante> listar() {
        return servicioEstudiantes.listar();
    }
}