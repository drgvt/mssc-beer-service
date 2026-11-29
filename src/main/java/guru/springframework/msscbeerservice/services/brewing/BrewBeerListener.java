/*
 * Этот сервис-слушатель ловит команду на варку пива (BrewBeerEvent) из очереди
 * brewing-request, достаёт из базы размер партии для варки (quantityToBrew) и
 * отправляет событие пополнения склада (NewInventoryEvent) в очередь new-inventory,
 * чтобы inventory-service прибавил эти банки на склад.
 */

package guru.springframework.msscbeerservice.services.brewing;

import guru.sfg.brewery.model.BeerDto;
import guru.sfg.brewery.model.events.BrewBeerEvent;
import guru.sfg.brewery.model.events.NewInventoryEvent;
import guru.springframework.msscbeerservice.config.JmsConfig;
import guru.springframework.msscbeerservice.domain.Beer;
import guru.springframework.msscbeerservice.repositories.BeerRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Created by jt on 2019-07-21.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class BrewBeerListener { // Класс-слушатель, который обрабатывает запросы на варку пива

    private final BeerRepository beerRepository; // Репозиторий для чтения данных о пиве из базы данных
    private final JmsTemplate jmsTemplate; // Инструмент Spring для отправки сообщений в очереди ActiveMQ

    @Transactional // Открывает транзакцию БД (нужно, чтобы метод getOne лениво подгрузил данные из базы)
    @JmsListener(destination = JmsConfig.BREWING_REQUEST_QUEUE) // Подписывает метод на прослушивание ящика "brewing-request"
    public void listen(BrewBeerEvent event){ // Автоматически вызывается, когда в очередь приходит новое событие варки
        BeerDto beerDto = event.getBeerDto(); // Достаёт объект с данными о пиве из полученного события

        Beer beer = beerRepository.getOne(beerDto.getId()); // Находит это пиво в базе данных по его ID

        beerDto.setQuantityOnHand(beer.getQuantityToBrew()); // Записывает в DTO количество банок, которое нужно сварить за одну партию (т.е. мгновенно варит и обновляет данные QOH в поле)

        NewInventoryEvent newInventoryEvent = new NewInventoryEvent(beerDto); // Упаковывает обновлённые данные в новое событие для пополнения склада

        log.debug("Brewed beer " + beer.getMinOnHand() + " : QOH: " + beerDto.getQuantityOnHand()); // Пишет в лог отладочное сообщение о том, сколько пива сварили

        jmsTemplate.convertAndSend(JmsConfig.NEW_INVENTORY_QUEUE, newInventoryEvent); // Конвертирует событие в JSON и отправляет в очередь "new-inventory"
    }
}

