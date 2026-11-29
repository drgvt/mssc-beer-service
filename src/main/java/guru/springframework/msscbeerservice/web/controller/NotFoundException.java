/*
 * Класс создан, чтобы иметь собственное семантически понятное исключение для ситуаций,
 * когда запись (например, сорт пива по ID или UPC) не найдена в базе данных, и привязать
 * к нему возврат HTTP-статуса 404 Not Found (например, через @ResponseStatus или @ExceptionHandler),
 * вместо того чтобы выбрасывать общие системные исключения вроде NullPointerException.
 */

package guru.springframework.msscbeerservice.web.controller;

/**
 * Created by jt on 2019-06-06.
 */
public class NotFoundException extends RuntimeException {
}
