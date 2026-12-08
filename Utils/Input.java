package Utils;

import java.util.*;

public class Input {
    
    public static String _String(String inputString,Scanner sc){                      
            System.out.println(inputString);
            String inputValue = sc.nextLine();            
            return inputValue;        
    }

    public static String _String(Scanner sc){                
            String inputValue = sc.nextLine();    
            return inputValue;        
    }

    public static Integer _Integer(String inputString,Scanner sc){                    
        System.out.println(inputString);
        Integer inputValue = sc.nextInt();            
        return inputValue;
    }

    public static Integer _Integer(Scanner sc){        
        Integer inputValue = sc.nextInt();        
        return inputValue;        
    }

    public static void _ClearInputBuffer(Scanner sc){                                      
        sc.nextLine();                            
    }
}
