// class castdemo{
//     public static void main(String args[]){
//         char c = 'A';
//         int i = c;
//         System.out.println(i);
//     }
// }


// class castdemo{
//     public static void main(String args[]){
//         int a = 257;
//         byte b = (byte) a;
//         System.out.println(b);
//     }
// }

// class test{
//     public static void main(String[] args) {
//         int a = 5, b=10;
//         System.out.println((a>b)?(a-b):(b-a));
//     }
// }

class test{
    int a = 5; //instance variable
    public static void main(String[] args) {
        test t1=new test();
        test t2 = new test();
        t1.a=10;
        System.out.println(t1.a);
        System.out.println(t2.a);
    }
}