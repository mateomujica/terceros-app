package com.utn.tercerosapp.views;

import com.utn.tercerosapp.IServices.IFacultadService;
import com.utn.tercerosapp.models.Facultad;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.BeanValidationBinder;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import jakarta.annotation.security.PermitAll;

@PermitAll
@Route(value = "facultad", layout = MainLayout.class)
@PageTitle("| Datos de la Facultad |")
public class FacultadView extends VerticalLayout {

    private final ComboBox<Facultad> selector = new ComboBox<>("Seleccionar Facultad");
    private final TextField nombre = new TextField("Nombre");
    private final TextField cuit = new TextField("CUIT");
    private final IntegerField sucursal = new IntegerField("Sucursal");
    private final TextField direccion = new TextField("Direccion");
    private final TextField telefonos = new TextField("Telefono");
    private final TextField email = new TextField("Email");
    private final Checkbox defecto = new Checkbox("Facultad por defecto");
    private final Button btnGuardar = new Button("Guardar");

    private final BeanValidationBinder<Facultad> binder = new BeanValidationBinder<>(Facultad.class);
    private final IFacultadService facultadService;

    public FacultadView(IFacultadService facultadService) {
        this.facultadService = facultadService;

        selector.setItems(facultadService.obtenerTodos());
        selector.setItemLabelGenerator(Facultad::getNombre);
        selector.addValueChangeListener(e -> {
            if (e.getValue() != null) binder.setBean(e.getValue());
        });

        binder.forField(nombre).bind(Facultad::getNombre, Facultad::setNombre);
        binder.forField(cuit).bind(Facultad::getCuit, Facultad::setCuit);
        binder.forField(direccion).bind(Facultad::getDireccion, Facultad::setDireccion);
        binder.forField(telefonos).bind(Facultad::getTelefonos, Facultad::setTelefonos);
        binder.forField(email).bind(Facultad::getEmail, Facultad::setEmail);
        binder.forField(defecto).bind(Facultad::getDefecto, Facultad::setDefecto);


        binder.forField(sucursal)
                .withConverter(
                        val -> val == null ? null : val.shortValue(),
                        val -> val == null ? null : val.intValue(),
                        "Debes ingresar un número")
                .bind(Facultad::getSucursal, Facultad::setSucursal);

        FormLayout form = new FormLayout();
        form.add(nombre, cuit, sucursal, direccion, telefonos, email, defecto);

        add(selector, form, btnGuardar);

        btnGuardar.addClickListener(e -> {
            if (binder.getBean() != null) {
                facultadService.guardar(binder.getBean());
                selector.setItems(facultadService.obtenerTodos());
            }
        });
    }
}
