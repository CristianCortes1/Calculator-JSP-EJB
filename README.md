# My Calculator

Calculadora web sencilla desarrollada utilizando tecnologías de Java Enterprise.

## Descripción

Este proyecto consiste en una aplicación web de calculadora creada como práctica para integrar diferentes tecnologías de desarrollo empresarial en Java.

La aplicación utiliza:

- **JSP** para la capa de presentación
- **Servlets** para el manejo de las peticiones
- **EJB** para la lógica de negocio

El usuario puede ingresar números en la interfaz web y seleccionar una operación matemática para obtener el resultado.

## Funcionalidades

La calculadora permite realizar las siguientes operaciones:

- Suma
- Resta
- Multiplicación
- División
- Módulo
- Elevar al cuadrado

El usuario introduce los valores en el formulario y selecciona la operación desde un menú desplegable.

## Tecnologías utilizadas

- Java
- JSP (JavaServer Pages)
- Servlets
- EJB (Enterprise Java Beans)
- HTML
- CSS
- GlassFish Server
- Apache NetBeans

## Estructura del proyecto

El proyecto sigue la estructura típica de una aplicación empresarial:

```
CalculatorApp
│
├── Web Module
│   ├── calcjsp.jsp
│   ├── style.css
│   └── CalcServlet.java
│
├── EJB Module
│   └── CalculatorBean.java
│
└── EAR Module
    └── Configuración de la aplicación
```

## Cómo ejecutar el proyecto

1. Instalar **Java JDK**
2. Instalar **Apache NetBeans**
3. Instalar **GlassFish Server**
4. Abrir el proyecto en NetBeans
5. Ejecutar la aplicación

La aplicación se ejecutará normalmente en:


http://localhost:8080


## Uso

1. Ingresar el número o números requeridos
2. Seleccionar la operación
3. Presionar el botón **Calculate**
4. El resultado será mostrado en la página de respuesta

---

## Información académica

Estudiante: **Cristian Cortes**  
Docente: **Gilberto Pedraza**  
Asignatura: **Arquitectura de Software**
