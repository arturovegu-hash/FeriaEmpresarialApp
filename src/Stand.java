
import java.util.ArrayList;
import java.util.List;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Arturo_Velásquez_G
 */
public class Stand {
    private int numero;
    private String ubicacion;
    private String tamano;
    private Empresa empresaOcupante; // Asociación con la clase Empresa
    private List<Comentario> comentarios; // Lista de comentarios

    // Constructor, getters y setters
    // ...

    public void agregarComentario(Comentario comentario) {
        if (comentarios == null) {
            comentarios = new ArrayList<>();
        }
        comentarios.add(comentario);
    }
}
