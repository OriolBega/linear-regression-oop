package Lab4;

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
        this.model = this.algorithm.solve(this.dataset);
    }

    public double predict(Vector v){
        Record tempRecord = new Record(v, 0.0);
        Record transformedRecord = this.dataset.transform(tempRecord);
        v = transformedRecord.getInput();

        double predict = this.model.predict(v);

        return this.dataset.output(predict);
    }

    public String toString(){
        String modelToString = this.model.getParams().toString();
        return modelToString;
    }

    public Dataset getDataset(){
        return this.dataset;
    }

}
