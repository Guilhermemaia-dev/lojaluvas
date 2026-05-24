package br.unitins.service;

import java.util.List;

import br.unitins.dto.LuvaRequestDTO;
import br.unitins.mapper.LuvaMapper;
import br.unitins.model.CorLuva;
import br.unitins.model.Luva;
import br.unitins.model.Marca;
import br.unitins.model.Material;
import br.unitins.model.Modalidade;
import br.unitins.repository.LuvaRepository;


import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class LuvaServiceImpl implements LuvaService {

    @Inject
    LuvaRepository repository;

    @Inject
    MarcaService marcaService;

    @Inject
    MaterialService materialService;

    @Override
    public List<Luva> findAll() {
        return repository.findAll().list();
    }

    @Override
    public Luva findById(Long id) {
        return repository.findById(id);
    }

    @Override
    public List<Luva> findByMarca(String marca) {
        return repository.findByMarca(marca).list();

    }

    @Override
    public List<Luva> findByTamanho(String tamanho) {
        return repository.findByTamanho(tamanho).list();
    }

    @Override
    public List<Luva> findByModalidade(String modalidade) {
        return repository.findByModalidade(modalidade).list();
    }
    @Override
    public List<Luva> findByCorLuva(String corLuva) {
        return repository.findByCorLuva(corLuva).list();
    }

    @Override
    @Transactional
    public Luva create(LuvaRequestDTO request) {
        Luva luva = LuvaMapper.toEntity(request);

        if (request.marcaId() != null) {
            Marca marca = marcaService.findById(request.marcaId());
            luva.setMarca(marca);
        }

        if (request.materialId() != null) {
            Material material = materialService.findById(request.materialId());
            luva.setMaterial(material);
        }

        repository.persist(luva);
        return luva;
    }

    @Override
    @Transactional
    public void update(Long id, LuvaRequestDTO luva) {
        Luva luvaUpdate = findById(id);

        if (luvaUpdate == null) {
            throw new RuntimeException("Luva não encontrada");
        }

        if (luva.marcaId() != null) {
            luvaUpdate.setMarca(marcaService.findById(luva.marcaId()));
        }

        if (luva.materialId() != null) {
            luvaUpdate.setMaterial(materialService.findById(luva.materialId()));
        }

        if (luva.modalidade() != null) {
            luvaUpdate.setModalidade(Modalidade.valueOf(luva.modalidade().toUpperCase()));
        }

        if (luva.corLuva() != null) {
            luvaUpdate.setCorLuva(CorLuva.valueOf(luva.corLuva().toUpperCase()));
        }

        luvaUpdate.setTamanho(luva.tamanho());
        luvaUpdate.setTipo(luva.tipo());

        repository.persist(luvaUpdate);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        repository.deleteById(id);
    }

   


}
