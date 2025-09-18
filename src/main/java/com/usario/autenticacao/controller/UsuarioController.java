package com.usario.autenticacao.controller;

import com.usario.autenticacao.dto.UsuarioDTO;
import com.usario.autenticacao.entidade.Usuario;
import com.usario.autenticacao.servico.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.swing.plaf.PanelUI;
import java.util.List;

@RestController
@RequestMapping("/usuario")
public class UsuarioController {
    @Autowired
    private UsuarioService usuarioService;

    @PostMapping
    public Usuario cadastraUsuario(@RequestBody UsuarioDTO usuarioDTO){
        return usuarioService.cadastrar(usuarioDTO);
    }
    @GetMapping
    public List<UsuarioDTO> mostrarUsuario(){
        return  usuarioService.mostrarUsuario();
    }
    @DeleteMapping("/{id}")
    public void deletarUsuario(@PathVariable Long id){
        usuarioService.deletarUsuario(id);
    }
}
