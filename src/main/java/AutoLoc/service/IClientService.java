package AutoLoc.service;

import AutoLoc.domain.Client;
import AutoLoc.dto.ClientRequestDto;
import AutoLoc.dto.ClientResponseDto;

import java.util.List;

public interface IClientService {
    Client ajoutClient(Client Client);
    Client modifierClient(Client Client);
    Client afficherClientById(Long id);
    List<Client> afficherAllClients();
    void removeClient(Long id);

    // ===== DTO =====
    ClientResponseDto ajouterClient(ClientRequestDto dto);
    ClientResponseDto afficherClientDtoById(Long id);

}
