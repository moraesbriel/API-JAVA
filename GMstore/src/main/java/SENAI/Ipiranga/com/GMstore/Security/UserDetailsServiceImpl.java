package SENAI.Ipiranga.com.GMstore.Security;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import SENAI.Ipiranga.com.GMstore.Model.Comprador;
import SENAI.Ipiranga.com.GMstore.Repository.CompradorRepository;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {
	
	private CompradorRepository userRepository;
	
	public UserDetailsServiceImpl(CompradorRepository userRepository) {
		this.userRepository = userRepository;
	}

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		
		Comprador user = userRepository.findByEmail(username).orElseThrow(()-> new UsernameNotFoundException("Usuário não encontrado."));
		return new UserDetailsImpl(user);
	}
}