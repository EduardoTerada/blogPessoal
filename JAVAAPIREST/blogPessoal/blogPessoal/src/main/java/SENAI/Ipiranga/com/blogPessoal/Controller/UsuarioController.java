package SENAI.Ipiranga.com.blogPessoal.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.ResponseEntity;

import SENAI.Ipiranga.com.blogPessoal.Model.Usuario;
import SENAI.Ipiranga.com.blogPessoal.Repository.UsuarioRepository;
import SENAI.Ipiranga.com.blogPessoal.Service.UsuarioService;

@RestController
@CrossOrigin(origins="*", allowedHeaders="*")
@RequestMapping("/usuario")
public class UsuarioController {
	@Autowired
	private UsuarioRepository repository;
	@Autowired
	private UsuarioService usuarioService;
	
	@GetMapping
	public ResponseEntity<List<Usuario>>getAll(){
		return ResponseEntity.ok(repository.findAll());
		
	}
	
	@GetMapping ("/{id}")
	public ResponseEntity<Usuario>getById(@PathVariable long id){
		return repository.findById(id).map(resp->ResponseEntity.ok(resp))
				.orElse(ResponseEntity.notFound().build());
				
	}
	
	@PostMapping ("/logar")
	public ResponseEntity<UsuarioLogin>autentication(@RequestBody Optional<UsuarioLogin>user){
		return UsuarioService.Logar(user).map(resp->ResponseEntity.ok(resp))
				.orElse(ResponseEntity.status)HttpStatus.UNAUTHORIZED).build());
	
}
}
}