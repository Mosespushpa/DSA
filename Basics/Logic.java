import java.io.*;
import java.util.*;

class Logic{
    
    public static boolean Vote(int age){
        if(age >= 18) return true;
        return false;
    }

    public static boolean Senior(int age, String gender){
        String gen  = gender.toLowerCase();
        System.out.println(age+"\n"+gen);

        if((("f".equals(gen) || "female".equals(gen))&& age >= 58) ||(("m".equals(gen) || "male".equals(gen)) && age >= 60) ){
                System.out.println(age+"\n"+gen);
                return true;
            }
        return false;
    }
}