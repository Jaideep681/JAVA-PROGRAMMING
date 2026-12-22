//Access Modifiers and Encapsulation Concept
class prac{
    public String str2="JAI0";
    private String str1="JAI1";
    protected String str3="";                        //Implementation in its sub-class
    int stringlength(String str){
        return str.length();
    }
    //Getter (Accessor) Method
    public String getstr1(){        //We can apply 'public' keyword or can't apply 'public', both result would be same
        return this.str1;           //By default, any variable/method is public
    }
    //Setter (Mutator) Method
    public void setstr1(String userstring){
        this.str1=userstring;
    }
}
class god extends prac{
    String str3="JAI2";
}
public class accessmodifiers{
    public static void main(String[] args) {
        prac pr=new prac();
        god g=new god();
        //System.out.println(pr.str1);
        System.out.println(pr.str2);
        System.out.println(pr.stringlength(pr.str2));
        System.out.println(pr.getstr1());
        pr.setstr1("JAIDEEP PAUL");
        System.out.println(pr.getstr1());
        System.out.println(g.str3);
    }
}