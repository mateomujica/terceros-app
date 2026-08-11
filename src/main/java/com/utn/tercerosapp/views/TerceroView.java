package com.utn.tercerosapp.views;

import com.utn.tercerosapp.models.Tercero;
import com.utn.tercerosapp.IServices.ITerceroService;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.value.ValueChangeMode;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import jakarta.annotation.security.PermitAll;

@PermitAll
@Route(value = "terceros", layout = MainLayout.class)
@PageTitle("| Proveedores |")
public class TerceroView extends VerticalLayout {

    private final Grid<Tercero> grid = new Grid<>(Tercero.class, false);
    private final TextField filtroTexto = new TextField();
    private final ITerceroService terceroService;

    private final TerceroForm formulario;

    public TerceroView(ITerceroService terceroService) {
        this.terceroService = terceroService;

        setSizeFull();
        H2 titulo = new H2("Gestión de Proveedores");

        configurarGrid();

        formulario = new TerceroForm();
        formulario.setWidth("25em");

        formulario.cancelar.addClickListener(e -> cerrarFormulario());
        formulario.guardar.addClickListener(e -> guardarTercero());
        formulario.eliminar.addClickListener(e -> eliminarTercero());

        HorizontalLayout contenidoPrincipal = new HorizontalLayout(grid, formulario);
        contenidoPrincipal.setFlexGrow(2, grid);
        contenidoPrincipal.setFlexGrow(1, formulario);
        contenidoPrincipal.setSizeFull();

        add(titulo, crearBarraHerramientas(), contenidoPrincipal);

        actualizarLista();
        cerrarFormulario();
    }

    private void configurarGrid() {
        grid.addColumn(Tercero::getNombre).setHeader("Nombre / Razón Social").setSortable(true);
        grid.addColumn(Tercero::getCuitl).setHeader("CUIT");
        grid.addColumn(Tercero::getTelefonos).setHeader("Teléfono");
        grid.addColumn(Tercero::getDireccion).setHeader("Dirección");
        grid.addColumn(Tercero::getSitiva).setHeader("Condición IVA");
        grid.addColumn(Tercero::getSaldoApertura).setHeader("Saldo ($)");
        grid.setSizeFull();

        grid.asSingleSelect().addValueChangeListener(evento -> editarTercero(evento.getValue()));
    }

    private HorizontalLayout crearBarraHerramientas() {
        filtroTexto.setPlaceholder("Buscar por nombre...");
        filtroTexto.setClearButtonVisible(true);
        filtroTexto.setPrefixComponent(VaadinIcon.SEARCH.create());
        filtroTexto.setValueChangeMode(ValueChangeMode.LAZY);
        filtroTexto.addValueChangeListener(e -> actualizarLista());

        Button botonAgregar = new Button("Nuevo Proveedor", VaadinIcon.PLUS.create());
        botonAgregar.addClickListener(click -> agregarTercero());

        return new HorizontalLayout(filtroTexto, botonAgregar);
    }

    private void actualizarLista() {
        String valorFiltro = filtroTexto.getValue();
        if (valorFiltro == null || valorFiltro.isEmpty()) {
            grid.setItems(terceroService.obtenerTodos());
        } else {
            grid.setItems(terceroService.obtenerTodos().stream()
                    .filter(t -> t.getNombre().toLowerCase().contains(valorFiltro.toLowerCase()))
                    .toList());
        }
    }

    private void editarTercero(Tercero tercero) {
        if (tercero == null) {
            cerrarFormulario();
        } else {
            formulario.setTercero(tercero);
            formulario.setVisible(true);
            formulario.eliminar.setVisible(true);
        }
    }

    private void agregarTercero() {
        grid.asSingleSelect().clear();
        formulario.setTercero(new Tercero());
        formulario.setVisible(true);
        formulario.eliminar.setVisible(false);
    }

    private void cerrarFormulario() {
        formulario.setTercero(null);
        formulario.setVisible(false);
    }

    private void guardarTercero() {
        Tercero tercero = formulario.binder.getBean();
        if (tercero != null) {

            terceroService.guardar(tercero);
            actualizarLista();
            cerrarFormulario();
        }
    }

    private void eliminarTercero() {
        Tercero tercero = formulario.binder.getBean();

        System.out.println("Intentando eliminar: " + (tercero != null ? tercero.getNombre() : "NULL"));
        System.out.println("ID del tercero: " + (tercero != null ? tercero.getIdTercero() : "NO ID"));

        if (tercero != null && tercero.getIdTercero() != null) {
            terceroService.eliminar(tercero.getIdTercero());
            actualizarLista();
            cerrarFormulario();
        } else {
            System.out.println("ERROR: No se puede eliminar, el objeto es nulo o no tiene ID.");
        }
    }
}