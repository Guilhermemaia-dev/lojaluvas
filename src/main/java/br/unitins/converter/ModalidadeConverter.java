package br.unitins.converter;
import br.unitins.model.Modalidade;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class ModalidadeConverter implements AttributeConverter<Modalidade, Long> {

    @Override
    public Long convertToDatabaseColumn(Modalidade modalidade) {
        return modalidade == null ? null : modalidade.getId();
    }

    @Override
    public Modalidade convertToEntityAttribute(Long id) {
        return Modalidade.valueOf(id);

    }



    
}
