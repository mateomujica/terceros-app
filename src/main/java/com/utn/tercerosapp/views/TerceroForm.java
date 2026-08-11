package com.utn.tercerosapp.views;

import com.utn.tercerosapp.models.Tercero;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.NumberField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.BeanValidationBinder;
import com.vaadin.flow.data.binder.Binder;

public class TerceroForm extends FormLayout {


    TextField nombre = new TextField("Nombre / Razón Social");
    TextField cuitl = new TextField("CUIT");
    TextField telefonos = new TextField("Teléfono de Contacto");
    TextField direccion = new TextField("Dirección Comercial");
    TextField provincia = new TextField("Provincia");
    TextField localidad = new TextField("Localidad");

    ComboBox<String> sitiva = new ComboBox<>("Condición frente al IVA");

    NumberField saldoApertura = new NumberField("Saldo de Apertura ($)");
    ComboBox<String> tiposSaldo = new ComboBox<>("Tipo de Saldo");

    Button guardar = new Button("Guardar");
    Button eliminar = new Button("Eliminar");
    Button cancelar = new Button("Cancelar");

    Binder<Tercero> binder = new BeanValidationBinder<>(Tercero.class);

    public TerceroForm() {
        addClassName("tercero-form");

        sitiva.setItems("Responsable Inscrito", "Monotributista", "Exento", "Consumidor Final");
        tiposSaldo.setItems("ACREEDOR", "DEUDOR");

        binder.bindInstanceFields(this);

        configurarBotones();

        add(
                nombre, cuitl,
                telefonos, direccion,
                provincia, localidad,
                sitiva, saldoApertura, tiposSaldo,
                crearLayoutBotones()
        );
    }

    private void configurarBotones() {
        guardar.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        eliminar.addThemeVariants(ButtonVariant.LUMO_ERROR);
        cancelar.addThemeVariants(ButtonVariant.LUMO_TERTIARY);
    }

    private Component crearLayoutBotones() {
        return new HorizontalLayout(guardar, eliminar, cancelar);
    }

    public void setTercero(Tercero tercero) {
        binder.setBean(tercero);
    }
}
