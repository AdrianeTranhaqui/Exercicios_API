package org.serratec.aula03.Controller;


import java.util.List;
import org.serratec.aula03.Domain.Produto;
import org.serratec.aula03.Domain.RecursoNaoEncontradoException;
import org.serratec.aula03.Repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.HttpStatus;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

	
	@Autowired
	private ProdutoRepository produtorepository;
	
	@GetMapping
	public List<Produto> listar() {
		return produtorepository.findAll();
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Produto> buscarPorId(@PathVariable Long id) {
	    Produto produto = produtorepository.findById(id)
	        .orElseThrow(() -> new RecursoNaoEncontradoException(
	            "Produto " + id + " não encontrado"));
	    return ResponseEntity.ok(produto);
	}
	
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public Produto inserir(@RequestBody @Valid Produto produto) { 
		return produtorepository.save(produto);
		}
	
	@PutMapping("/{id}")
	public ResponseEntity<Produto> atualizar(@RequestBody @Valid Produto produto, @PathVariable Long id) {
		if (!produtorepository.existsById(id)){
			return ResponseEntity.notFound().build();
		}
		produto = produtorepository.save(produto); 
		return ResponseEntity.ok(produto);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> remover(@PathVariable Long id) { 
		if (!produtorepository.existsById(id)) {
			return ResponseEntity.notFound().build();
		}
		produtorepository.deleteById(id);
		return ResponseEntity.noContent().build();
	}
	
	

	
	
}
