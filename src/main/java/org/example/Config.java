package org.example;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.PropertySource;

@ComponentScan(basePackages = "org.example")
@PropertySource("classpath:application.properties")
public class Config {}
