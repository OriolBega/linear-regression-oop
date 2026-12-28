package Lab3;

import java.util.ArrayList;

public class Vector {
    
    private ArrayList<Double> vector;

    public Vector(ArrayList<Double> v){
        this.vector = v;
    }
    
    public Vector(int dim, double val){
        ArrayList<Double> array = new ArrayList<>();
        for (int i = 0; i < dim; i++) {
            array.add(val);
        }
        this.vector = array;
    }


    public Vector addVectors(Vector u){
        if(u.vector.size() == this.vector.size()){
            for(int i = 0; i < this.vector.size(); i++){
                this.vector.set(i, this.vector.get(i) + u.vector.get(i));
            }
            return this;
        }
        else{
            System.out.println("No es pot sumar dos vectors de diferents mides");
            return this;
        }
    }

    public Vector subVectors(Vector u){
        if(u.vector.size() == this.vector.size()){
            for(int i = 0; i < this.vector.size(); i++){
                this.vector.set(i, this.vector.get(i) - u.vector.get(i));
            }
            return this;
        }
        else{
            System.out.println("No es pot restar dos vectors de diferents mides");
            return this;
        }
    }

    public Vector multVectors(Vector u){
        if(u.vector.size() == this.vector.size()){
            for(int i = 0; i < this.vector.size(); i++){
                this.vector.set(i, this.vector.get(i) * u.vector.get(i));
            }
            return this;
        }
        else{
            System.out.println("No es pot multiplicar element per element dos vectors de diferents mides");
            return this;
        }
    }

    public Vector divVectors(Vector u){
        if(u.vector.size() == this.vector.size()){
            for(int i = 0; i < this.vector.size(); i++){
                this.vector.set(i, this.vector.get(i) / u.vector.get(i));
            }
            return this;
        }
        else{
            System.out.println("No es pot dividir element per element dos vectors de diferents mides");
            return this;
        }
    }

    public Vector multEscalar(double a){
        for(int i = 0; i < this.vector.size(); i++){
            this.vector.set(i, this.vector.get(i) * a);
        }
        return this;
    }

    public Vector divEscalar(double a){
        for(int i = 0; i < this.vector.size(); i++){
            this.vector.set(i, this.vector.get(i) / a);
        }
        return this;
    }

    public Vector sqrt_(){
        for(int i = 0; i < this.vector.size(); i++){
            this.vector.set(i, Math.sqrt(this.vector.get(i)));
        }
        return this;
    }

    public double prodPunt(Vector u){
        if(u.vector.size() == this.vector.size()){
            double result = 0;
            for(int i = 0; i < this.vector.size(); i++){
                result += u.vector.get(i) * this.vector.get(i);
            }
            return result;
        }

        else{
            System.out.println("No es pot fer el producte punt de dos vectors de diferents mides");
            System.out.println("Dim a_v: " + u.getDim() + "\tDim params: " + this.getDim());
            return 0;
        }
    }

    public double norma(){
        double result = 0;
        for(int i = 0; i < this.vector.size(); i++){
            result += this.vector.get(i) * this.vector.get(i);
        }
        result = Math.sqrt(result);
        return result;
    }

    @Override
    public String toString(){
        String vString = "(";
        for(int i = 0; i < this.vector.size(); i++){
            vString += this.vector.get(i);
            if(i < this.vector.size() - 1){
                vString += ", ";
            }
        }
        vString += ")";
        return vString;
    }

    public int getDim(){
        return this.vector.size();
    }

    public ArrayList<Double> getVector(){
        return this.vector;
    }

    public Vector augmented(){
        ArrayList<Double> newArray = new ArrayList<> (this.vector);
        newArray.add(1.0);
        Vector augmentedVector = new Vector(newArray);
        return augmentedVector;
    }

}
