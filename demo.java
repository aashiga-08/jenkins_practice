class student{
    int roll;
    String name;
    student(int roll,String name){
        this.roll=roll;
        this.name=name;
    }
    void print(){
        System.out.println("Roll:"+roll+" Name"+name);
    }

}

public class demo{
     public static void main(String[] args) {
        student s1=new student(1,"A");
        student s2=new student(2,"b");
        s1.print();
        s2.print();

        
    }
}