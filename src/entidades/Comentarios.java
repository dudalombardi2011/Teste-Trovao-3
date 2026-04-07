package entidades;

public class Comentarios {
    private String comentario;

    public String getComentario() {
        return comentario;
    }

    public void setComentario(String comentario) {
        this.comentario = comentario;
    }

    public Comentarios(String comentario){
        this.comentario=comentario;
    }

    @Override
    public String toString() {
    return "Comentario{" +
           "comentario='" + comentario + '\'' +
           '}';
    }

}
