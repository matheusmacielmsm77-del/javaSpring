package com.example.aula.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.aula.model.UsuarioModel;
import com.example.aula.repository.UsuarioRepository;

@Service

public class UsuarioService {
    @Autowired
    private UsuarioRepository usuarioRepository;

    public List<UsuarioModel> listarTodos(){
        return usuarioRepository.findAll();
    }
    public UsuarioModel salvar(UsuarioModel usuario){
        if(usuarioRepository.findByEmail(usuario.getEmail()).isPresent()){
            // Antes de salvar, verifica se o usuario já está cadastrado.
            // Como o novo usuáio não tem ID no banco de dados, é usuado como
            // referência a e-mail para consultar se já existem dados deste usurio.
            throw new IllegalArgumentException("Usuário já cadastrado.");
        }
        return usuarioRepository.save(usuario);
    }
}
