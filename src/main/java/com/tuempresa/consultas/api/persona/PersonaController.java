
package com.tuempresa.consultas.api.persona;

import com.tuempresa.consultas.dto.PersonaDTO;
import com.tuempresa.consultas.orchestrators.PersonaOrchestratorService;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Validated
@RestController
@RequestMapping("/api/persona")
@CrossOrigin
public class PersonaController {

    private final PersonaOrchestratorService orchestratorService;

    public PersonaController(PersonaOrchestratorService orchestratorService) {
        this.orchestratorService = orchestratorService;
    }

    @PostMapping("/consulta")
    public ResponseEntity<PersonaDTO> consultar(
            @RequestParam @Email String email,
            @RequestParam @NotBlank String ruc) {

        PersonaDTO persona = orchestratorService.consultarPersonaNatural(ruc);
        return ResponseEntity.ok(persona);
    }
}