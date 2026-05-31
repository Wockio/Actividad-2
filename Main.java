import java.util.Scanner;

class alumno {

    private String nombre;

        public String getNombre() {
            return nombre;
        }
        public void setNombre(String nombre) {
            this.nombre = nombre;
        }

    private double calificacion;

        public double getCalificacion() {
            return calificacion;
        }
        public void setCalificacion(double calificacion) {
            this.calificacion = calificacion;
        }

    double suma = 0;
    int sumaInt = 0;
    int promedio = 0;
    String letra;

    public double promediar(double[] numero) {

        for (int i = 0; i < 5; i++) {
            suma = suma + numero[i];
        }
        sumaInt = (int) suma;
        return promedio = sumaInt / 5;
    }

    public String equivalencia() {

        switch (promedio) {
            case 91, 92, 93, 94, 95, 96, 97, 98, 99, 100:
                letra = "A";
                break;

            case 81, 82, 83, 84, 85, 86, 87, 88, 89, 90:
                letra = "B";
                break;

            case 71, 72, 73, 74, 75, 76, 77, 78, 79, 80:
                letra = "C";
                break;

            case 61, 62, 63, 64, 65, 66, 67, 68, 69, 70:
                letra = "D";
                break;

            case 51, 52, 53, 54, 55, 56, 57, 58, 59, 60:
                letra = "E";
                break;

            default:
                letra = "A";
                break;
        }

        return letra;
    }
}

class actividad2 {

    public static void main(String[] args) {

        alumno calificado = new alumno();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Teclea el nombre del alumno: ");

        String scanString = scanner.nextLine();
        calificado.setNombre(scanString);

        System.out.println("Teclea 5 calificaciones: ");

        double[] calificaciones = new double[5];

        for (int i = 0; i < 5; i++) {
            double scanDouble = scanner.nextDouble();
            calificado.setCalificacion(scanDouble);
            calificaciones[i] = calificado.getCalificacion();
        }

        System.out.println("Nombre: " + calificado.getNombre());
        System.out.println("Calificacion 1: " + calificaciones[0]);
        System.out.println("Calificacion 2: " + calificaciones[1]);
        System.out.println("Calificacion 3: " + calificaciones[2]);
        System.out.println("Calificacion 4: " + calificaciones[3]);
        System.out.println("Calificacion 5: " + calificaciones[4]);
        System.out.println("Promedio: " + calificado.promediar(calificaciones));
        System.out.println("Calificacion: " + calificado.equivalencia());
    }
}