package com.usario.autenticacao.servico;

import com.usario.autenticacao.dto.UsuarioDTO;
import com.usario.autenticacao.entidade.Usuario;
import com.usario.autenticacao.repositorio.UsuarioRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {
    @Autowired
    private UsuarioRepositorio usuarioRepositorio;
    @Autowired
    private PasswordEncoder passwordEncoder;

    public Usuario cadastrar(UsuarioDTO usuarioDTO) {
        if (usuarioDTO.senha() == null) {
            throw new IllegalArgumentException("Senha não pode ser nula");
        }

        String senhaCriptografada = passwordEncoder.encode(usuarioDTO.senha());
        Usuario usuario = new Usuario(usuarioDTO.login(), senhaCriptografada);
        return usuarioRepositorio.save(usuario);
    }

    public List<UsuarioDTO> mostrarUsuario(){
        return usuarioRepositorio.findAll().stream().map(u -> new UsuarioDTO(u.getLogin(), u.getSenha())).toList();
    }
    public void deletarUsuario(Long id){
         usuarioRepositorio.deleteById(id);
    }


}
