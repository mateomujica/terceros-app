package com.utn.tercerosapp.views;

import com.utn.tercerosapp.models.Factura;
import com.utn.tercerosapp.models.FacturaItem;
import com.utn.tercerosapp.models.Tercero;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.textfield.NumberField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.BeanValidationBinder;
import com.vaadin.flow.data.binder.Binder;
import java.util.List;

public class FacturaForm extends FormLayout {
    TextField numero = new TextField("Número");
    DatePicker fechaFactura = new DatePicker("Fecha");
    ComboBox<Tercero> tercero = new ComboBox<>("Proveedor");

    TextField detalle = new TextField("Detalle del Ítem");
    NumberField monto = new NumberField("Monto");
    NumberField cantidad = new NumberField("Cantidad");

    Button guardar = new Button("Guardar");
    Button eliminar = new Button("Eliminar");
    Button cancelar = new Button("Cancelar");

    Binder<Factura> binder = new BeanValidationBinder<>(Factura.class);

    public FacturaForm(List<Tercero> terceros) {
        tercero.setItems(terceros);
        tercero.setItemLabelGenerator(Tercero::getNombre);

        binder.bindInstanceFields(this);

        add(numero, fechaFactura, tercero, detalle, monto, cantidad, guardar, eliminar, cancelar);
    }

    public FacturaItem getFacturaItem() {
        FacturaItem item = new FacturaItem();
        item.setDetalle(detalle.getValue());
        item.setMonto(monto.getValue());
        item.setCantidad(cantidad.getValue());
        return item;
    }

    public void setFactura(Factura factura) {
        binder.setBean(factura);
    }

}