package github.com.PedroRomeroDev.productsApi.repository;

import github.com.PedroRomeroDev.productsApi.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository <Produto, String> {
}
