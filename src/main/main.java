package main;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import entidades.Comentarios;
import entidades.Postagens;

public class main {
    public static void main(String[] args) throws ParseException{
        SimpleDateFormat sdf=new SimpleDateFormat("DD/MM/YYYY HH:mm:ss");
        Date momento1=sdf.parse("29/03/2023 07:15:37");
        Postagens postagem1 = new Postagens("Bom dia!", momento1, 12, "Boa prova para todos!");
        postagem1.addComentario(new Comentarios("Vamos nos dar bem!"));
        postagem1.addComentario(new Comentarios("Boa sorte para todos!"));
        Date momento2=sdf.parse("29/03/2023 08:10:21");
        Postagens postagem2 = new Postagens("Viagem para paris", momento2, 25, "Estou adorando este país!");
        postagem2.addComentario(new Comentarios("Tenha uma boa viagem!"));
        postagem2.addComentario(new Comentarios("Uau, isso é incrivel!"));
        
        System.out.println(postagem1);
        System.out.println("");
        System.out.println(postagem2);
    }
}
