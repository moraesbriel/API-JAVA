package SENAI.Ipiranga.com.blogPessoal.Service;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import SENAI.Ipiranga.com.blogPessoal.Model.UserLogin;
import SENAI.Ipiranga.com.blogPessoal.Model.Usuario;
import SENAI.Ipiranga.com.blogPessoal.Repository.UsuarioRepository;

@Service
public class UsuarioService {
	
	@Autowired
	private UsuarioRepository repository;
	
	public Usuario cadastrarUsuario(Usuario usuario) {
		
		BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
		String senhaEncoder = encoder.encode(usuario.getSenha());
		usuario.setSenha(senhaEncoder);
		return repository.save(usuario);
	}
	
	public Optional<UserLogin> logar(Optional<UserLogin> user) {
		
		BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
		
		// verifica se os dados recebidos estão vazios
		if (user.isEmpty()) {
			return Optional.empty();
		}
		
		// procura o usuário no banco de dados
		Optional<Usuario> usuario = repository.findByUsuario(user.get().getUsuarios());
		
		// verifica se o usuário existe
		if (usuario.isPresent()) {
			
			//compara a senha digitada com a senha criptografada
			if (encoder.matches(user.get().getSenha(), usuario.get().getSenha())) {
				
				//gera o token de autenticação
				String auth = user.get().getUsuarios() + ":" + user.get().getSenha();
				String encodeAuth = Base64.getEncoder().encodeToString(auth.getBytes(StandardCharsets.UTF_8));
				String authHeader = "Basic " + encodeAuth;
				
				// preenche os dados do usuário
				user.get().setToken(authHeader);
				user.get().setId(usuario.get().getId());
				user.get().setNome(usuario.get().getNome());
				user.get().setFoto(usuario.get().getFoto());
				user.get().setTipo(usuario.get().getTipo());
				return user;
			}
		}
		
		// usuário inexistente ou senha incorreta
		return Optional.empty();
	}
}