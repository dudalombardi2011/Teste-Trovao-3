package entidades;

import java.util.ArrayList;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Postagens {
    private String titulo;
    private String conteudo;
    private Integer curtidas;
    private Date momento;
    private ArrayList<Comentarios>Comentarios = new ArrayList<>();
    SimpleDateFormat sdf=new SimpleDateFormat("DD/MM/YYYY HH:mm:ss");

    public Postagens(String titulo, Date momento, Integer curtidas, String conteudo){
        this.titulo=titulo;
        this.conteudo=conteudo;
        this.curtidas=curtidas;
        this.momento=momento;
    }


    public String getTitulo() {
        return titulo;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    public String getConteudo() {
        return conteudo;
    }
    public void setConteudo(String conteudo) {
        this.conteudo = conteudo;
    }
    public Integer getCurtidas() {
        return curtidas;
    }
    public void setCurtidas(Integer curtidas) {
        this.curtidas = curtidas;
    }

    public void addComentario(Comentarios comentario){
        Comentarios.add(comentario);
    }

    @Override
    public String toString() {
        String texto = "Titulo - " + titulo +
            "\nData - " + sdf.format(momento) +
            "\nCurtidas: " + curtidas +
            "\nConteudo: " + conteudo +
            "\nComentarios:\n";

    for (Comentarios obj : Comentarios) {
        texto += obj.getComentario() + "\n";
    }

    return texto;
}

}
