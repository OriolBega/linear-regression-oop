package Lab4;

public class TestLearner {
   public static void main(String[] args){

    // - CREACIÓ DE DATASETS - //
    int dim = 2;
    int datasetSize = 50;

    RawDataset rDataset = new RawDataset(dim);
    
    for(int i = 0; i < datasetSize; i++){
        Vector v = new Vector(dim, (double)i);
        Record r = new Record(v, (double)i);
        rDataset.addRecord(r);
    }

    StandardizedDataset sDataset = rDataset.standardize();
    
    // - CREACIÓ ALGORITHMS - //
    double lr1 = 0.001;
    double sc = 0.000001;
    GradientDescent algorithmGD = new GradientDescent(lr1, sc);

    double lr2 = 0.0007;
    int bs = 5;
    int it = 5000;
    StochasticGradientDescent algorithmSGD = new StochasticGradientDescent(lr2, bs, it);

    // - CREACIÓ SUPERVISEDLEARNER - //
    SupervisedLearner sl1 = new SupervisedLearner(algorithmGD, rDataset);
    SupervisedLearner sl2 = new SupervisedLearner(algorithmGD, sDataset);
    SupervisedLearner sl3 = new SupervisedLearner(algorithmSGD, rDataset);
    SupervisedLearner sl4 = new SupervisedLearner(algorithmSGD, sDataset);

    // - COMPROVACIÓ SOLVE A PARTIR DE SUPERVISEDLEARNER - //
    sl1.solve();
    sl2.solve();
    sl3.solve();
    sl4.solve();
    
    System.out.println("Final model GD with Raw Dataset: " + sl1.toString() + "\nFinal model GD with Standardized: " + sl2.toString() + 
    "\nFinal model SGD with Raw Dataset: " + sl3.toString() + "\nFinal model SGD with Standardized: " + sl4.toString());

   }
}
