package tn.esprit.autoloc.service;

import tn.esprit.autoloc.dto.request.AgenceRequestDTO;
import tn.esprit.autoloc.dto.response.AgenceResponseDTO;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public interface IAgenceService {

    AgenceResponseDTO create(AgenceRequestDTO dto);

    AgenceResponseDTO findById(Long id);

    List<AgenceResponseDTO> findAll();

    AgenceResponseDTO update(Long id, AgenceRequestDTO dto);

    void deleteById(Long id);

    List<AgenceResponseDTO> findByContratMontantTotalGreaterThan(BigDecimal montant);

    List<Map<String, Object>> getChiffreAffairesParAgence();
}
