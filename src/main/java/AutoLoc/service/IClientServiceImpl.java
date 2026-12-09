package AutoLoc.service;

import AutoLoc.domain.Client;
import AutoLoc.dto.ClientRequestDto;
import AutoLoc.dto.ClientResponseDto;
import AutoLoc.mapper.ClientMapper;
import AutoLoc.repository.ClientRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;


import java.util.List;

@Service
@AllArgsConstructor
public class IClientServiceImpl implements IClientService {
    private final ClientRepository clientRepository;
    private final ClientMapper clientMapper;

    @Override
    public Client ajoutClient(Client Client) {
        return null;
    }

    @Override
    public Client modifierClient(Client Client) {
        return clientRepository.save(Client);
    }

    @Override
    public Client afficherClientById(Long id) {
        return clientRepository.findById(id).orElse(null);
    }

    @Override
    public List<Client> afficherAllClients() {
        return List.of();
    }

    @Override
    public void removeClient(Long id) {
         clientRepository.deleteById(id);
    }

    // ===== DTO =====

    @Override
    public ClientResponseDto ajouterClient(ClientRequestDto dto) {
        Client client = clientMapper.toEntity(dto);      // RequestDto -> Entité
        client.setDateInscription(LocalDate.now());      // date d'inscription automatique
        Client saved = clientRepository.save(client);
        return clientMapper.toResponseDto(saved);        // Entité -> ResponseDto
    }

    @Override
    public ClientResponseDto afficherClientDtoById(Long id) {
        return clientRepository.findById(id)
                .map(clientMapper::toResponseDto)
                .orElse(null);
    }

}
