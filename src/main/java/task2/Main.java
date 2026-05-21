package task2;

public class Main {

    public static void main(String[] args) {

        MyFunctional myFunctional = Integer::parseInt;

        MyFunctional myFunctional2 = (str)->{
            return Integer.parseInt(str);
        };
        System.out.println(strToInt("123", myFunctional));
    }

    public static Integer strToInt(String s,MyFunctional myFunctional){
        return myFunctional.function(s);
    }
}
