package Lab3;

public class TestLearner {
   public static void main(String[] args){
    // - CREACIÓ DE DATASET - //
    int dim = 2;
    //Creació Record 1
    Vector v1 = new Vector(dim, 1.0);
    Record r1 = new Record(v1, 1.0);

    //Creació Record 2
    Vector v2 = new Vector(dim, 2.0);
    Record r2 = new Record(v2, 2.0);

    //Creació del dataset
    Dataset dataset = new Dataset(dim);

    // - AFEGIR RECORDS AL DATASET - //
    dataset.addRecord(r1);
    dataset.addRecord(r2);
    
    // - CALCULEM UN VECTOR AUGMENTAT - //
    Vector vAugmented = v1.augmented();
    System.out.println("Augmented vector: " + vAugmented.toString() + "\nDim: " + vAugmented.getDim());

    // - CREACIÓ MODEL - //
    Model model1 = new Model(dim);
    
    // - CALCULEM PREDICTION - //
    double prediction = model1.predict(dataset.getData().get(0).getInput());
    System.out.println("\nPrediction 1: " + prediction);

    // - COMPROVEM VALORS DELS PARÀMETRES DEL MODEL - //
    String params = model1.getParams().toString();
    System.out.println("\nModel 1 params: " + params);
    
    // - CREACIÓ ALGORITHM - //
    double lr = 0.001;
    double sc = 0.000001;
    Algorithm algorithm = new Algorithm(lr, sc);

    // - CALCULEM VECTOR GRADIENT - //
    Vector vGradient = algorithm.gradient(dataset, model1);

    // - COMPROVACIÓ DEL UPDATE I SOLVE - //
        //Comprovació d'un únic update
        model1.update(vGradient, lr);
        params = model1.getParams().toString();
        System.out.println("\nModel 1 params after one update: " + params);

        //Comprovació mitjançant solve
        Model model2 = algorithm.solve(dataset);
        params = model2.getParams().toString();
        System.out.println("Model 2 params after solve: " + params);

    // - CREACIÓ SUPERVISEDLEARNER - //
    SupervisedLearner sl = new SupervisedLearner(algorithm, dataset);
    System.out.println("\nInitial model: " + sl.toString());

    // - COMPROVACIÓ SOLVE A PARTIR DE SUPERVISEDLEARNER - //
    sl.solve();
    System.out.println("Current model (after solve): " + sl.toString());

    // - COMPROVACIÓ PREDICT - //
    prediction = sl.predict(dataset.getData().get(1).getInput());
    System.out.println("\nPrediction 2: " + prediction);

   }
}
