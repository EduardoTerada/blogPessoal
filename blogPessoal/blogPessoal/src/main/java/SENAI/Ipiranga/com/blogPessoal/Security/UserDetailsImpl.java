package SENAI.Ipiranga.com.blogPessoal.Security;

import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import SENAI.Ipiranga.com.blogPessoal.Model.Usuario;

public class UserDetailsImpl implements UserDetails{// criacao de classe e implementação do springboot
	private static final long serialVersionUID =1L;
	
	private String userName;//atributo
	private String password;//atributo
	private List<GrantedAuthority> authorities;//atributo lista de permissoes
	 
	public UserDetailsImpl(Usuario user) {
		this.userName = user.getUsuario();
		this.password = user.getSenha();
		
	}
	public UserDetailsImpl() {}//sobrecarga
	
	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		// extends herda 
		return null;
	}
	@Override
	public String getPassword() {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public String getUsername() {
		// TODO Auto-generated method stub
		return null;
	}
	
	
	

}
