package SENAI.Ipiranga.com.GMstore.Service;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import SENAI.Ipiranga.com.GMstore.Model.Comprador;
import SENAI.Ipiranga.com.GMstore.Model.UserLogin;
import SENAI.Ipiranga.com.GMstore.Repository.CompradorRepository;

@Service
public class CompradorService {

	@Autowired
	private CompradorRepository repository;
	
	public Comprador cadastrarComprador(Comprador usuario) {
		
		BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
		String senhaEncoder = encoder.encode(usuario.getSenha());
		usuario.setSenha(senhaEncoder);
		return repository.save(usuario);
	}

	public Optional<UserLogin> logar(Optional<UserLogin> user) {

		BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

		// Verifica se os dados recebidos estão vazios
		if (user.isEmpty()) {
			return Optional.empty();
		}

		// Procura o usuário no banco de dados
		Optional<Comprador> comprador = repository.findByEmail(user.get().getUsuarios());

		// Verifica se o usuário existe
		if (comprador.isPresent()) {

			// Compara a senha digitada com a senha criptografada
			if (encoder.matches(user.get().getSenha(), comprador.get().getSenha())) {

				// Gera o token de autenticação
				String auth = user.get().getUsuarios() + ":" + user.get().getSenha();
				String encodedAuth = Base64.getEncoder().encodeToString(auth.getBytes(StandardCharsets.UTF_8));
				String authHeader = "Basic " + encodedAuth;

				// Preenche os dados do usuário
				user.get().setToken(authHeader);
				user.get().setId(comprador.get().getCpf());
				user.get().setNome(comprador.get().getNome());
				return user;
			}
		}

		// Usuário inexistente ou senha incorreta
		return Optional.empty();
	}
}