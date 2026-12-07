## Casos de prueba – Problema 2

# Objetivo
Comprobar el funcionamiento del programa de evaluación de impuestos en la compra de un equipo informático, utilizando las condiciones de acreditación del estudiante y pertenencia del equipo al catálogo.

## Tabla de pruebas
Num.	Acreditado	Catálogo	Precio	Tasa	Impuesto	Pago	Verificación
1	1	0	$3,500.00	8%	$280.00	$3,780.00	✓
2	1	1	$5,700.00	0%	$0.00	$5,700.00	✓
3	0	0	$9,700.00	16%	$1,552.00	$11,252.00	✓
4	0	1	$6,780.00	8%	$542.40	$7,322.00	✓
5	1	0	$4,200.00	8%	$336.00	$4,536.00	✓
6	1	1	$8,250.00	0%	$0.00	$8,250.00	✓
7	0	0	$12,500.00	16%	$2,000.00	$14,500.00	✓
8	0	1	$9,350.00	8%	$748.00	$10,098.00	✓
9	1	0	$6,400.00	8%	$512.00	$6,912.00	✓
10	0	1	$4,800.00	8%	$384.00	$5,184.00	✓

# Reglas utilizadas
Acreditado	Catálogo	Tasa de impuesto
1	1	0%
1	0	8%
0	1	8%
0	0	16%

# Conclusión
Mediante los diez casos de prueba se comprueba que el programa aplica correctamente las tasas de impuesto dependiendo de si el comprador está acreditado como estudiante y si el equipo pertenece al catálogo. También se verifica el cálculo del impuesto y el pago total.