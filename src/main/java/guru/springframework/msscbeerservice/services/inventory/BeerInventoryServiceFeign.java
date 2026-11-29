/*
 * InventoryServiceFeignClient — это декларативный интерфейс (вы описываете только сигнатуру метода
 * с аннотацией @GetMapping, а Spring Cloud OpenFeign сам генерирует реализацию и находит адрес
 * сервиса по имени через Eureka), тогда как RestTemplate — это низкоуровневый императивный класс,
 * в котором вам приходится вручную склеивать строку URL, указывать HTTP-метод, параметры и типы ответа
 * в коде (restTemplate.exchange(...))
 */

package guru.springframework.msscbeerservice.services.inventory;

import guru.springframework.msscbeerservice.services.inventory.model.BeerInventoryDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Profile;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * Created by jt on 3/7/20.
 */
@Slf4j
@RequiredArgsConstructor
@Profile("local-discovery")
@Service
public class BeerInventoryServiceFeign implements BeerInventoryService {

    private final InventoryServiceFeignClient inventoryServiceFeignClient;

    /*
     * Этот метод запрашивает через Feign-клиент список всех партий указанного пива на складе
     * (inventory-service), извлекает из каждого элемента количество банок (quantityOnHand)
     * и возвращает их общую сумму.
     */
    @Override
    public Integer getOnhandInventory(UUID beerId) {
        log.debug("Calling Inventory Service - BeerId: " + beerId);

        ResponseEntity<List<BeerInventoryDto>> responseEntity = inventoryServiceFeignClient.getOnhandInventory(beerId);

        Integer onHand = Objects.requireNonNull(responseEntity.getBody())
                .stream()
                .mapToInt(BeerInventoryDto::getQuantityOnHand)
                .sum();

        log.debug("BeerId: " + beerId + " On hand is: " + onHand);

        return onHand;
    }
}
