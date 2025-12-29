public abstract class Vehicle implements Servicable {
    protected int id;
    protected static int gen=1;
    protected String model;
    protected int year;
    protected double price;
    public Vehicle(String m,int y,double p){
        this.id=gen++;
        setModel(m);
        setYear(y);
        setPrice(p);
    }
    public void setModel(String m){
        if(m==null||m.isEmpty())throw new IllegalArgumentException();
        this.model=m;
    }
    public void setYear(int y){
        if(y<1886||y>2026)throw new IllegalArgumentException();
        this.year=y;
    }
    public void setPrice(double p){
        if(p<=0)throw new IllegalArgumentException();
        this.price=p;
    }
    public int getAge(int cur){return cur-year;}
    public abstract double calculateInsuranceFee();
    public String toString(){
        return "ID:"+id+" "+model+" ("+year+") Price:"+price;
    }
}