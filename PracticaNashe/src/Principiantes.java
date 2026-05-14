import java.util.HashSet;

public class Principiantes extends Participantes{
private HashSet<Ingrediente> ingredientesProhibidos;

    @Override
    public void PrepararLugarTrabajo() {
        System.out.println("Ya guarde todos los elementos prohibidos y no voy a usar:  ");
        for (Ingrediente i1:ingredientesProhibidos){
            System.out.println(i1);
        }
    }
}
