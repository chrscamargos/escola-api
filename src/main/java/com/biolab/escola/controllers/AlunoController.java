package com.biolab.escola.controllers;

import com.biolab.escola.DTOs.AlunoDTO;
import com.biolab.escola.services.AlunoService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("aluno")
public class AlunoController {
    private final AlunoService service;

    public AlunoController(AlunoService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<?> cadAluno(@RequestBody AlunoDTO dto){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.cadAluno(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable long id){
        return ResponseEntity.ok().body(service.buscarPorId(id));
    }

    @GetMapping
    public ResponseEntity<List<AlunoDTO>> mostrarAlunos(@RequestParam(required = false) String nome){
        List<AlunoDTO> alunos = service.mostrarAlunos();

        if (nome != null) {
            alunos = alunos.stream()
                    .filter(a -> a.getNome() != null && a.getNome().toLowerCase().contains(nome.toLowerCase()))
                    .toList();
        }

        return ResponseEntity.ok(alunos);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<?> editarAluno(@PathVariable Long id, @RequestBody AlunoDTO dto){
        return ResponseEntity.ok(service.editarAluno(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delAluno(@PathVariable Long id){
        service.delAluno(id);
        return ResponseEntity.noContent().build();
    }

    @RequestMapping(value = "/opcoes", method = RequestMethod.OPTIONS)
    public ResponseEntity<Void> opcoes() {
        return ResponseEntity.ok()
                .allow(HttpMethod.GET, HttpMethod.POST, HttpMethod.PUT, HttpMethod.DELETE, HttpMethod.OPTIONS)
                .build();
    }

    @RequestMapping(value = "/headers", method = {RequestMethod.GET, RequestMethod.POST})
    public Map<String, String> verHeaders(@RequestHeader Map<String, String> headers, HttpServletRequest request) {
        Map<String, String> resposta = new LinkedHashMap<>(headers);
        resposta.put("request-method", request.getMethod());
        return resposta;
    }
}
