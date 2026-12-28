package Lab3;

public class SupervisedLearner {
    
    private Algorithm algorithm;
    private Dataset dataset;
    private Model model;

    public SupervisedLearner(Algorithm a, Dataset d){
        this.algorithm = a;
        this.dataset = d;
        this.model = new Model(this.dataset.getDim());
    }

    public void solve(){
        this.model = this.algorithm.solve(dataset);
    }

    public double predict(Vector v){
        return this.model.predict(v);
    }

    public String toString(){
        String modelToString = this.model.getParams().toString();
        return modelToString;
    }

}
