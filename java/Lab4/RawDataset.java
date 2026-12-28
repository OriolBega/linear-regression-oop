package Lab4;

public class RawDataset extends Dataset{
    
    public RawDataset(int dim){
        super(dim);
    }

    public Vector meanInput(){
        Vector mi = new Vector(this.getDim(), 0.0);
        for(int i = 0; i < this.data.size(); i++){
            mi.addVectors(this.data.get(i).getInput());
        }
        mi.divEscalar(this.data.size());
        return mi;
    }

    public Vector stdInput(){
        Vector si = new Vector(this.getDim(), 0.0);
        Vector mean = this.meanInput();
        for(int i = 0; i < this.getDim(); i++){
            for(int j = 0; j <  this.data.size(); j++){
                double temp = this.data.get(j).getInput().getVector().get(i) - mean.getVector().get(i);
                temp *= temp;
                si.getVector().set(i, si.getVector().get(i) + temp);
            }
        }
        si.divEscalar(this.data.size());
        si.sqrt_();

        return si;
    }

    public double meanOutput(){
        double mo = 0.0;
        for(int i = 0; i < this.data.size(); i++){
            mo += this.data.get(i).getOutput();
        }
        mo /= this.data.size();
        return mo;
    }

    public double stdOutput(){
        double so = 0.0;
        double mean = this.meanOutput();
        for(int i = 0; i < this.data.size(); i++){
            double temp = this.data.get(i).getOutput() - mean;
            temp *= temp;
            so += temp;
        }
        so /= this.data.size();
        so = Math.sqrt(so);
        return so;
    }

    public StandardizedDataset standardize(){
        Vector mi = this.meanInput();
        Vector si = this.stdInput();
        double mo = this.meanOutput();
        double so = this.stdOutput();

        StandardizedDataset std_data = new StandardizedDataset(this.dim, mi, si, mo, so);

        for(int i = 0; i < this.data.size(); i++){
            std_data.addRecord(std_data.transform(this.data.get(i)));
        }

        return std_data;
    }

    @Override
    public Record transform(Record record){
        return record;
    }

    @Override
    public double output(double d){
        return d;
    }

}
