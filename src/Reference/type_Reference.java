package Reference;

public class type_Reference {
    public static void main(String[] args) {
//        int[] arr1={1,2,3,4};
//        int[] arr3={100,333,4444};
//        int[] arr4={1};
//        int[] arr5={1};
//        int[] arr8={1};
//
//        int[] arr2 =arr1;
//        arr4=arr1;
//        arr4=arr5;
//        arr2[0]=100;
////        System.out.println(arr1==arr2);
////        System.out.println(arr1.equals(arr2));
//        System.out.println(arr4[0]);
        Book b= new Book("book b",1);
        Book c= new Book("book c",2);
        Book d=c;

        System.out.println(b);
        System.out.println(c);
        System.out.println();
    }
}
