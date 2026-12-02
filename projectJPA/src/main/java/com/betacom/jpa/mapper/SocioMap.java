package com.betacom.jpa.mapper;

import java.util.List;

import com.betacom.jpa.dto.output.SocioDTO;
import com.betacom.jpa.models.Socio;

public class SocioMap {

	public static SocioDTO buildSocioDTO(Socio s) {
		return SocioDTO.builder()
				.id(s.getId())
				.cognome(s.getCognome())
				.nome(s.getNome())
				.codiceFiscale(s.getCodiceFiscale())
				.email(s.getEmail())
				.certificato(s.getCertificato() == null ? null
	                    : CertificatoMap.buildCertificatoDTO(s.getCertificato()))
				.abbonamento(AbbonamentoMap.buildAbbonamentoDTO(s.getAbbonamento()))
				.build();				
	}
	
	public static List<SocioDTO> buildSocioDTO(List<Socio> lS) {
		return lS.stream()
				.map(s -> buildSocioDTO(s))
				.toList();
	}
}
