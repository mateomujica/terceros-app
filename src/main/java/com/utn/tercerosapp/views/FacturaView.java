package com.utn.tercerosapp.views;

import com.utn.tercerosapp.IServices.IFacturaService;
import com.utn.tercerosapp.IServices.ITerceroService;
import com.utn.tercerosapp.models.Factura;
import com.utn.tercerosapp.models.FacturaItem;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.value.ValueChangeMode;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import jakarta.annotation.security.PermitAll;

@PermitAll
@Route(value = "facturas", layout = MainLayout.class)
@PageTitle("| Facturas |")
public class FacturaView extends VerticalLayout {

    private final Grid<Factura> grid = new Grid<>(Factura.class, false);
    private final TextField filtroTexto = new TextField();
    private final IFacturaService facturaService;
    private final FacturaForm formulario;

    public FacturaView(IFacturaService facturaService, ITerceroService terceroService) {
        this.facturaService = facturaService;
        setSizeFull();

        grid.addColumn(Factura::getNumero).setHeader("Número");
        grid.addColumn(f -> f.getTercero() != null ? f.getTercero().getNombre() : "N/A").setHeader("Proveedor");
        grid.addColumn(Factura::getFechaFactura).setHeader("Fecha");
        grid.setSizeFull();

        formulario = new FacturaForm(terceroService.obtenerTodos());
        formulario.setVisible(false);

        filtroTexto.setPlaceholder("Buscar por número...");
        filtroTexto.setValueChangeMode(ValueChangeMode.LAZY);
        filtroTexto.addValueChangeListener(e -> actualizarLista());

        formulario.guardar.addClickListener(e -> {
            Factura f = formulario.binder.getBean();
            FacturaItem item = formulario.getFacturaItem(); // <-- Extraemos el ítem desde el form
            if (f != null && item != null) {
                facturaService.guardarFacturaConItem(f, item); // <-- Pasamos ambos parámetros
                actualizarLista();
                formulario.setVisible(false);
            }
        });

        formulario.eliminar.addClickListener(e -> {
            Factura f = formulario.binder.getBean();
            if (f != null && f.getIdFactura() != null) {
                facturaService.eliminar(f.getIdFactura());
                actualizarLista();
                formulario.setVisible(false);
            }
        });

        formulario.cancelar.addClickListener(e -> formulario.setVisible(false));

        Button btnNuevo = new Button("Nueva Factura", VaadinIcon.PLUS.create());
        btnNuevo.addClickListener(e -> {
            formulario.setFactura(new Factura());
            formulario.setVisible(true);
        });

        grid.asSingleSelect().addValueChangeListener(e -> {
            if (e.getValue() != null) {
                formulario.setFactura(e.getValue());
                formulario.setVisible(true);
            }
        });

        add(new HorizontalLayout(filtroTexto, btnNuevo), new HorizontalLayout(grid, formulario));
        actualizarLista();
    }


    private void actualizarLista() {
        grid.setItems(facturaService.obtenerTodas());
    }
}
