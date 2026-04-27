package com.api.config;

import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeIn;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.security.SecurityScheme;

@Configuration
@OpenAPIDefinition
@SecurityScheme(
			name = "API-KEY",
			type = SecuritySchemeType.APIKEY,
			in = SecuritySchemeIn.HEADER,
			paramName = "X-API-KEY"
				)
@SecurityScheme(
        name = "Client Id",
        type = SecuritySchemeType.APIKEY,
        in = SecuritySchemeIn.HEADER,
        paramName = "X-Client-Id"
)
public class SwaggerConfig {

}
