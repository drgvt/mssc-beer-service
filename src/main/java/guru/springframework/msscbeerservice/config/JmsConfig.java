/*
 * Этот класс задаёт константы с именами JMS-очередей и настраивает JSON-конвертер
 * MappingJackson2MessageConverter, который автоматически сериализует отправляемые
 * Java-объекты в текстовый JSON и добавляет заголовок _type с именем класса, чтобы
 * принимающий сервис знал, в какой DTO десериализовать сообщение.
 */

package guru.springframework.msscbeerservice.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jms.support.converter.MappingJackson2MessageConverter;
import org.springframework.jms.support.converter.MessageConverter;
import org.springframework.jms.support.converter.MessageType;

/**
 * Created by jt on 2019-07-20.
 */
@Configuration
public class JmsConfig {

    /*
     * Да, абсолютно верно — это 4 отдельных именованных «почтовых ящика» в брокере ActiveMQ,
     * и в каждый из них складываются JSON-сообщения строго по своей задаче (на варку пива,
     * на пополнение склада, на проверку заказа и на ответ о проверке).
     */
    public static final String BREWING_REQUEST_QUEUE = "brewing-request";
    public static final String NEW_INVENTORY_QUEUE = "new-inventory";
    public static final String VALIDATE_ORDER_QUEUE = "validate-order";
    public static final String VALIDATE_ORDER_RESPONSE_QUEUE = "validate-order-response";

    // Говорит Spring: «Создай этот объект при запуске и используй его везде, где нужен MessageConverter»
    @Bean // Serialize message content to json using TextMessage
    public MessageConverter jacksonJmsMessageConverter(ObjectMapper objectMapper) { // Объявляет метод и просит Spring автоматически передать сюда главный JSON-инструмент приложения (ObjectMapper)
        MappingJackson2MessageConverter converter = new MappingJackson2MessageConverter(); // Создаёт сам конвертер от Spring, который умеет переводить Java-объекты в JSON и обратно
        converter.setTargetType(MessageType.TEXT); // Настраивает формат посылки: отправлять данные как обычный читаемый текст (JSON-строку), а не набор байтов
        converter.setTypeIdPropertyName("_type"); // Говорит приклеивать к сообщению ярлык "_type" с именем Java-класса, чтобы получатель знал, во что превращать текст
        converter.setObjectMapper(objectMapper); // Передаёт конвертеру настроенный ObjectMapper, чтобы он правильно работал с датами, UUID и числами
        return converter; // Возвращает готовый настроенный конвертер в контейнер Spring
    }
}
