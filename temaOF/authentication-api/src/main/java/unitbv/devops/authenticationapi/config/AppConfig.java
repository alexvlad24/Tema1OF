package unitbv.devops.authenticationapi.config;

import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.context.annotation.Configuration;
/// ii spune lui spring sa scaneze numa fisierele din pachetu respectiv
@Configuration
@ConfigurationPropertiesScan(basePackages = "unitbv.devops.authenticationapi")
public class AppConfig {}
