import java.util.*;
public class FleetApp {
    List<Vehicle> list=new ArrayList<>();
    Scanner sc=new Scanner(System.in);
    public void run(){
        while(true){
            System.out.println("1.All 2.Car 3.Bus 4.Fees 5.Service 6.Exit");
            int c=sc.nextInt();sc.nextLine();
            if(c==1){
                if(list.isEmpty())System.out.println("Empty");
                for(Vehicle v:list)System.out.println(v);
            }else if(c==2||c==3){
                System.out.print("Model, Year, Price, Extra: ");
                String m=sc.nextLine();int y=sc.nextInt();double p=sc.nextDouble();
                if(c==2){int d=sc.nextInt();list.add(new Car(m,y,p,d));}
                else{int cap=sc.nextInt();list.add(new Bus(m,y,p,cap));}
            }else if(c==4){
                double total=0;
                for(Vehicle v:list)total+=v.calculateInsuranceFee();
                System.out.println("Total Fees:"+total);
            }else if(c==5){
                for(Vehicle v:list)v.performService();
            }else if(c==6)break;
        }
    }
    public static void main(String[] args){
        new FleetApp().run();
    }
}