package Lab1;

import java.util.ArrayList;

public class TestRecord {
    public static void main(String[] args) {
    // Variables per guardar resultats
        Vector result_v;
        double result;
        int escalar = 10;

    // - CREACIO DELS VECTORS - //
        // Crea el v1: (1, 2)
        ArrayList<Double> array = new ArrayList<>();
        array.add(1.0);
        array.add(2.0);
        Vector v1 = new Vector(array);
        System.out.println("El vector 1: " + v1.toString() + " s'ha creat correctement");

        // Crea el v2: (2, 2)
        Vector v2 = new Vector(2, 2.0);
        System.out.println("El vector 2: " + v2.toString() + " s'ha creat correctement");


    // - SUMA DE VECTORS - //
        System.out.print(v1.toString());
        result_v = v1.addVectors(v2);
        System.out.println(" + " + v2.toString() + " = " + result_v);


    // - RESTA DE VECTORS - //
        System.out.print(v1.toString());
        result_v = v1.subVectors(v2);
        System.out.println(" - " + v2.toString() + " = " + result_v);


    // - MULTIPLICACIÓ DE VECTORS - //
        System.out.print(v1.toString());
        result_v = v1.multVectors(v2);
        System.out.println(" * " + v2.toString() + " = " + result_v);

    
    // - DIVISIÓ DE VECTORS - //
        System.out.print(v1.toString());
        result_v = v1.divVectors(v2);
        System.out.println(" / " + v2.toString() + " = " + result_v);


    // - MULTIPLICACIÓ AMB ESCALARS - //
        System.out.print(v1.toString());
        result_v = v1.multEscalar(escalar);
        System.out.println(" * " + escalar + " = " + result_v);


    // - DIVISIÓ AMB ESCALARS - //
        System.out.print(v1.toString());
        result_v = v1.divEscalar(escalar);
        System.out.println(" / " + escalar + " = " + result_v);

    
    // - ARREL QUADRADA PER ELEMENT - //
        result_v = v1.sqrt_();
        System.out.println("L'arrel quadrada de cada element del vector es: " + result_v);


    // - PRODUCTE ESCALAR - //
        System.out.print(v1.toString());
        result = v1.prodPunt(v2);
        System.out.println(" * " + v2.toString() + " = " + result);


    // - NORMA - //
        System.out.print("La norma del vector " + v1.toString());
        result = v1.norma();
        System.out.println(" es " + result);

    
    // - DIMENSIÓ DEL VECTOR - //
        int dim;
    
        dim = v1.getDim();
        System.out.println("El vector " + v1.toString() + " es de "+ dim + " dimensions");

        dim = v2.getDim();
        System.out.println("El vector " + v2.toString() + " es de "+ dim + " dimensions");

    
    // - CREACIÓ RECORD - // 
        Record r1 = new Record(v1, 1.0);
        Record r2 = new Record(v2, 2.0);


    // - METODES GETER - //
        System.out.println("En el record_1 tenim el Input:" + r1.getInput().toString() + ", Output: " + r1.getOutput());
        System.out.println("En el record_2 tenim el " + r2.toString());
    }
}
