package AutoLoc.controller;

import AutoLoc.dto.ClientRequestDto;
import AutoLoc.dto.ClientResponseDto;
import AutoLoc.service.IClientService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/clients")
public class ClientController {

    private final IClientService clientService;

    // POST /api/clients : ajout d'un client via ClientRequestDto
    @PostMapping
    public ResponseEntity<?> ajouterClient(@Valid @RequestBody ClientRequestDto dto,
                                           BindingResult result) {
        // Validation (Bean Validation) : on renvoie la liste des messages d'erreur
        if (result.hasErrors()) {
            List<String> erreurs = result.getFieldErrors().stream()
                    .map(FieldError::getDefaultMessage)
                    .toList();
            return ResponseEntity.badRequest().body(erreurs);
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(clientService.ajouterClient(dto));
    }

    // GET /api/clients/{id} : consultation d'un client via ClientResponseDto
    @GetMapping("/{id}")
    public ResponseEntity<ClientResponseDto> afficherClient(@PathVariable Long id) {
        ClientResponseDto dto = clientService.afficherClientDtoById(id);
        return dto != null ? ResponseEntity.ok(dto) : ResponseEntity.notFound().build();
    }
}
