
package com.utn.tercerosapp.views;

import com.utn.tercerosapp.models.Pago;
import com.utn.tercerosapp.models.Tercero;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.NumberField;
import com.vaadin.flow.data.binder.BeanValidationBinder;
import com.vaadin.flow.data.binder.Binder;
import java.util.List;

public class PagoForm extends HorizontalLayout {

    public ComboBox<Tercero> tercero = new ComboBox<>("Seleccionar Tercero");
    public DatePicker fechaPago = new DatePicker("Fecha del Pago");
    public NumberField montoPago = new NumberField("Monto ($)");
    public ComboBox<String> metodoPago = new ComboBox<>("Método de Pago");

    public Button btnGuardar = new Button("Guardar Pago");
    public Button btnEliminar = new Button("Eliminar");

    public Binder<Pago> binder = new BeanValidationBinder<>(Pago.class);

    public PagoForm(List<Tercero> terceros) {
        setAlignItems(Alignment.END);

        metodoPago.setItems("TRANSFERENCIA", "TARJETA", "CHEQUE", "EFECTIVO");
        tercero.setItems(terceros);
        tercero.setItemLabelGenerator(Tercero::getNombre);

        binder.bindInstanceFields(this);
        btnGuardar.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        btnEliminar.addThemeVariants(ButtonVariant.LUMO_ERROR);

        add(tercero, fechaPago, montoPago, metodoPago, btnGuardar, btnEliminar);
    }
}


