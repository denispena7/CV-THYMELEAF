package edu.altair.cv.dtos;

import java.util.ArrayList;
import java.util.List;

import edu.altair.cv.dtos.requests.AptitudForm;
import edu.altair.cv.dtos.requests.ExperienciaForm;
import edu.altair.cv.dtos.requests.FormacionForm;
import edu.altair.cv.dtos.requests.UsuarioForm;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CvForm
{
    private UsuarioForm usuario = new UsuarioForm();
    
    private String perfilPRofesional;
    private String descripcion;

    private List<ExperienciaForm> experiencias = new ArrayList<>();

    private List<FormacionForm> formaciones = new ArrayList<>();

    private List<AptitudForm> aptitudes = new ArrayList<>();
}
