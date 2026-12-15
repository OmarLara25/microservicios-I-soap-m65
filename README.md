# Práctica 65 – Servicio Web SOAP con Spring Boot

## Descripción

Desarrollo de un servicio web SOAP utilizando Spring Boot y JAXB, como parte de la Práctica 65 del curso Profesión Desarrollador Full Stack Java de EBAC.

El proyecto implementa una calculadora SOAP que recibe dos números decimales y devuelve el resultado de su suma mediante mensajes XML.

## Tecnologías utilizadas

- Java 17
- Spring Boot 3.5.16
- Spring Web Services
- JAXB (Jakarta XML Binding)
- Maven
- XML / XSD
- SoapUI

## Estructura del proyecto

```text
com.ebac.m65/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/ebac/m65/
│   │   │       ├── CalculadoraEndpoint.java
│   │   │       ├── M65Application.java
│   │   │       └── calculadora/
│   │   │           └── WebServiceConfig.java
│   │   │
│   │   └── resources/
│   │       ├── application.properties
│   │       └── calculadora.xsd
│   │
│   └── test/
│
├── pom.xml
├── mvnw
└── mvnw.cmd
```

**Nota:** Las clases `CalculadoraRequest`, `CalculadoraResponse`, `ObjectFactory` y `package-info` son generadas automáticamente por JAXB a partir del archivo `calculadora.xsd`. Se encuentran en `target/generated-sources/jaxb`.

## Requisitos previos

Antes de ejecutar el proyecto, es necesario contar con:

1. Java JDK 17.
2. IntelliJ IDEA (opcional).
3. SoapUI para realizar las pruebas del servicio SOAP.

## Instalación y ejecución

### 1. Clonar el repositorio

```bash
git clone https://github.com/OmarLara25/microservicios-I-soap-m65.git
```

### 2. Entrar al directorio del proyecto

```bash
cd microservicios-I-soap-m65/com.ebac.m65
```

### 3. Compilar el proyecto

En Windows PowerShell:

```powershell
.\mvnw.cmd clean compile
```

Este comando realiza las siguientes operaciones:

- Limpia los archivos de compilaciones anteriores.
- Ejecuta JAXB para generar las clases Java desde el esquema XSD.
- Incorpora las clases generadas al código fuente.
- Compila el proyecto.

### 4. Ejecutar la aplicación

```powershell
.\mvnw.cmd spring-boot:run
```

Una vez iniciada correctamente la aplicación, el servicio SOAP estará disponible.

## Consultar el WSDL

El contrato WSDL se publica en la siguiente dirección:

```text
http://localhost:8082/ws/calculadora.wsdl
```

Desde el navegador se puede consultar la definición del servicio SOAP, sus operaciones y los parámetros de entrada y salida.

## Pruebas con SoapUI

### 1. Crear un proyecto SOAP

1. Abrir SoapUI.
2. Seleccionar **File → New SOAP Project**.
3. Asignar el nombre `Calculadora`.
4. Introducir la dirección del WSDL:

```text
http://localhost:8082/ws/calculadora.wsdl
```

5. Seleccionar OK.

SoapUI importará automáticamente la definición del servicio y generará una petición de ejemplo.

### 2. Enviar una petición SOAP

Utilizar el siguiente XML para probar la operación de suma:

```xml
<soapenv:Envelope
    xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
    xmlns:cal="http://m65.ebac.com/calculadora">

    <soapenv:Header/>

    <soapenv:Body>
        <cal:CalculadoraRequest>
            <cal:numero1>25</cal:numero1>
            <cal:numero2>25</cal:numero2>
        </cal:CalculadoraRequest>
    </soapenv:Body>

</soapenv:Envelope>
```

### 3. Respuesta esperada

El servicio procesa los números recibidos y devuelve una respuesta SOAP:

```xml
<CalculadoraResponse
    xmlns="http://m65.ebac.com/calculadora">
    <resultado>50</resultado>
</CalculadoraResponse>
```

**Resultado de la operación:**

```text
25 + 25 = 50
```

## Componentes principales

| Componente | Descripción |
|---|---|
| `CalculadoraEndpoint` | Recibe las peticiones SOAP y ejecuta la operación de suma. |
| `WebServiceConfig` | Configura el servlet SOAP y la publicación del WSDL. |
| `calculadora.xsd` | Define la estructura de los mensajes XML de entrada y salida. |
| `CalculadoraRequest` | Clase generada para representar los datos de entrada. |
| `CalculadoraResponse` | Clase generada para representar el resultado. |
| `ObjectFactory` | Facilita la creación de objetos JAXB. |

## Objetivo de aprendizaje

Poner en práctica la creación y configuración de servicios web SOAP utilizando Spring Boot, comprender el funcionamiento de WSDL y XSD, generar clases Java mediante JAXB y realizar pruebas de comunicación SOAP utilizando SoapUI.

## Autor

Proyecto desarrollado como parte del curso **Profesión Desarrollador Full Stack Java – EBAC**.

**Práctica:** Módulo 65 – Microservicios SOAP.

**Repositorio:** https://github.com/OmarLara25/microservicios-I-soap-m65
