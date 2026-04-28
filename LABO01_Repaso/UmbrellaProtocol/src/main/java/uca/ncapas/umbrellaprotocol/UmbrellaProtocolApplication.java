package uca.ncapas.umbrellaprotocol;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import uca.ncapas.umbrellaprotocol.domain.enums.State;
import uca.ncapas.umbrellaprotocol.domain.enums.Virus;
import uca.ncapas.umbrellaprotocol.service.BowService;

@RequiredArgsConstructor
@SpringBootApplication
public class UmbrellaProtocolApplication implements CommandLineRunner {

    private final BowService bowService;

    public static void main(String[] args) {
        SpringApplication.run(UmbrellaProtocolApplication.class, args);
    }

    @Override
    public void run(String... args) {

        System.out.println("========== FILTRADO POR VIRUS ==========");
        bowService.getByVirus(Virus.TVIRUS).forEach(bow ->
                System.out.println("[S.T.A.R.S-REPORT] Nombre: " + bow.getName()
                        + " | Nivel de Peligro: " + bow.getDangerLevel()
                        + " | Punto Débil: " + bow.getWeakPoint())
        );

        System.out.println("\n========== FILTRADO POR ESTADO ==========");
        bowService.getVirusByState(State.FREE).forEach(bow ->
                System.out.println("[S.T.A.R.S-REPORT] Nombre: " + bow.getName()
                        + " | Nivel de Peligro: " + bow.getDangerLevel()
                        + " | Punto Débil: " + bow.getWeakPoint())
        );

        System.out.println("\n========== VIRUS ACTIVOS SIN REPETICIÓN ==========");
        bowService.getActiveVirus().forEach(virus ->
                System.out.println("[S.T.A.R.S-REPORT] Virus activo: " + virus)
        );
    }
}