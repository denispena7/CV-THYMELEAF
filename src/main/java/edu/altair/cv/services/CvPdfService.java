package edu.altair.cv.services;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;

import org.springframework.stereotype.Service;
import org.thymeleaf.context.Context;
import org.thymeleaf.spring6.SpringTemplateEngine;

import com.openhtmltopdf.pdfboxout.PdfRendererBuilder;

import edu.altair.cv.dtos.responses.AptitudRespForm;
import edu.altair.cv.dtos.responses.ExperienciaRespForm;
import edu.altair.cv.dtos.responses.FormacionRespForm;
import edu.altair.cv.models.Usuario;

@Service
public class CvPdfService {

    private final SpringTemplateEngine templateEngine;

    public CvPdfService(SpringTemplateEngine templateEngine) {
        this.templateEngine = templateEngine;
    }

    public byte[] generarPdf(
            Usuario usuario,
            List<ExperienciaRespForm> experiencias,
            List<FormacionRespForm> formaciones,
            List<AptitudRespForm> aptitudes) throws IOException {

        // Preparar los datos para Thymeleaf
        Context context = new Context();

        context.setVariable("usuario", usuario);
        context.setVariable("experiencias", experiencias);
        context.setVariable("formaciones", formaciones);
        context.setVariable("aptitudes", aptitudes);

        // Generar el HTML
        String html = templateEngine.process("cv/pdf", context);

        // Convertir el HTML en PDF
        try (ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {

            PdfRendererBuilder builder = new PdfRendererBuilder();

            builder.useFastMode();
            builder.withHtmlContent(html, null);
            builder.toStream(outputStream);
            builder.run();

            return outputStream.toByteArray();
        }
    }
}