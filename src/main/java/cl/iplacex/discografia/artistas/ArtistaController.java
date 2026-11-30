package cl.iplacex.discografia.artistas;
import java.util.List;
import java.util.Map;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
@RestController
@CrossOrigin
@RequestMapping("/api")
public class ArtistaController {
 private final IArtistaRepository artistaRepository;
 public ArtistaController(IArtistaRepository artistaRepository) { this.artistaRepository = artistaRepository; }
 @PostMapping(value="/artista", consumes=MediaType.APPLICATION_JSON_VALUE, produces=MediaType.APPLICATION_JSON_VALUE)
 public ResponseEntity<Object> HandleInsertArtistaRequest(@RequestBody Artista artista) {
  artista._id = null;
  return new ResponseEntity<>(artistaRepository.insert(artista), HttpStatus.CREATED);
 }
 @GetMapping(value="/artistas", produces=MediaType.APPLICATION_JSON_VALUE)
 public ResponseEntity<List<Artista>> HandleGetAristasRequest() { return new ResponseEntity<>(artistaRepository.findAll(), HttpStatus.OK); }
 @GetMapping(value="/artista/{id}", produces=MediaType.APPLICATION_JSON_VALUE)
 public ResponseEntity<Object> HandleGetArtistaRequest(@PathVariable("id") String id) {
  return artistaRepository.findById(id).<ResponseEntity<Object>>map(a -> new ResponseEntity<>(a, HttpStatus.OK)).orElseGet(() -> new ResponseEntity<>(Map.of("error", "Artista no encontrado"), HttpStatus.NOT_FOUND));
 }
 @PutMapping(value="/artista/{id}", consumes=MediaType.APPLICATION_JSON_VALUE, produces=MediaType.APPLICATION_JSON_VALUE)
 public ResponseEntity<Object> HandleUpdateArtistaRequest(@PathVariable("id") String id, @RequestBody Artista artista) {
  if (!artistaRepository.existsById(id)) return new ResponseEntity<>(Map.of("error", "Artista no encontrado"), HttpStatus.NOT_FOUND);
  artista._id = id;
  return new ResponseEntity<>(artistaRepository.save(artista), HttpStatus.OK);
 }
 @DeleteMapping(value="/artista/{id}", produces=MediaType.APPLICATION_JSON_VALUE)
 public ResponseEntity<Object> HandleDeleteArtistaRequest(@PathVariable("id") String id) {
  if (!artistaRepository.existsById(id)) return new ResponseEntity<>(Map.of("error", "Artista no encontrado"), HttpStatus.NOT_FOUND);
  artistaRepository.deleteById(id);
  return new ResponseEntity<>(Map.of("mensaje", "Artista eliminado", "_id", id), HttpStatus.OK);
 }
}
