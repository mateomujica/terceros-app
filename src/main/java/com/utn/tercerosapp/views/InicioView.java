package com.utn.tercerosapp.views;

import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import jakarta.annotation.security.PermitAll;


@PermitAll
@Route(value = "", layout = MainLayout.class)
@PageTitle("| Inicio | ")
public class InicioView extends VerticalLayout {
    public InicioView() {

        setAlignItems(Alignment.CENTER);
        add(
                new H2("Bienvenido al Sistema de Gestión"),
                new Paragraph("Seleccioná una opción en el menú lateral para empezar a navegar")
        );
    }
}