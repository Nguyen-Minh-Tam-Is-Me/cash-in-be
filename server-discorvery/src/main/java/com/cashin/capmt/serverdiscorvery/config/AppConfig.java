package com.cashin.capmt.serverdiscorvery.config;
import com.cashin.capmt.serverdiscorvery.properties.DiscoveryProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties(DiscoveryProperties.class)
public class AppConfig {}