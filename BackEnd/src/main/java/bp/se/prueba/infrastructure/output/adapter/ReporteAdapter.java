package bp.se.prueba.infrastructure.output.adapter;

import bp.se.prueba.application.port.output.ReporteOutputPort;
import bp.se.prueba.infrastructure.output.adapter.repository.MovimientoRepository;
import bp.se.prueba.infrastructure.output.adapter.repository.entity.ClienteEntity;
import bp.se.prueba.infrastructure.output.adapter.repository.entity.CuentaEntity;
import bp.se.prueba.infrastructure.output.adapter.repository.entity.MovimientoEntity;
import com.lowagie.text.Chunk;
import com.lowagie.text.Document;
import com.lowagie.text.DocumentException;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@Slf4j
@Component
@RequiredArgsConstructor
public class ReporteAdapter implements ReporteOutputPort {

    private static final DateTimeFormatter MOVIMIENTO_DATE_FORMAT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private final MovimientoRepository movimientoRepository;

    @Override
    public List<MovimientoEntity> findMovimientosByClienteAndDateRange(
            String identificacion, LocalDate startDate, LocalDate endDate) {
        LocalDateTime start = startDate.atStartOfDay();
        LocalDateTime end = endDate.plusDays(1).atStartOfDay();
        return movimientoRepository.findByClienteIdentificacionBetween(identificacion, start, end);
    }

    @Override
    public byte[] generateMovimientosPdf(
            ClienteEntity cliente,
            List<MovimientoEntity> movimientos,
            LocalDate startDate,
            LocalDate endDate) {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        Document document = new Document(PageSize.A4);
        try {
            PdfWriter.getInstance(document, baos);
            document.open();

            Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16);
            Font headerFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 11);
            Font sectionFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12);
            Font normalFont = FontFactory.getFont(FontFactory.HELVETICA, 11);

            Paragraph title = new Paragraph("Reporte de Movimientos", titleFont);
            title.setAlignment(Element.ALIGN_CENTER);
            title.setSpacingAfter(12f);
            document.add(title);

            document.add(infoLine("Nombre: ", cliente.getPersona().getNombre(), headerFont, normalFont));
            document.add(infoLine("Identificación: ", cliente.getPersona().getIdentificacion(), headerFont, normalFont));
            document.add(infoLine("Rango: ", startDate + " a " + endDate, headerFont, normalFont));
            document.add(Chunk.NEWLINE);

            Map<UUID, List<MovimientoEntity>> grouped = movimientos.stream()
                    .collect(Collectors.groupingBy(
                            m -> m.getCuenta().getId_cuenta(),
                            LinkedHashMap::new,
                            Collectors.toList()));

            if (grouped.isEmpty()) {
                document.add(new Paragraph("Sin movimientos en el rango seleccionado.", normalFont));
            } else {
                for (List<MovimientoEntity> group : grouped.values()) {
                    CuentaEntity cuenta = group.get(0).getCuenta();

                    Paragraph cuentaHeader = new Paragraph(
                            "Cuenta " + cuenta.getNumero_cuenta() + " — " + cuenta.getTipo_cuenta(),
                            sectionFont);
                    cuentaHeader.setSpacingBefore(10f);
                    cuentaHeader.setSpacingAfter(4f);
                    document.add(cuentaHeader);

                    document.add(buildMovimientosTable(group, headerFont, normalFont));
                }
            }

            document.close();
        } catch (DocumentException e) {
            throw new IllegalStateException("Error generating PDF report", e);
        }
        return baos.toByteArray();
    }

    private Paragraph infoLine(String label, String value, Font labelFont, Font valueFont) {
        Paragraph p = new Paragraph();
        p.add(new Chunk(label, labelFont));
        p.add(new Chunk(value == null ? "" : value, valueFont));
        return p;
    }

    private PdfPTable buildMovimientosTable(List<MovimientoEntity> movimientos, Font headerFont, Font normalFont)
            throws DocumentException {
        PdfPTable table = new PdfPTable(4);
        table.setWidthPercentage(100);
        table.setWidths(new float[]{3, 2, 2, 2});

        addHeaderCell(table, "Fecha", headerFont);
        addHeaderCell(table, "Tipo", headerFont);
        addHeaderCell(table, "Valor", headerFont);
        addHeaderCell(table, "Saldo", headerFont);

        for (MovimientoEntity m : movimientos) {
            addBodyCell(table, m.getCreatedDate().format(MOVIMIENTO_DATE_FORMAT), normalFont);
            addBodyCell(table, m.getTipo_movimiento(), normalFont);
            addBodyCell(table, String.format("%.2f", m.getValor()), normalFont);
            addBodyCell(table, String.format("%.2f", m.getSaldo()), normalFont);
        }
        return table;
    }

    private void addHeaderCell(PdfPTable table, String text, Font font) {
        PdfPCell cell = new PdfPCell(new Phrase(text, font));
        cell.setBackgroundColor(new Color(220, 220, 220));
        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        cell.setPadding(5f);
        table.addCell(cell);
    }

    private void addBodyCell(PdfPTable table, String text, Font font) {
        PdfPCell cell = new PdfPCell(new Phrase(text, font));
        cell.setPadding(4f);
        table.addCell(cell);
    }
}