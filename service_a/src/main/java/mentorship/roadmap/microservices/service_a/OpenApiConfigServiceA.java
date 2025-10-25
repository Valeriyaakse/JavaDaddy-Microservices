package mentorship.roadmap.microservices.service_a;


import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfigServiceA {
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("JavaDaddy-Microservices")
                        .version("1.0")
                        .contact(new Contact()
                                .name("valeriyaakse")
                                .email("valeriyaakse@gmail.com")));
    }
}