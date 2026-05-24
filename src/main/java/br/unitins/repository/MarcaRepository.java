package br.unitins.repository;

import jakarta.enterprise.context.ApplicationScoped;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import br.unitins.model.Marca;

@ApplicationScoped
public class MarcaRepository implements PanacheRepository<Marca> {

}