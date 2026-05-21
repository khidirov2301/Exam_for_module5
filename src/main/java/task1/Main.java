package task1;

public class Main {
    public static void main(String[] args) {
        int[] array = {1,2,3,4,5,6};
        MyTest<Integer> myTest = (num)->{
            return num % 2 == 0;
        };
        System.out.println(sumNum(array, myTest));

        String[] strings = {"Java","Python","JavaScript"};
        MyTest<String> myTest2 = (str-> str.length() > 4);
        longStr(strings,myTest2);
    }

    public static Integer sumNum(int[] array,MyTest<Integer> myTest){
        int sum = 0;
        for (int i = 0; i < array.length; i++) {
            if (myTest.test(array[i])){
                sum += array[i];
            }
        }
        return sum;
    }

    public static void longStr(String[] array, MyTest<String> myTest){
        for (int i = 0; i < array.length; i++) {
            if (myTest.test(array[i])){
                System.out.println(array[i]);
            }

        }
    }


}
