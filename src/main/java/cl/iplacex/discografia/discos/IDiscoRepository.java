package cl.iplacex.discografia.discos;
import org.springframework.data.mongodb.repository.MongoRepository;
public interface IDiscoRepository extends MongoRepository<Disco, String> {
 @org.springframework.data.mongodb.repository.Query("{ 'idArtista': ?0 }")
 java.util.List<Disco> findDiscosByIdArtista(String idArtista);
}
