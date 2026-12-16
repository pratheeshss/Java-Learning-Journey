public class stringreplace {
    public static void main(String[] args) {
        String str = "java java java";

        String  result1 = str.replace("java","python");
        String result2 = str.replaceFirst("java","python");
        String result3 = str.replaceAll("java","python");

        System.out.println(result1);
        System.out.println(result2);
        System.out.println(result3);
    }
    
}
 