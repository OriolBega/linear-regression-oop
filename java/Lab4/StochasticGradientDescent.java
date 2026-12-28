package Lab4;

import java.util.ArrayList;
import java.util.Random;

public class StochasticGradientDescent extends Algorithm{

    private int batchSize;
    private int iterations;
    private Random random;

    public StochasticGradientDescent(double lr, int bs, int it){
        super(lr);
        this.batchSize = bs;
        this.iterations = it;
        this.random = new Random();
    }

    public Vector stochasticGradient(Dataset d, Model m){
        int[] r = random.ints(0, d.getData().size()).distinct().limit(this.batchSize).toArray();

        double result = 0;
        Vector vResult = new Vector(d.getDim() + 1, 0.0);
        
        for(int i = 0; i < this.batchSize; i++){
            ArrayList<Double> newArray = new ArrayList<>(d.getData().get(r[i]).getInput().getVector());
            Vector xi = new Vector(newArray);

            result = m.predict(xi);
            result -= d.getData().get(r[i]).getOutput();

            xi = xi.augmented();
            xi.multEscalar(result);
            vResult.addVectors(xi);
        }

        vResult.divEscalar(this.batchSize);

        return vResult;
    }
    
    @Override
    public Model solve(Dataset d){
        Model m = new Model(d.getDim());
        Vector vSGradient = this.stochasticGradient(d, m);
        for(int i = 0; i < this.iterations; i++){
            m.update(vSGradient, this.learningRate);
            vSGradient = this.stochasticGradient(d, m);
        }

        return m;
    }
}
