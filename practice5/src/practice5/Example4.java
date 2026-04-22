package practice5;

import java.util.*;

public class Example4
{
//    public static void main(String[] args)
//    {
//       double                 leftOperand, result, rightOperand;
//       String                 leftString, operator, rightString;
//       StringTokenizer        tokenizer;
//       Scanner in = new Scanner(System.in);
//       
//       
//       
//       tokenizer = new StringTokenizer(in.nextLine(), "+", true);
//
//       try
//       {
//          leftString   = tokenizer.nextToken();
//          operator     = tokenizer.nextToken();
//          rightString  = tokenizer.nextToken();
//
//          leftOperand  = Double.parseDouble(leftString);
//          rightOperand = Double.parseDouble(rightString);
//
//          if (operator.equals("+"))
//             result = leftOperand + rightOperand;
//          else
//             result = 0.0;
//
//          System.out.println("Result: " + result);
//       }
//       catch (NoSuchElementException nsee)
//       {
//          System.out.println("Invalid syntax");
//       }
//       catch (NumberFormatException nfe)
//       {
//          System.out.println("One or more operands is not a number");
//       }
//
//
//    }
//    
    
    public static void main(String[] args) {
    	double                 leftOperand, result, rightOperand;
    	String                 leftString, operator, rightString;
    	StringTokenizer        tokenizer;
    	
    	
    	Scanner sc  = new Scanner(System.in);
    	String input = sc.nextLine();
    	sc.close();
    	String[] list = input.trim().split("\\s+");
    	
    	
    	for(String x : list) {
    		tokenizer = new StringTokenizer(x, "+/-*", true);
    		
    		try
          {
             leftString   = tokenizer.nextToken();
             operator     = tokenizer.nextToken();
             rightString  = tokenizer.nextToken();
   
             
//             rightOperand = Double.parseDouble(rightString);
   
             
             try {
            	 leftOperand  = Double.parseDouble(leftString);
             }catch(NumberFormatException j) {
            	 System.out.println("not a number:" + leftString);
            	 continue;
             }
             
             
             try {
            	 rightOperand = Double.parseDouble(rightString);
             }catch(NumberFormatException j) {
            	 System.out.println("not a number:" + rightString);
            	 continue;
             }
             
             
             result = 0;
             if(operator.equals("+")) {
            	 result = leftOperand + rightOperand;
            	 System.out.println("Result: " + result);
             } else if(operator.equals("-")) {
            	 result = leftOperand - rightOperand;
            	 System.out.println("Result: " + result);
             } else if(operator.equals("*")) {
            	 result = leftOperand * rightOperand;
            	 System.out.println("Result: " + result);
             } else if(operator.equals("/")) {
            	 if(rightOperand == 0) {
            		 System.out.println("Divide by 0.");
         			continue;
            	 }
            		 result = leftOperand / rightOperand;
            			
            		 System.out.println("Result: " + result);

       
            	    
             } else{
            	 System.out.println("unknown operator: " + operator);
             }
          }catch (NoSuchElementException e) {
              System.out.println("Invalid syntax: " + x);
          } catch (ArithmeticException e) {
              System.out.println("Error in expression: " + x);
          }
    		
    	}
    	
    }
}
