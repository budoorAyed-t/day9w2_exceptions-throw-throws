import java.util.InputMismatchException;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
        static Scanner input = new Scanner(System.in);
        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);

            //1. Write a Java program to print the sum (addition), multiply, subtract, divide and remainder of
            //two numbers , takes two numbers as input
            System.out.println("Calculate and print addition, multiply, subtract, divide and remainder of two numbers");
            try {
                System.out.print("Enter 1st number: ");
                int fn = input.nextInt();
                System.out.print("Enter 2nd number: ");
                int sn = input.nextInt();
                System.out.printf("%d + %d = %d\n%d - %d = %d\n%d x %d = %d\n%d / %d = %d\n%d mod %d = %d\n",
                        fn, sn, fn + sn, fn, sn, fn - sn, fn, sn, fn * sn, fn, sn, fn / sn, fn, sn, fn % sn);
            } catch (InputMismatchException e) {
                input.nextLine();
                System.out.println("Invalid input. Accepts only integer number.");
            }

            //2. Write a Java program that takes a number as input and prints its multiplication table up to 10.
            System.out.println("\nDisplay multiplication table of a number");
            try {
                System.out.print("Enter a number: ");
                int tableNum = input.nextInt();
                if (tableNum <= 0){
                    throw new Exception();
                }
                for (int i = 1; i <= 10; i++) {
                    System.out.println(tableNum + " x " + i + " = " + tableNum * i);
                }
            } catch (Exception e) {
                input.nextLine();
                System.out.println("Invalid input. Accepts only positive integer number.");
            }

            //3. Write a Java program to print the area and perimeter of a circle.
            System.out.println("\nPrint the area and perimeter of a circle");
            try {
                System.out.print("Radius: ");
                double radius = input.nextDouble();
                if (radius <= 0){
                    throw new Exception();
                }
                System.out.println("Perimeter is = " + 2 * Math.PI * radius);
                System.out.println("Area is = " + Math.PI * (radius * radius));
            } catch (Exception e) {
                input.nextLine();
                System.out.println("Invalid input. Accepts only positive number.");
            }

            //4. Java program to find out the average of a set of integers
            System.out.println("\nThe average of a set of integers");
            try {
                System.out.print("Enter the count of numbers: ");
                int count = input.nextInt();
                if (count <= 0){
                    throw new Exception();
                }
                int integerSum = 0;
                int integer;
                for (int i = 1; i <= count; i++) {
                    System.out.print("Enter an integer: ");
                    integer = input.nextInt();
                    integerSum += integer;
                }
                double average = (double) integerSum / count;
                System.out.println("The average is: " + average);
            } catch (Exception e) {
                input.nextLine();
                System.out.println("Invalid input. Accepts only positive integer number.");
            }

            //5. Write a Java program that accepts three integers as input, adds the first two integers
            //together, and then determines whether the sum is equal to the third integer.
            System.out.println("\nCompare between the sum of two integers and the third integer");
            try {
                System.out.print("Enter the first integer: ");
                int fin = input.nextInt();
                System.out.print("Enter the second integer: ");
                int sen = input.nextInt();
                System.out.print("Enter the third integer: ");
                int thn = input.nextInt();
                System.out.println("The result is: " + ((fin + sen) == thn));
            }catch (InputMismatchException e){
                input.nextLine();
                System.out.println("Invalid input. Accepts only integer number.");
            }

            //6. Write a Java program to reverse a word.
            System.out.println("\nReverse a word");
            System.out.print("Input a word: ");
            String word = input.next();
            System.out.print("Reverse word :");
            for (int i = word.length()-1 ; i >= 0; i--) {
                System.out.print(word.charAt(i));
            }
            System.out.println(" ");

            //7 -  Java program to check whether the given number is even or odd
            System.out.println("\nCheck if a number is even or odd");
            try {
                System.out.print("Enter a number: ");
                int num = input.nextInt();
                if (num % 2 == 0) {
                    System.out.println("The number is Even.");
                } else {
                    System.out.println("The number is Odd.");
                }
            }catch (InputMismatchException e){
                input.nextLine();
                System.out.println("Invalid input. Accepts only integer number.");
            }

            //8 - Java program to convert the temperature in Centigrade to Fahrenheit
            System.out.println("\nConvert the temperature in Centigrade to Fahrenheit");
            try {
                System.out.print("Enter temperature in Centigrade: ");
                int Ctem = input.nextInt();
                System.out.println("Temperature in Fahrenheit is: " + (Ctem * 1.8 + 32));
            }catch (InputMismatchException e){
                input.nextLine();
                System.out.println("Invalid input. Accepts only integer number.");
            }

            //9.Write a Java program that takes a string and a number from the user,then prints the
            //character in the given index.
            System.out.println("\nPrint the character in a given index of a string");
            System.out.print("Input a string: ");
            String str = input.next();
            str += input.nextLine();
            try {
                System.out.print("Input a number: ");
                int indNum = input.nextInt();
                isValid_indexValue(indNum);
                System.out.println(str.charAt(indNum));
            }catch (InputMismatchException e){
                input.nextLine();
                System.out.println("Invalid input. Accepts only integer number.");
            }
            catch (Exception e) {
                System.out.println(e.getMessage());
            }

            //10. Write a Java program to print the area and perimeter of a rectangle.
            System.out.println("\nPrint the area and perimeter of a rectangle");
            try {
                System.out.print("Width = ");
                double width = input.nextDouble();
                if (width <= 0){
                    throw new Exception();
                }
                System.out.print("Height = ");
                double height = input.nextDouble();
                if (height <= 0){
                    throw new Exception();
                }
                double area = width * height;
                double perimeter = 2 * (width + height);
                System.out.println("Area is " + width + " * " + height + " = " + area);
                System.out.println("Perimeter is 2 * (" + width + " + " + height + ") = " + perimeter);
            }catch (Exception e){
                input.nextLine();
                System.out.println("Invalid input. Accepts only positive integer number.");
            }

            //11. Write a Java program to compare two numbers.
            System.out.println("\nCompare between two integers");
            try {
                System.out.print("Input first integer: ");
                int firIn = input.nextInt();
                System.out.print("Input second integer: ");
                int secIn = input.nextInt();
                if (firIn > secIn) {
                    System.out.println(firIn + "!=" + secIn);
                    System.out.println(firIn + ">" + secIn);
                    System.out.println(firIn + ">=" + secIn);
                } else if (firIn < secIn) {
                    System.out.println(firIn + "!=" + secIn);
                    System.out.println(firIn + "<" + secIn);
                    System.out.println(firIn + "<=" + secIn);
                } else {
                    System.out.println(firIn + "==" + secIn);
                    System.out.println(firIn + "<=" + secIn);
                    System.out.println(firIn + ">=" + secIn);
                }
            }catch (InputMismatchException e){
                input.nextLine();
                System.out.println("Invalid input. Accepts only integer number.");
            }

            //12. Write a Java program to convert seconds to hours, minutes and seconds.
            System.out.println("\nConvert seconds to hours, minutes and seconds");
            try {
                System.out.print("Input seconds: ");
                int sec = input.nextInt();
                if (sec <= 0){
                    throw new Exception("Invalid input. Accepts only positive integer number.");
                }
                if (sec > 86400){
                    throw new Exception("Exceed maximum number of seconds accepted (Seconds in a full day).");
                }
                int hours = sec / 3600;
                int minutes = (sec % 3600) / 60;
                int seconds = sec % 60;
                System.out.printf("%d:%d:%d\n", hours, minutes, seconds);
            }catch (InputMismatchException e){
                input.nextLine();
                System.out.println("Invalid input. Accepts only positive integer number.");
            }
            catch (Exception e){
                System.out.println(e.getMessage());
            }

            //13. Write a Java program that accepts four integers from the user and prints equal if all
            //four are equal, and not equal otherwise.
            System.out.println("\nCompare between four numbers");
            try {
                System.out.print("Input first number: ");
                int firNum = input.nextInt();
                System.out.print("Input second number: ");
                int secNum = input.nextInt();
                System.out.print("Input third number: ");
                int thiNum = input.nextInt();
                System.out.print("Input fourth number: ");
                int fourNum = input.nextInt();
                if (firNum == secNum && secNum == thiNum && thiNum == fourNum) {
                    System.out.println("Numbers are equal!");
                } else {
                    System.out.println("Numbers are not equal!");
                }
            }catch (InputMismatchException e){
                input.nextLine();
                System.out.println("Invalid input. Accepts only integer number.");
            }

            //14. Write a Java program that reads an integer and check whether it is negative, zero, or
            //positive.
            //Test Data Input a number: 7 Expected Output :
            //Number is positive
            System.out.println("\nCheck if a number is positive, negative, or zero");
            try {
                System.out.print("Input a number: ");
                int checkNum = input.nextInt();
                if (checkNum > 0) {
                    System.out.println("Number is positive.");
                } else if (checkNum < 0) {
                    System.out.println("Number is negative.");
                } else {
                    System.out.println("Number is zero.");
                }
            } catch (InputMismatchException e){
                input.nextLine();
                System.out.println("Invalid input. Accepts only integer number.");
            }

            //15.Write a program to enter the numbers till the user wants and at the end it
            //should display the count of positive, negative and zeros entered  (End loop use -1 ,
            //Don’t count -1).
            System.out.println("\nCounter of positive, negative and zeros numbers, enter -1 to quit");
            int posCounter = 0;
            int negCounter = 0;
            int zeroCounter = 0;
            System.out.println("Input number: ");
            int numb = 0;
            do{
                try {
                    numb = input.nextInt();
                    if (numb > 0) {
                        posCounter++;
                    } else if (numb < 0 && numb != -1) {
                        negCounter++;
                    } else if (numb == 0) {
                        zeroCounter++;
                    }
                }catch(InputMismatchException e){
                    input.nextLine();
                    System.out.println("Invalid input. Accepts only integer number.");
                }
            }while (numb != -1);
            System.out.println(posCounter + " positives\n" + zeroCounter + " zeros\n" + negCounter + " negatives");

            //16 - Write a program that prompts the user to input an integer and then outputs the
            //number with the digits reversed.
            System.out.println("\nReverse number digits");
            String revNumber = "";
            try {
                System.out.print("Input a number: ");
                int reNum = input.nextInt();
                String intToStr = String.valueOf(reNum);
                revNumber = "";
                System.out.print("Reverse number: ");
                for (int i = intToStr.length() - 1; i >= 0; i--) {
                    revNumber += intToStr.charAt(i);
                }
                int strToInt = Integer.parseInt(revNumber);
                System.out.println(strToInt);
            } catch (InputMismatchException e) {
                input.nextLine();
                System.out.println("Invalid input. Accepts only positive integer number.");
            }

            //17 - Write a program to enter the numbers till the user wants and at the end the
            //program should display the largest and smallest numbers entered.
            System.out.println("\nThe largest and smallest number of a set of numbers, enter \"End\" to quit");
            int comNum; // comNum = comparison number
            int largest = 0;
            int smallest = 0;
            boolean stop = false;
            boolean larIsNull = true;
            boolean smIsNull = true;
            do {
                try {
                    System.out.print("Input a number: ");
                    String inp = input.next();
                    if (inp.equalsIgnoreCase("end")) {
                        stop = true;
                    } else if (!digits(inp)){
                        throw new Exception("Invalid input. Accepts only integer value.");
                    }
                    else{
                        comNum = Integer.parseInt(inp);
                        if (larIsNull) {
                            largest = comNum; //the first number is always the largest
                            larIsNull = false;
                        } else if (smIsNull && comNum > largest) {
                            smallest = largest;
                            largest = comNum;
                            smIsNull = false;
                        } else if (smIsNull && comNum < largest) {
                            smallest = comNum;
                            smIsNull = false;
                        } else if (comNum > largest) {
                            largest = comNum;
                        } else if (comNum < smallest) {
                            smallest = comNum;
                        }
                    }
                } catch (Exception e) {
                    System.out.println(e.getMessage());
                }
            } while (!stop);
            if (!larIsNull){
                System.out.println("The large number: " + largest);
            }
            if (!smIsNull){
                System.out.println("The small number: " + smallest);
            }

            //18 - Determine and print the number of times the character ‘a’ appears in the input
            //entered by the user.
            System.out.println("\nCount the number of times the character ‘a’ appears in a string");
            System.out.print("Input a string: ");
            String strCount = input.next();
            strCount += input.nextLine();
            int aCounter = 0;
            for (int i = 0 ; i <= strCount.length()-1; i++) {
                if (strCount.charAt(i) == 'a' || strCount.charAt(i) == 'A'){
                    aCounter++;
                }
            }
            System.out.print("Number of a's: " + aCounter);

        }
        static void isValid_indexValue(int x) throws Exception{
            if (x < 0){
                throw new Exception ("Negative number is not a valid value for index.");
            }
        }
        static boolean digits(String str){
            for (int i = 0; i < str.length(); i++){
                if (Character.isLetter(str.charAt(i))){
                    return false;
                }
            }
            return true;
        }


    }

