package Lab4;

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

    @Override
    public Record transform(Record record){
        // Modifica el Input
        double x_i;
        for(int i = 0; i < this.dim; i++){
            x_i = (record.getInput().getVector().get(i) - this.mi.getVector().get(i)) / this.si.getVector().get(i);
            record.getInput().getVector().set(i, x_i);
        }

        // Modifica el Output
        double y_i = (record.getOutput() - this.mo) / this.so;
        record.setOutput(y_i);
        
        return record;
    }

    @Override
    public double output(double v){
        double result = v*this.so + this.mo;
        return result;
    }

}
