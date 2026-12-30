package github.com.PedroRomeroDev.productsApi.repository;

import github.com.PedroRomeroDev.productsApi.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.util.List;

public interface ProdutoRepository extends JpaRepository <Produto, String> {
    List<Produto> findByNome(String nome);
    List<Produto> findByPreco(Double preco);
    List<Produto> findByNomeAndPreco(String nome, Double preco);
}
