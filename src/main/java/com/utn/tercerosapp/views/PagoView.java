package com.utn.tercerosapp.views;

import com.utn.tercerosapp.IServices.IPagoService;
import com.utn.tercerosapp.IServices.ITerceroService;
import com.utn.tercerosapp.models.Pago;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import jakarta.annotation.security.PermitAll;

@PermitAll
@Route(value = "pagos", layout = MainLayout.class)
@PageTitle("| Pagos |")
public class PagoView extends VerticalLayout {

    private final Grid<Pago> grid = new Grid<>(Pago.class, false);
    private final IPagoService pagoService;
    private final PagoForm formulario;

    public PagoView(IPagoService pagoService, ITerceroService terceroService) {
        this.pagoService = pagoService;
        setSizeFull();

        formulario = new PagoForm(terceroService.obtenerTodos());

        grid.removeAllColumns();
        grid.addColumn(Pago::getFechaPago).setHeader("Fecha").setSortable(true);
        grid.addColumn(p -> String.format("%.2f", p.getMontoPago())).setHeader("Monto ($)").setSortable(true);
        grid.addColumn(p -> p.getTercero() != null ? p.getTercero().getNombre() : "N/A").setHeader("Proveedor");
        grid.addColumn(Pago::getModoPago).setHeader("Método de Pago");
        grid.setSizeFull();

        formulario.btnGuardar.addClickListener(e -> {
            Pago p = formulario.binder.getBean();
            if (p != null) {
                pagoService.guardarPago(p);
                actualizarLista();
                formulario.binder.setBean(new Pago());
            }
        });

        formulario.btnEliminar.addClickListener(e -> {
            Pago p = formulario.binder.getBean();
            if (p != null && p.getIdPagos() != null) {
                pagoService.eliminar(p.getIdPagos());
                actualizarLista();
                formulario.binder.setBean(new Pago());
            }
        });

        grid.asSingleSelect().addValueChangeListener(e -> {
            if (e.getValue() != null) formulario.binder.setBean(e.getValue());
        });

        add(formulario, grid);
        actualizarLista();
    }

    private void actualizarLista() {
        grid.setItems(pagoService.obtenerTodos());
    }
}