package Lab4;

import java.util.ArrayList;

public class GradientDescent extends Algorithm{
    
    private double stoppingCriterion;

    public GradientDescent(double lr, double sc){
        super(lr);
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

    @Override
    public Model solve(Dataset d){
        Model m = new Model(d.getDim());
        Vector vGradient = this.gradient(d, m);
        while(vGradient.norma() >= this.stoppingCriterion){
            m.update(vGradient, this.learningRate);
            vGradient = this.gradient(d, m);
        }

        return m;
    }

}
