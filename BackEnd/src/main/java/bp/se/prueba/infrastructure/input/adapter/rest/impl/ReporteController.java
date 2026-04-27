package bp.se.prueba.infrastructure.input.adapter.rest.impl;

import bp.se.prueba.application.port.input.ReporteInputPort;
import bp.se.prueba.domain.models.ReporteDataDto;
import bp.se.prueba.domain.models.ReporteResponseDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("reportes")
public class ReporteController {

    private final ReporteInputPort reporteInputPort;

    @GetMapping("/{identificacion}")
    public ResponseEntity<ReporteResponseDto> getReporteByCliente(
            @PathVariable("identificacion") String identificacion,
            @RequestParam("startDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam("endDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return ResponseEntity.ok(reporteInputPort.generateMovimientosReporte(
                identificacion, startDate, endDate));
    }

    @GetMapping("/{identificacion}/data")
    public ResponseEntity<ReporteDataDto> getReporteDataByCliente(
            @PathVariable("identificacion") String identificacion,
            @RequestParam("startDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam("endDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return ResponseEntity.ok(reporteInputPort.findMovimientosReporteData(
                identificacion, startDate, endDate));
    }
}