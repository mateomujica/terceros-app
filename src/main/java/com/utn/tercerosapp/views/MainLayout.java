package com.utn.tercerosapp.views;

import com.vaadin.flow.component.applayout.AppLayout;
import com.vaadin.flow.component.applayout.DrawerToggle;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.RouterLink;
import com.vaadin.flow.spring.security.AuthenticationContext;
import jakarta.annotation.security.PermitAll;

@PermitAll
public class MainLayout extends AppLayout {

    public MainLayout(AuthenticationContext authenticationContext) {

        H1 logo = new H1("TP PROG 3 - Gestión");
        logo.getStyle().set("font-size", "var(--lumo-font-size-l)");
        logo.getStyle().set("margin", "0");

        Button logoutBtn = new Button("Cerrar Sesión", click -> authenticationContext.logout());
        logoutBtn.getStyle().set("margin-left", "auto");

        HorizontalLayout header = new HorizontalLayout(new DrawerToggle(), logo, logoutBtn);
        header.setDefaultVerticalComponentAlignment(FlexComponent.Alignment.CENTER);
        header.setWidthFull();
        header.getStyle().set("padding", "0 var(--lumo-space-m)");

        addToNavbar(header);

        VerticalLayout menuLateral = new VerticalLayout();

        RouterLink linkInicio = new RouterLink("Inicio", InicioView.class);
        RouterLink linkTerceros = new RouterLink("Proveedores (Terceros)", TerceroView.class);
        RouterLink linkFacturas = new RouterLink("Facturas", FacturaView.class);
        RouterLink linkPagos = new RouterLink("Pagos", PagoView.class);
        RouterLink linkFacultad = new RouterLink("Facultad", FacultadView.class);

        menuLateral.add(linkInicio, linkTerceros);
        menuLateral.add(linkInicio, linkTerceros, linkFacturas);
        menuLateral.add(linkPagos);
        menuLateral.add(linkFacultad);
        addToDrawer(menuLateral);
    }
}