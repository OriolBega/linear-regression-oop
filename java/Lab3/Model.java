package Lab3;

public class Model {

    private Vector params;

    public Model(int dim){
        this.params = new Vector(dim + 1, 0.0);
    }

    public Vector getParams(){
        return this.params;
    }

    public double predict(Vector v){
        Vector a_v = v.augmented();
        double result = this.params.prodPunt(a_v);
        return result;
    }

    public void update(Vector vectorGradient, double rate){
        Vector vectorUpdate = vectorGradient.multEscalar(rate);
        this.params = this.params.subVectors(vectorUpdate);
    }
    
}
