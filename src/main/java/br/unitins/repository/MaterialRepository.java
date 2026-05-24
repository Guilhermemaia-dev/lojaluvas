package br.unitins.repository;

import jakarta.enterprise.context.ApplicationScoped;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import br.unitins.model.Material;
@ApplicationScoped //public class MaterialRepository implements PanacheRepository<Material> {
public class MaterialRepository implements PanacheRepository<Material> {
    
}
