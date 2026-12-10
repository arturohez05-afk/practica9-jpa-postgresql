package ito.app;

import ito.controller.InvestigadoresJpaController;
import ito.controller.ProyectosJpaController;
import ito.pojos.Investigadores;
import ito.pojos.Proyectos;
import java.util.List;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class App {

    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("DemoPU");
        ProyectosJpaController proyectoCtrl = new ProyectosJpaController(emf);
        InvestigadoresJpaController invCtrl = new InvestigadoresJpaController(emf);

        try {
            Investigadores director = invCtrl.findInvestigadores(1);
            if (director == null) {
                System.out.println("No existe investigador con ID 1. Crea uno primero.");
                return;
            }

            // 1. CREAR (Create)
            Proyectos nuevo = new Proyectos();
            nuevo.setNombre("Sistema de Gestion ITO");
            nuevo.setEstado("Activo");
            nuevo.setIdDirector(director);
            proyectoCtrl.create(nuevo);
            System.out.println("[1. CREAR] ID: " + nuevo.getIdProyecto()
                    + " | Nombre: " + nuevo.getNombre()
                    + " | Estado: " + nuevo.getEstado());

            // 2. CONSULTAR (Read)
            List<Proyectos> lista = proyectoCtrl.findProyectosEntities();
            System.out.println("[2. CONSULTAR] Total de proyectos: " + lista.size());
            for (Proyectos p : lista) {
                System.out.println("   - ID: " + p.getIdProyecto()
                        + " | Nombre: " + p.getNombre()
                        + " | Estado: " + p.getEstado());
            }

            // 3. ACTUALIZAR (Update)
            nuevo.setNombre("Sistema de Gestion ITO v2");
            nuevo.setEstado("En revision");
            proyectoCtrl.edit(nuevo);
            Proyectos consultado = proyectoCtrl.findProyectos(nuevo.getIdProyecto());
            System.out.println("[3. ACTUALIZAR] ID: " + consultado.getIdProyecto()
                    + " | Nombre: " + consultado.getNombre()
                    + " | Estado: " + consultado.getEstado());

            // 4. ELIMINAR (Delete) - Comenta este bloque si quieres dejar el registro en la BD
            Integer idCreado = nuevo.getIdProyecto();
            proyectoCtrl.destroy(idCreado);
            System.out.println("[4. ELIMINAR] Proyecto eliminado con ID: " + idCreado);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (emf != null && emf.isOpen()) {
                emf.close();
            }
        }
    }
}