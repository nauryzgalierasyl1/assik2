public class Bus extends Vehicle {
    private int cap;
    public Bus(String m,int y,double p,int c){
        super(m,y,p);
        this.cap=c;
    }
    public double calculateInsuranceFee(){
        return price*0.1+(cap*50);
    }
    public void performService(){
        System.out.println("Bus service done");
    }
    public int getServiceIntervalKm(){return 20000;}
    public String toString(){
        return super.toString()+", Cap:"+cap;
    }
}