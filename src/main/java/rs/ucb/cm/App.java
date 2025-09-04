package rs.ucb.cm;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootApplication
public class App {

	public static void main(String[] args) {
		SpringApplication.run(App.class, args);
		log.info("CM App: main");
	}

	@EventListener(ApplicationReadyEvent.class)
    public void onApplicationEvent() {
		log.info("CM App: ready");
    }

}
