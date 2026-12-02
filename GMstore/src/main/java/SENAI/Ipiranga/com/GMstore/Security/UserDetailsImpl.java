package SENAI.Ipiranga.com.GMstore.Security;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import SENAI.Ipiranga.com.GMstore.Model.Comprador;

public class UserDetailsImpl implements UserDetails {
	
	private static final long serialVersionUID = 1L;
	
	private String userName;
	private String password;
	private List<GrantedAuthority> authorities;
	
	public UserDetailsImpl(Comprador user) {
		this.userName = user.getEmail();
		this.password = user.getSenha();
		this.authorities = new ArrayList<GrantedAuthority>();
		
		if (user.getNome()!= null && !user.getNome().isBlank()) {
			String role = user.getNome().trim().toUpperCase();
			
			if (!role.startsWith("ROLE_")) {
				role = "ROLE_" + role;
			}
			
			this.authorities.add(new SimpleGrantedAuthority(role));
		}
	}

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		return authorities;
	}

	@Override
	public @Nullable String getPassword() {
		return password;
	}

	@Override
	public String getUsername() {
		return userName;
	}
	
	@Override
	public boolean isAccountNonExpired() {
		return true;
	}
	
	@Override
	public boolean isAccountNonLocked() {
		return true;
	}
	
	@Override
	public boolean isCredentialsNonExpired() {
		return true;
	}
	
	@Override
	public boolean isEnabled() {
		return true;
	}
}