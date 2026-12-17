package Vista;

import Controlador.ControladorNotas;
import DAO.OrdenamientoDAO;

public class Principal {
    public static void main(String[] args) {
        OrdenamientoDAO dao = new OrdenamientoDAO();
        ControladorNotas controlador = new ControladorNotas(dao);
        MenuOpciones menu = new MenuOpciones(controlador);
        menu.mostrarMenu();
    }
}
