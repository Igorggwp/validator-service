package br.com.nogueiranogueira.validatorservice.config;

import br.com.nogueiranogueira.validatorcore.service.ValidadorDocumentoService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.License;

@Configuration
public class AppConfiguration {

    @Bean
    public ValidadorDocumentoService validadorDocumentoService() {
        return new ValidadorDocumentoService();
    }

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
            .info(new Info()
                .title("Validator Service API")
                .version("1.0.0")
                .description(
                    "Serviço REST de validação de documentos seguindo os princípios de " +
                    "Arquitetura Orientada a Serviços (SOA). " +
                    "\n\nEste serviço permite validar documentos de diferentes tipos " +
                    "(CPF, CNPJ, SSN) através de uma API REST interoperável. " +
                    "\n\nO serviço pode ser consumido por aplicações em qualquer " +
                    "linguagem ou plataforma através de requisições HTTP."
                )
                .contact(new Contact()
                    .name("Nogueira Nogueira")
                    .email("contact@nogueiranogueira.com.br")
                )
                .license(new License()
                    .name("MIT")
                    .url("https://opensource.org/licenses/MIT")
                )
            );
    }

}
