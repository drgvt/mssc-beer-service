/*
 * Этот класс выступает аварийной заглушкой (Fallback), которая реализует основной
 * интерфейс InventoryServiceFeignClient и автоматически вызывается OpenFeign при сбое
 * или недоступности inventory-service, перенаправляя запрос через failoverFeignClient
 * в резервный сервис inventory-failover (игнорируя beerId, так как резервный сервис
 * просто возвращает фиксированный список со значением 999)
 */

package guru.springframework.msscbeerservice.services.inventory;

import guru.springframework.msscbeerservice.services.inventory.InventoryFailoverFeignClient;
import guru.springframework.msscbeerservice.services.inventory.InventoryServiceFeignClient;
import guru.springframework.msscbeerservice.services.inventory.model.BeerInventoryDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

/**
 * Created by jt on 3/14/20.
 */
@RequiredArgsConstructor
@Component
public class InventoryServiceFeignClientFailover implements InventoryServiceFeignClient {

    private final InventoryFailoverFeignClient failoverFeignClient;

    @Override
    public ResponseEntity<List<BeerInventoryDto>> getOnhandInventory(UUID beerId) {
        return failoverFeignClient.getOnhandInventory();
    }
}
