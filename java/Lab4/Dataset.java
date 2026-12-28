package Lab4;

import java.util.ArrayList;

public abstract class Dataset {
    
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

    public abstract Record transform(Record record);

    public abstract double output(double d);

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
