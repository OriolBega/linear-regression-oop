package Lab2;

import java.util.ArrayList;

public class Dataset {
    
    protected int dim;
    protected ArrayList<Record> data;

    public Dataset(int dim){
        this.dim = dim;
        this.data = new ArrayList<Record>();
    }

    public int getDim(){
        return this.dim;
    }

    public ArrayList<Record> getData(){
        return this.data;
    }

    public void addRecord(Record record){
        this.data.add(record);
    }
/*
    public Vector meanInput(){
        Vector mi = new Vector(this.getDim(), 0.0);
        for(int i = 0; i < this.getDim(); i++){
            double temp = 0.0;
            
            for(int j = 0; j < this.data.size(); j++){
                temp += this.data.get(j).getInput().getElement(i);
            }
            
            temp /= this.data.size();
            mi.setElement(i, temp);
        }
        return mi;
    }
*/

    // Aquesta és una versió però sense haver de fer servir els mètodes auxiliars. Cal veure quina deixem i si està bé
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
            std_data.transform(this.data.get(i));
        }

        return std_data;
    }

    @Override
    public String toString(){
        String dataToString = "";
        for(int i = 0; i < this.data.size(); i++){
            dataToString += "Record " + (i+1) + ":\n";
            dataToString += "\t" + this.data.get(i).toString() + "\n";
        }

        return "Dim: " + this.dim + "\n" + dataToString;
    }

}
