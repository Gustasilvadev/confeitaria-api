package com.example.Confeitaria.service;

import com.example.Confeitaria.config.SecurityConfiguration;
import com.example.Confeitaria.dto.request.UsuarioAtualizarDTORequest;
import com.example.Confeitaria.dto.request.UsuarioDTORequest;
import com.example.Confeitaria.dto.request.UsuarioLoginDTORequest;
import com.example.Confeitaria.dto.response.JwtTokenDTOResponse;
import com.example.Confeitaria.dto.response.UsuarioDTOResponse;
import com.example.Confeitaria.entity.Role;
import com.example.Confeitaria.entity.Usuario;
import com.example.Confeitaria.enums.RoleName;
import com.example.Confeitaria.enums.Status;
import com.example.Confeitaria.repository.RoleRepository;
import com.example.Confeitaria.repository.UsuarioRepository;
import jakarta.transaction.Transactional;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    private UsuarioRepository usuarioRepository;
    private RoleRepository roleRepository;

    private final AuthenticationManager authenticationManager;
    private final JwtTokenService jwtTokenService;
    private final SecurityConfiguration securityConfiguration;

    public UsuarioService(AuthenticationManager authenticationManager, JwtTokenService jwtTokenService, UsuarioRepository usuarioRepository, SecurityConfiguration securityConfiguration, RoleRepository roleRepository) {
        this.authenticationManager = authenticationManager;
        this.jwtTokenService = jwtTokenService;
        this.usuarioRepository = usuarioRepository;
        this.securityConfiguration = securityConfiguration;
        this.roleRepository = roleRepository;
    }

    public List<UsuarioDTOResponse> listarUsuarios() {
        return usuarioRepository.findAll()
                .stream()
                .map(usuario -> new UsuarioDTOResponse(
                        usuario.getId(),
                        usuario.getLogin(),
                        usuario.getStatus(),
                        usuario.getRoles()
                ))
                .toList();
    }

    public UsuarioDTOResponse buscarPorUsuarioId(Integer usuarioId) {
        Usuario usuario = usuarioRepository.findById(usuarioId).orElse(null);
        if(usuario == null){
            return null;
        }else{
            return new UsuarioDTOResponse(usuario.getId(), usuario.getLogin(), usuario.getStatus(), usuario.getRoles());
        }
    }


    @Transactional
    public UsuarioDTOResponse atualizarUsuario(Integer usuarioId,UsuarioAtualizarDTORequest usuarioAtualizarDTORequest) {
        Usuario usuario =usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
        if (usuario == null) {
            return null;
        }else{

            usuario.setLogin(usuarioAtualizarDTORequest.getLogin());
            usuario.setSenha(usuarioAtualizarDTORequest.getSenha());

            Usuario usuarioAtualizado = usuarioRepository.save(usuario);

            return new UsuarioDTOResponse(
                    usuarioAtualizado.getId(),
                    usuarioAtualizado.getLogin(),
                    usuarioAtualizado.getStatus(),
                    usuarioAtualizado.getRoles()
            );
        }

    }

    @Transactional
    public void excluirUsuario(Integer usuarioId) {
        usuarioRepository.apagarUsuario(usuarioId);
    }


    // Metodo responsável por autenticar um usuário e retornar um token JWT
    public JwtTokenDTOResponse autenticarUsuario(UsuarioLoginDTORequest usuarioLoginDTORequest) {
        // Cria um objeto de autenticação com o email e a senha do usuário
        UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken =
                new UsernamePasswordAuthenticationToken(usuarioLoginDTORequest.getLogin(), usuarioLoginDTORequest.getSenha());

        // Autentica o usuário com as credenciais fornecidas
        Authentication authentication = authenticationManager.authenticate(usernamePasswordAuthenticationToken);

        // Obtém o objeto UserDetails do usuário autenticado
        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();

        // Gera um token JWT para o usuário autenticado
        return new JwtTokenDTOResponse(jwtTokenService.generateToken(userDetails));
    }

    public void criarUsuario(UsuarioDTORequest criarUsuarioDTORequest) {

        // Verifica se o usuário já existe
        if (usuarioRepository.findByLogin(criarUsuarioDTORequest.getLogin()).isPresent()) {
            throw new RuntimeException("Usuário já existe com este login: " + criarUsuarioDTORequest.getLogin());
        }

        // Lista final de roles
        List<Role> roles = new ArrayList<>();

        for (String roleStr : criarUsuarioDTORequest.getRoles()) {

            RoleName roleName;
            try {
                roleName = RoleName.valueOf(roleStr.toUpperCase());
            } catch (IllegalArgumentException e) {
                throw new RuntimeException("Role inválida: " + roleStr);
            }

            Role role = roleRepository.findByName(roleName)
                    .orElseThrow(() -> new RuntimeException("Role não encontrada: " + roleName));

            roles.add(role);
        }

        // Cria o novo usuário
        Usuario novoUsuario = new Usuario();
        novoUsuario.setLogin(criarUsuarioDTORequest.getLogin());
        novoUsuario.setSenha(securityConfiguration.passwordEncoder().encode(criarUsuarioDTORequest.getSenha()));
        novoUsuario.setStatus(Status.ATIVO);

        // Atribui as roles da lista
        novoUsuario.setRoles(roles);

        usuarioRepository.save(novoUsuario);
    }
}

