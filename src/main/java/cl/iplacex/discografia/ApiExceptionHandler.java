package cl.iplacex.discografia;
import java.util.Map;
import org.springframework.dao.DataAccessException;
import org.springframework.http.*;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.*;
@RestControllerAdvice
public class ApiExceptionHandler {
 @ExceptionHandler(DataAccessException.class)
 public ResponseEntity<Object> databaseError(DataAccessException ex) {
  return new ResponseEntity<>(Map.of("error", "No fue posible completar la operacion en la base de datos"), HttpStatus.INTERNAL_SERVER_ERROR);
 }
 @ExceptionHandler(HttpMessageNotReadableException.class)
 public ResponseEntity<Object> invalidJson(HttpMessageNotReadableException ex) {
  return new ResponseEntity<>(Map.of("error", "El cuerpo debe contener JSON valido con los tipos esperados"), HttpStatus.BAD_REQUEST);
 }
}
