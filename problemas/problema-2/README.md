# Problema 2

## 1. Enunciado y propósito

**Enunciado:**

En el mundo mercadotecnico actual donde los precios cada vez suben mas, se creo un problema donde no se sabe cuanto subira de precio algo gracias al impuesto colocado en la compra.

**Propósito:**

Se busca crear una herramienta sencilla y practica capaz de evaluar y calcular el impuesto en la compra de equipo tecnico, ya que actualmente es muy necesitado tanto por estudiantes como por instituciones.

## 2. Entradas y salidas

### Entradas

| Dato |
|---|---|---|
| [p: "El comprador es estudiante acreditado"] 
| [q: "El equipo adquirido es de catalogo educativo"] 
| [Precio del equipo]

### Salidas

El programa despues de evaluar debera dar como salidas: Precio final del equipo, junto a la tasa del impuesto.

## 3. Procedimiento de solución

1. Evalua si ambas preposiciones son verdaderas.
2. Evalua si al menos una se cumple mas sin embargo no ambas al mismo tiempo.
3. Evalua si ambas preposiciones son falsas.
4. Arroja el resultado final junto al precio final calculado aplicando (o no) el impuesto

## 4. Explicación del programa

El programa utliza los dos datos entrantes, dependiendo de si se clasifican verdaderas o falsas, a la par de usar el precio; donde, el programa utilizando una operacion AND evalua el impuesto, lo mismo con la operacion XOR y NOR, donde al final, aplicando el impuesto obtenido, se da el impuesto obtenido junto al precio final de la compra.

## 5. Instrucciones de ejecución

1. Abrir el programa.
2. Elegir el Modulo Financiero.
3. Introducir los datos solicitados.
4. Consultar los resultados.

## 6. Casos de prueba

Consulta los diez casos de prueba realizados en:
[Ver casos de prueba](pruebas/casos-prueba.md)