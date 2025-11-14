package com.empresa.Dto;

public class PruebaDto {
    private Long IdPregunta;
    private String Pregunta;
    private Long IdRespuesta;
    private String Respuesta;
    private Boolean Correcta;

    public Long getIdPregunta() {
        return IdPregunta;
    }

    public void setIdPregunta(Long idPregunta) {
        IdPregunta = idPregunta;
    }

    public String getPregunta() {
        return Pregunta;
    }

    public void setPregunta(String pregunta) {
        Pregunta = pregunta;
    }

    public Long getIdRespuesta() {
        return IdRespuesta;
    }

    public void setIdRespuesta(Long idRespuesta) {
        IdRespuesta = idRespuesta;
    }

    public String getRespuesta() {
        return Respuesta;
    }

    public void setRespuesta(String respuesta) {
        Respuesta = respuesta;
    }

    public Boolean getCorrecta() {
        return Correcta;
    }

    public void setCorrecta(Boolean correcta) {
        Correcta = correcta;
    }

    public PruebaDto() {
    }

    public PruebaDto(Long idPregunta, String pregunta, Long idRespuesta, String respuesta, Boolean correcta) {
        IdPregunta = idPregunta;
        Pregunta = pregunta;
        IdRespuesta = idRespuesta;
        Respuesta = respuesta;
        Correcta = correcta;
    }
}