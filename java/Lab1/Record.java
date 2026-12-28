package Lab1;

public class Record {

    private Vector input;
    private double output;

    public Record(Vector input, double output){
        this.input = input;
        this.output = output;
    }

    public Vector getInput(){
        return input;
    }

    public double getOutput(){
        return output;
    }

    public void setOutput(double value){
        this.output = value;
    }

    @Override
    public String toString(){
        String inputToString = this.input.toString();
        return "Input: " + inputToString + ", Output: " + this.output;
    }
    
}
