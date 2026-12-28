package Lab3;

import java.util.ArrayList;

public class Algorithm {
    
    private double learningRate;
    private double stoppingCriterion;

    public Algorithm(double lr, double sc){
        this.learningRate = lr;
        this.stoppingCriterion = sc;
    }

    public Vector gradient(Dataset ds, Model m){
        double result = 0;
        Vector vResult = new Vector(ds.getDim() + 1, 0.0);

        for(int i = 0; i < ds.getData().size(); i++) {
            ArrayList<Double> newArray = new ArrayList<>(ds.getData().get(i).getInput().getVector());
            Vector xi = new Vector(newArray);

            result = m.predict(xi);
            result -= ds.getData().get(i).getOutput();

            xi = xi.augmented();
            xi.multEscalar(result);
            vResult.addVectors(xi);
        }

        vResult.divEscalar(ds.getData().size());

        return vResult;
    }

    public Model solve(Dataset d){
        Model m = new Model(d.getDim());
        Vector vGradient = this.gradient(d, m);
        while(vGradient.norma() >= stoppingCriterion){
            m.update(vGradient, learningRate);
            vGradient = this.gradient(d, m);
        }

        return m;
    }

}
