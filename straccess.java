public class straccess {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Java Program");

        sb.append("ming");
        System.out.println("append: "+sb);
        sb.insert(0,"/");
        System.out.println("inserted: "+sb);
        sb.delete(5,6);
        System.out.println("deleted: "+sb);
        sb.deleteCharAt(0);
        System.out.println("deletechar: "+sb);
        sb.replace(0,4,"JAVA");
        System.out.println("replaced: "+sb);
        sb.capacity();
        System.out.println("capacity: "+sb);
        sb.reverse();
        System.out.println("reversed: "+sb);
        sb.setCharAt(7, 'B');
        System.out.println("setchar: "+sb);
        sb.length();
        System.out.println("length: ");


    }
}
