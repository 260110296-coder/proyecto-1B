private static void ModuloFinanciero() {
         Scanner entrada = new Scanner(System.in);
        boolean estudiante,equipoEducativo;
        double precio,tasa,impuesto,total;
        System.out.println("==============================");
        System.out.println("===== MODULO FINANCIERO =====");
        System.out.println("==============================");
        System.out.print("¿Es estudiante acreditado? (1 = verdaderó o 0 = Falso): ");
        estudiante = entrada.nextInt() == 1;
        System.out.print("¿El equipo es del catalogo educativo? (si=verdaderó o 0=Falso): ");
        equipoEducativo = entrada.nextInt() == 1;
        System.out.print("Ingrese el precio del equipo: ");
        precio = entrada.nextDouble();
        if (estudiante && equipoEducativo) {
            tasa = 0.0;
        } else if (estudiante || equipoEducativo) {
            tasa = 0.08;
        } else {
            tasa = 0.16;
        }
        impuesto = precio * tasa;
        total = precio + impuesto;
        System.out.println("======== RESULTADOS ========");
        System.out.printf("Tasa de impuesto: %.0f%%%n", tasa * 100);
        System.out.printf("Monto del impuesto: $%.2f%n", impuesto);
        System.out.printf("Total a pagar: $%.2f%n", total);
    }
}