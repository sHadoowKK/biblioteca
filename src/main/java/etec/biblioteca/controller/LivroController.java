/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package etec.biblioteca.controller;

import org.springframework.web.bind.annotation.RestController;
import etec.biblioteca.model.Livro;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
/**
 *
 * @author aluno
 */
@RestController
@RequestMapping("/v1/livros")
public class LivroController {
    
    @PostMapping
    public Livro incluir(@RequestBody Livro livro){
        return livro;
    }
}
