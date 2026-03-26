package br.edu.infnet.gabrielMarquesDR3TP3;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class GabrielMarquesDr3Tp3Application {

	public static void main(String[] args) {
		SpringApplication.run(GabrielMarquesDr3Tp3Application.class, args);

        System.out.println("Etapa 1:");

        etapa1.getSimples();

        System.out.println("\nEtapa 2:");

        etapa2.getEntidadeEspecifica(1);
        etapa2.getEntidadeEspecifica(2);
        etapa2.getEntidadeEspecifica(8);

        System.out.println("\nEtapa 3:");

        etapa3.getEntidadeEspecificaInexistente(13);

        System.out.println("\nEtapa 4:");
        etapa4.getEntidadeParametros("teste", 5);

        System.out.println("\nEtapa 5:");
        etapa5.criarEntidade("aluno");

        System.out.println("\nEtapa 6:");
        etapa6.getEntidadeCriada();

        System.out.println("\nEtapa 7:");
        etapa7.handler(10, "atualizado");

        System.out.println("\nEtapa 8:");
        etapa7.handler(10, "atualizado");

        System.out.println("\nEtapa 9:");
        etapa9.handler(9);

        System.out.println("\nEtapa 10:");
        etapa10.deleteEntidadeInexistente(2);

        System.out.println("\nEtapa 11:");
        etapa11.optionsAllow();

        System.out.println("\nEtapa 12:");
        etapa12.handler();
	}

}
