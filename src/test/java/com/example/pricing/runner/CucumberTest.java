package com.example.pricing.runner;

import org.junit.platform.suite.api.*;
import io.cucumber.junit.platform.engine.Constants;

@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features")
@ConfigurationParameter(key = Constants.GLUE_PROPERTY_NAME, value = "com.example.pricing.steps")
@ConfigurationParameter(key = Constants.PLUGIN_PROPERTY_NAME, value = "pretty, html:target/cucumber-report/pricing.html, json:target/cucumber-report/pricing.json")
public class CucumberTest {
    // Esta clase actúa como punto de entrada para ejecutar las pruebas de Cucumber
    // La configuración se maneja a través de las anotaciones:
    // - @Suite: Define esta como una suite de pruebas
    // - @IncludeEngines("cucumber"): Incluye el motor de Cucumber
    // - @SelectClasspathResource("features"): Busca archivos .feature en el classpath
    // - @ConfigurationParameter: Configura el glue (paquete de steps) y plugins de reporte
}
