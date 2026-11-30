package cl.iplacex.discografia;
import cl.iplacex.discografia.artistas.*;
import cl.iplacex.discografia.discos.*;
import org.junit.jupiter.api.Test;
import org.springframework.dao.DataAccessResourceFailureException;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;
class ControllerTest {
 @Test void updateMissingDoesNotSave() {
  var repo=mock(IArtistaRepository.class); var c=new ArtistaController(repo);
  assertEquals(404,c.HandleUpdateArtistaRequest("missing",new Artista()).getStatusCode().value());
  verify(repo).existsById("missing"); verify(repo,never()).save(any());
 }
 @Test void updatePreservesUrlId() {
  var repo=mock(IArtistaRepository.class); when(repo.existsById("url-id")).thenReturn(true);
  var a=new Artista(); a._id="body-id"; when(repo.save(a)).thenReturn(a);
  assertEquals(200,new ArtistaController(repo).HandleUpdateArtistaRequest("url-id",a).getStatusCode().value());
  assertEquals("url-id",a._id); verify(repo).save(a);
 }
 @Test void deleteMissingDoesNotDelete() {
  var repo=mock(IArtistaRepository.class);
  assertEquals(404,new ArtistaController(repo).HandleDeleteArtistaRequest("missing").getStatusCode().value());
  verify(repo).existsById("missing"); verify(repo,never()).deleteById(anyString());
 }
 @Test void diskMissingArtistDoesNotInsert() {
  var artists=mock(IArtistaRepository.class);var disks=mock(IDiscoRepository.class);var d=new Disco();d.idArtista="missing";
  assertEquals(404,new DiscoController(disks,artists).HandlePostDiscoRequest(d).getStatusCode().value());
  verify(artists).existsById("missing");verify(disks,never()).insert(any(Disco.class));
 }
 @Test void diskNeedsArtistId() {
  var artists=mock(IArtistaRepository.class);var disks=mock(IDiscoRepository.class);
  assertEquals(400,new DiscoController(disks,artists).HandlePostDiscoRequest(new Disco()).getStatusCode().value());
  verifyNoInteractions(artists,disks);
 }
 @Test void databaseErrorIsGeneric() {
  var response=new ApiExceptionHandler().databaseError(new DataAccessResourceFailureException("secret connection"));
  assertEquals(500,response.getStatusCode().value());assertFalse(response.getBody().toString().contains("secret"));
 }
}
