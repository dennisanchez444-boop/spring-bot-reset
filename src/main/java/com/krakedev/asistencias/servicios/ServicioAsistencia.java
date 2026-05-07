package com.krakedev.asistencias.servicios;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;

import org.springframework.stereotype.Service;

import com.krakedev.asistencias.dto.Asistencia;
import com.krakedev.asistencias.dto.Estudiante;
import com.krakedev.asistencias.dto.RegistroAsistencia;

@Service
public class ServicioAsistencia {

    private ArrayList<RegistroAsistencia> registros = new ArrayList<>();

    private final ServicioEstudiantes servicioEstudiantes;

    public ServicioAsistencia(ServicioEstudiantes servicioEstudiantes) {
        this.servicioEstudiantes = servicioEstudiantes;
    }

    public RegistroAsistencia registrarAsistencia(String cedula) {

        Estudiante est = servicioEstudiantes.buscarPorCedula(cedula);

        if (est == null) {
            return null;
        }

        Asistencia asistencia = new Asistencia(
                LocalDate.now(),
                LocalDateTime.now(),
                "P"
        );

        // ✔ AQUÍ ESTÁ LA CORRECCIÓN IMPORTANTE
        RegistroAsistencia registro = new RegistroAsistencia(est, asistencia);

        registros.add(registro);

        return registro;
    }

    public ArrayList<Asistencia> consultarAsistencia(String cedula) {

        ArrayList<Asistencia> resultado = new ArrayList<>();

        for (RegistroAsistencia r : registros) {
            if (r.getEstudiante().getCedula().equals(cedula)) {
                resultado.add(r.getAsistencia());
            }
        }

        return resultado;
    }

    public ArrayList<RegistroAsistencia> listarRegistros() {
        return registros;
    }
}