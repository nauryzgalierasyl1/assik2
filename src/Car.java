public class Car extends Vehicle {
    private int doors;
    public Car(String m,int y,double p,int d){
        super(m,y,p);
        this.doors=d;
    }
    public double calculateInsuranceFee(){
        return price*0.05+(getAge(2025)*100);
    }
    public void performService(){
        System.out.println("Car service done");
    }
    public int getServiceIntervalKm(){return 10000;}
    public String toString(){
        return super.toString()+", Doors:"+doors;
    }
}