package Java.JAVA_DSA;

public class _041_Q1_Subsequence{
    public static void main(String[] args) {

        String str = "bazzah";
        removal(str, 0);
        System.out.println(newString);

        removal1(str, 0);
        System.out.println(newString1);

        skip("", str);
        System.out.println(skip(str));

        System.out.println(skipApple("bacapplecdah"));
        System.out.println(skipAppNotApple("appisnotapple"));

    }

    /*
    Approach:
    1. pass the answer string in argument -> can be passed to future calls
    2. Create the answer variable in function body -> use "new"
    */  

    // Ques: remove the all the a's from string
    static StringBuilder newString = new StringBuilder();  
    static void removal(String str, int index){
        if (index == str.length()){
            return;
        }
        if (str.charAt(index) != 'a'){
            newString.append(str.charAt(index));
        }      
        removal(str, index+1);
    }

    static StringBuilder newString1 = new StringBuilder();  
    static void removal1(String str, int index){
        if (index == str.length()){
            return;
        }
        removal1(str, index+1);
        if (str.charAt(index) != 'a'){
            newString1.append(str.charAt(index));
        }      
    }

    static void skip(String p, String up){
        if (up.isEmpty()){
            System.out.println(p);
            return;
        }

        char ch = up.charAt(0);

        if (ch == 'a'){
            skip(p, up.substring(1));
        }else {
            skip(p+ch, up.substring(1));
        }
    }

    static String skip(String up){
        if (up.isEmpty()){
            return "";
        }

        char ch = up.charAt(0);

        if (ch == 'a'){
            return skip(up.substring(1));
        }else {
            return ch + skip(up.substring(1));
        }
    }

    //skip the string
    static String skipApple(String up){
        if (up.isEmpty()){
            return "";
        }

        if (up.startsWith("apple")){
            return skipApple(up.substring(5));
        }else {
            return up.charAt(0) + skipApple(up.substring(1));
        }
    }

    static String skipAppNotApple(String up){
        if (up.isEmpty()){
            return "";
        }

        if (up.startsWith("app") && !up.startsWith("apple")){
            return skipAppNotApple(up.substring(3));
        }else {
            return up.charAt(0) + skipAppNotApple(up.substring(1));
        }
    }

}