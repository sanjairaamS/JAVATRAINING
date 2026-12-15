public class strarr {
    public static void main(String[] args) {
        String str = "python,java,c++";
        System.out.println(str);
        String[] arr= str.split(",");
        for (int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }
    }
    
}
