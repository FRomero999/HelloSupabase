package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

        SessionFactoryProvider.getSessionFactory().inTransaction( (session) -> {
            Equipo equipo = new Equipo();
            equipo.setNombre("Equipo Supabase");
            equipo.setCategoria("Supabase");
            equipo.setDisponible(false);
            session.persist(equipo);
        });

        SessionFactoryProvider.getSessionFactory().inSession( (session) -> {
            session.createQuery("from Equipo", Equipo.class)
                    .list()
                    .forEach(System.out::println);
        });

    }
}
