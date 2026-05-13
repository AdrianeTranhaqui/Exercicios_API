package org.serratec.aula03.Repository;

import org.serratec.aula03.Domain.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository	
public interface ProdutoRepository extends JpaRepository<Produto, Long> {

}
