package Java.JAVA_DSA;

import java.util.ArrayList;

public class _042_SubsequenceSubset {
    public static void main(String[] args) {
        subseq("", "abc");
        System.out.println(subseqRet("", "abc"));
        subseqAscii("", "abc");
    }

    static void subseq(String p, String up){
        if (up.isEmpty()){
            System.out.println(p);
            return;
        }

        char ch = up.charAt(0);

        //call two recurssion, either add of ignore
        subseq(p+ch, up.substring(1));
        subseq(p, up.substring(1));
    }

    static ArrayList<String> subseqRet(String p, String up){
        if (up.isEmpty()){
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }

        char ch = up.charAt(0);

        ArrayList<String> left = subseqRet(p+ch, up.substring(1));
        ArrayList<String> right = subseqRet(p, up.substring(1));

        left.addAll(right);
        return left;
    }

    //get ascii value
    /*
        char ch = 'a';
        System.out.println(ch + 0);
    */
    static void subseqAscii(String p, String up){
        if (up.isEmpty()){
            System.out.println(p);
            return;
        }

        char ch = up.charAt(0);

        subseqAscii( p + ch, up.substring(1));
        subseqAscii(p, up.substring(1));
        subseqAscii(p + (ch+0), up.substring(1));
    }
}

/*
    subset -> 
    [3, 5, 9] => subset can be, [3], [5], [9], [3, 5], [3, 9], [5, 9], [3, 5, 9]

    str = "abc"
    all the subsets: ["a", "b", "c", "ab", "ac", "bc", "abc"]

    ** This pattern of taking some elements and removing same is known as this subset patterns.

    subset -> for array
    subsequence -> for string
*/
