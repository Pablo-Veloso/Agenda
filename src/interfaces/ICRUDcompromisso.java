package interfaces;

import entidades.Compromisso;
import java.util.List;

public interface ICRUDcompromisso {
    public Compromisso inserir(Compromisso comp);
    public List<Compromisso> consultar();
}