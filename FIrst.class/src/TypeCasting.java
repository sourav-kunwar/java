public class TypeCasting {
    public static void main(String[] args) {
        //widening typecasting
        int typecase1 = 20;
        double mydouble = typecase1;
        //narrowing typecastoing
        double newdouble = 20.89;
        int newint = (int) newdouble;

        System.out.println(mydouble);
        System.out.println(newint);
    }
}
