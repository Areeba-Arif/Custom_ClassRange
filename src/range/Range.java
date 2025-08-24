package range;


public class Range{
    private final int start;            //final...once initialized in the constructor, the values cannot be changed.
    private final int step;
    private final int stop;

    // Constructor for a single stop value
    public Range(int stop){
        this.stop = stop;
        this.start = 0;         //start and step are by default  0 and 1
        this.step = 1;
    }
    // Constructor for start and  stop value
    public Range(int start , int stop){
        this.start = start;
        this.stop = stop;
        this.step = 1;
    }

    // Constructor for start ,stop & step value
    public Range(int start , int stop , int step){
        if(step==0){
            throw new IllegalArgumentException("Step can't be zero...");
        }
        this.start=start;
        this.stop=stop;
        this.step =step;
    }
    public int getStart(){
        return start;
    }
    public int getStep(){
        return step;
    }
    public int getStop(){
        return stop;
    }

    //Method to calculate the length of the range
    public int Length(){
        if(step>0){
            return Math.max(0 , (stop - start + step -1 )/step);
        }else if(step<0){
            return Math.max(0,(start - stop - step -1)/(-step));
        }else{
            throw new IllegalArgumentException("Step cannot be zero");
        }
    }
//method to get the value at index
    public int get(int i){
        if(i<0 || i>=Length()){
            throw new ArrayIndexOutOfBoundsException("index value must be greater than zero and less than the original length");
        }
        return start + i * step;
    }

    @Override
    public String toString() {
        StringBuilder rangeList = new StringBuilder("[");
        for(int i=0; i<Length(); i++){
            rangeList.append(get(i));
            if(i < Length()-1){
                rangeList.append(",");
            }
        }
        rangeList.append("]");
        return rangeList.toString()+ "---- Start:" + getStart() + " Stop:" + getStop() + " Step :" + getStep() +" ----";
    }


}
