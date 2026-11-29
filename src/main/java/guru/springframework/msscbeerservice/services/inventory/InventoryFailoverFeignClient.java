/*
 * Этот Feign-клиент обращается к резервному микросервису inventory-failover
 * (находя его через Eureka по имени) по пути GET /inventory-failover, чтобы
 * вернуть запасные данные об остатках в случае, если основной складской сервис
 * inventory-service недоступен или упал.
 *
 * "inventory-failover" — это имя отдельного микросервиса из курса (mssc-beer-inventory-failover),
 * которое задано в его собственном файле application.properties через свойство
 * spring.application.name=inventory-failover, по которому он регистрируется в реестре
 * Eureka и становится виден для Feign-клиента
 */

package guru.springframework.msscbeerservice.services.inventory;

import guru.springframework.msscbeerservice.services.inventory.model.BeerInventoryDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import java.util.List;

/**
 * Created by jt on 3/14/20.
 */
@FeignClient(name = "inventory-failover")
public interface InventoryFailoverFeignClient {

    @RequestMapping(method = RequestMethod.GET, value = "/inventory-failover")
    ResponseEntity<List<BeerInventoryDto>> getOnhandInventory();
}
