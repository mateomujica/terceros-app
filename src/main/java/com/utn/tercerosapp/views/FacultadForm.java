package com.utn.tercerosapp.views;

import com.utn.tercerosapp.models.Facultad;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.BeanValidationBinder;
import com.vaadin.flow.data.binder.Binder;

public class FacultadForm extends FormLayout {
    TextField nombre = new TextField("Nombre de la Facultad");
    TextField ubicacion = new TextField("Ubicación");

    public Button btnGuardar = new Button("Guardar");
    public Button btnEliminar = new Button("Eliminar");
    public Button btnCancelar = new Button("Cancelar");

    public Binder<Facultad> binder = new BeanValidationBinder<>(Facultad.class);

    public FacultadForm() {
        binder.bindInstanceFields(this);
        btnGuardar.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        btnEliminar.addThemeVariants(ButtonVariant.LUMO_ERROR);

        add(nombre, ubicacion, new HorizontalLayout(btnGuardar, btnEliminar, btnCancelar));
    }
}