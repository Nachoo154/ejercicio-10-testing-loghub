package prog4.ejercicio10.features.productos.repositories;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import prog4.ejercicio10.features.productos.models.Producto;
@Repository
public interface IProductoRepository extends CrudRepository<Producto, Long> {
}
