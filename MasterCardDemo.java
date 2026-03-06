public class MasterCardDemo{
public static void main(String[] lol){
MasterCard m1=new MasterCard();
MasterCard m2=new MasterCard("Ahmed");
MasterCard m3=new MasterCard("Ali","BSSE");
MasterCard m4=new MasterCard("Anam","BSCS",4,300,false);
MasterCard m5=new MasterCard("Musa","BBA",5,790,true);
MasterCard m6=new MasterCard(m5);
m3.payfee(1000);
m6.deactivatecard();
m4.activatecard();
System.out.println(m1);
System.out.println(m2);
System.out.println(m3);
System.out.println(m4);
System.out.println(m5);
System.out.println(m6);
System.out.println("total cards issued = " + MasterCard.gettotalcards());
}
}



