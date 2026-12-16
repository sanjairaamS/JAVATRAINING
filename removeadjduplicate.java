public class removeadjduplicate {
    public static void main(String s) {
        StringBuilder result = new StringBuilder();
        String s = "abbaca";
        for(int i=0;i<s.length();i++){
            char current = s.charAt(i);
            int last_index = result.length()-1;
            if(( last_index)>=0 && result.charAt(last_index)==current){
                result.deletecharAt(last_index);
            }
            else{
                result.append(current);
            }
        }
        return result.toString();
    }

}