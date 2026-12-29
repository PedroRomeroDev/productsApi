package github.com.PedroRomeroDev.productsApi.controller;

import github.com.PedroRomeroDev.productsApi.model.Produto;
import github.com.PedroRomeroDev.productsApi.repository.ProdutoRepository;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
        System.out.println("Produto Recebido: " + produto.toString());
        // Antes do Salvamento, Gera Automaticamente um ID Unico
        produto.setId(UUID.randomUUID().toString());
        produtoRepository.save(produto);
        return produto;
    }
}
