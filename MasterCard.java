public class MasterCard{
private static int counter;
private static final String PREFIX="LIB-";
private String cardno;
private String studentname;
private String department;
private int semester;
private double feepaid;
private boolean active;
private static String generatecardno(){
counter++;
return PREFIX + String.format("%4d",counter);}
public static int gettotalcards(){
return counter;}
MasterCard(){
this.cardno=generatecardno();
this.studentname="Unknown";
this.department="BSSE";
this.semester=1;
this.feepaid=0;
this.active=true;
}
MasterCard(String studentname){
this.cardno=generatecardno();
this.studentname=studentname;
this.department="BSSE";
this.semester=1;
this.feepaid=0;
this.active=true;
}
MasterCard(String studentname,String department){
this.cardno=generatecardno();
this.studentname=studentname;
this.department=department;
this.semester=1;
this.feepaid=0;
this.active=true;
}
MasterCard(String studentname, String department,int semester,double feepaid,boolean active){
this.cardno=generatecardno();
this.studentname=studentname;
this.department=department;
this.semester=semester;
this.feepaid=feepaid;
this.active=active;
}
MasterCard(MasterCard copy){
this.cardno=generatecardno();
this.studentname=copy.studentname;
this.department=copy.department;
this.semester=copy.semester;
this.feepaid=copy.feepaid;
this.active=copy.active;
}
public void deactivatecard(){
active=false;
}
public void activatecard(){
active=true;
}
public void payfee(double amount){
if(amount>0){
feepaid=feepaid+amount;}
else{
System.out.println("negative numbers not allowed");
}
}
public String toString(){
return cardno + "|" + studentname + "|" + department + "|fee" + feepaid + "|active" + active;
}
}