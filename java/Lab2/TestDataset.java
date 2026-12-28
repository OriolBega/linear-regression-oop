package Lab2;

public class TestDataset {
    public static void main(String[] args) {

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
    
    String datasetString = dataset.toString();
    System.out.println(datasetString);

// - CÀLCUL MEAN INPUT - //
    Vector mi = dataset.meanInput();
    System.out.println("Mean Input = " + mi);
    
// - CÀLCUL STD INPUT - //
    Vector si = dataset.stdInput();
    System.out.println("Std Input = " + si);
    
// - CÀLCUL MEAN OUTPUT - //
    double mo = dataset.meanOutput();
    System.out.println("Mean Output = " + mo);
    
// - CÀLCUL STD OUTPUT - //
    double so = dataset.stdOutput();
    System.out.println("Std Output = " + so);
    
// - CREACIÓ STANDARDIZED DATASET - //
    StandardizedDataset sd1 = new StandardizedDataset(dim, mi, si, mo, so);
    System.out.println("\nSD1:\ndim = " + sd1.dim + "\nmi = " + sd1.getMeanInput().toString() + "\nsi = " + sd1.getStdInput().toString() + 
    "\nmo = " + sd1.getMeanOutput() + "\nso = " + sd1.getStdOutput() + "\n");

// - STANDARDIZED - //
    StandardizedDataset sd2 = dataset.standardize();
    System.out.println("SD2:\ndim = " + sd2.dim + "\nmi = " + sd2.getMeanInput().toString() + "\nsi = " + sd2.getStdInput().toString() + 
    "\nmo = " + sd2.getMeanOutput() + "\nso = " + sd2.getStdOutput() + "\n");
    String datasetString2 = dataset.toString();
    System.out.println(datasetString2);

    }
}
