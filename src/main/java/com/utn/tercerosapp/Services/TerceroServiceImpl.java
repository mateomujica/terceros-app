package com.utn.tercerosapp.Services;

import com.utn.tercerosapp.IServices.ITerceroService;
import com.utn.tercerosapp.models.Tercero;
import com.utn.tercerosapp.repository.TerceroRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TerceroServiceImpl implements ITerceroService {

    private final TerceroRepository repository;

    public TerceroServiceImpl(TerceroRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Tercero> obtenerTodos() {
        return repository.findAll();
    }

    @Override
    public Optional<Tercero> buscarPorId(Integer id) {
        return repository.findById(id);
    }


    @Override
    public void guardar(Tercero tercero) {
        if (tercero.getNombre()==null || tercero.getNombre().trim().isEmpty()) {
            throw new IllegalArgumentException("el nombre del proveedor es obligatorio.");
        }

        if (tercero.getCuitl() == null || tercero.getCuitl().trim().isEmpty()) {
        throw new IllegalArgumentException("El CUIT/CUIL no puede estar vacío.");
        }

        repository.save(tercero);
    }

    @Override
    public void eliminar(Integer id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
        }
    }
}
