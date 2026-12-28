package Lab2;

public class StandardizedDataset extends Dataset{
    
    private Vector mi;
    private Vector si;
    private double mo;
    private double so;

    public StandardizedDataset(int dim, Vector mi, Vector si, double mo, double so){
        super(dim);
        this.mi = mi;
        this.si = si;
        this.mo = mo;
        this.so = so;
    }

    public Record transform(Record record){
        // Modifica el Input
        double x_i;
        for(int i = 0; i < dim; i++){
            x_i = (record.getInput().getVector().get(i) - mi.getVector().get(i)) / si.getVector().get(i);
            record.getInput().getVector().set(i, x_i);
        }

        // Modifica el Output
        double y_i = (record.getOutput() - mo) / so;
        record.setOutput(y_i);
        
        return record;
    }

    public Vector getMeanInput(){
        return this.mi;
    }

    public Vector getStdInput(){
        return this.si;
    }

    public double getMeanOutput(){
        return this.mo;
    }

    public double getStdOutput(){
        return this.so;
    }

}
