/*
 * mssc-beer-service — это основной микросервис каталога и производства пива, который хранит
 * информацию о сортах (название, стиль, цена, UPC-код), проверяет их существование при
 * оформлении заказов (validate-order), периодически отслеживает остатки на складе и при
 * нехватке запускает «варку» новых партий (new-inventory).
 */

package guru.springframework.msscbeerservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication
public class MsscBeerServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(MsscBeerServiceApplication.class, args);
    }

}
