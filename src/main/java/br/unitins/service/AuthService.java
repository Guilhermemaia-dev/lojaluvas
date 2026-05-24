package br.unitins.service;

import br.unitins.dto.AuthRequestDTO;
import br.unitins.dto.AuthResponseDTO;

public interface AuthService {

    /**
     * Autentica o usuario e retorna um token JWT em caso de sucesso.
     */
    AuthResponseDTO login(AuthRequestDTO dto);
}
