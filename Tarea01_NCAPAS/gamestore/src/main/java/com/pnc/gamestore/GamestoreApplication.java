package com.pnc.gamestore;

import com.pnc.gamestore.domain.model.Platforms;
import com.pnc.gamestore.repositories.PlatformsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@RequiredArgsConstructor
public class GamestoreApplication {

	public static void main(String[] args) {
		SpringApplication.run(GamestoreApplication.class, args);
	}

	@Bean
	public CommandLineRunner seeder(PlatformsRepository platformsRepository){
		return args -> {
			if (platformsRepository.count() == 0) {
				platformsRepository.save(Platforms.builder().name("PlayStation 5").company("Sony").build());
				platformsRepository.save(Platforms.builder().name("Xbox Series X").company("Microsoft").build());
				platformsRepository.save(Platforms.builder().name("Nintendo Switch").company("Nintendo").build());
				platformsRepository.save(Platforms.builder().name("PC").company("Various").build());
				platformsRepository.save(Platforms.builder().name("Steam Deck").company("Valve").build());
			}
		};
	}
}
