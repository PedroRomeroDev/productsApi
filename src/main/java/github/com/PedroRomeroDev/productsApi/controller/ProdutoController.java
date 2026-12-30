package github.com.PedroRomeroDev.productsApi.controller;

import github.com.PedroRomeroDev.productsApi.model.Produto;
import github.com.PedroRomeroDev.productsApi.repository.ProdutoRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("produtos")
public class ProdutoController {

    private ProdutoRepository produtoRepository;

    public ProdutoController (ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    @PostMapping
    public Produto salvar (@RequestBody Produto produto) {
        // Antes do Salvamento, Gera Automaticamente um ID Unico
        produto.setId(UUID.randomUUID().toString());
        produtoRepository.save(produto);
        return produto;
    }

    @GetMapping("/{id}")
    public Produto consultarProdutoId (@PathVariable String id){
        return produtoRepository.findById(id).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void deletar (@PathVariable String id) {
        produtoRepository.deleteById(id);
    }

    @PutMapping("/{id}")
    public void atualizar (@PathVariable String id, @RequestBody Produto produto) {
        produto.setId(id);
        produtoRepository.save(produto);
    }

    @GetMapping()
    public List<Produto> buscar(@RequestParam(value = "nome", required = false) String nome,
                                @RequestParam(name = "preco", required = false) Double preco)
    {
        boolean temNome = nome != null && !nome.isBlank();
        boolean temPreco = preco != null;

        if (temNome && temPreco) {
            return produtoRepository.findByNomeAndPreco(nome, preco);
        }
        if (temNome){
            return produtoRepository.findByNome(nome);
        }
        if (temPreco) {
            return produtoRepository.findByPreco(preco);
        }
        return produtoRepository.findAll();
    }
}
