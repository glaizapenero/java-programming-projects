package com.glaiza.practice;

import java.util.Scanner;
import java.util.Scanner;

public class NumberingSystemConverter {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice;

        do {

            System.out.println("\n========================================");
            System.out.println("NUMBER SYSTEM CONVERSION LEARNING TOOL");
            System.out.println("       Laboratory Examination 2       ");            
            System.out.println("========================================");

            System.out.println("\nMENU");
            System.out.println("1. Convert a number");
            System.out.println("2. Exit");

            System.out.print("\nChoose an option: ");
            choice = sc.nextInt();

            switch(choice) {

                case 1:

                    sc.nextLine();

                    String value;
                    int sourceBase;
                    int destinationBase;

                    System.out.print("\nEnter value to convert: ");
                    value = sc.nextLine().toUpperCase();

                    System.out.print("Enter source base (2, 8, 10, 16): ");
                    sourceBase = sc.nextInt();

                    System.out.print("Enter destination base (2, 8, 10, 16): ");
                    destinationBase = sc.nextInt();

                    // VALIDATE BASES

                    if((sourceBase != 2 &&
                        sourceBase != 8 &&
                        sourceBase != 10 &&
                        sourceBase != 16)

                        ||

                       (destinationBase != 2 &&
                        destinationBase != 8 &&
                        destinationBase != 10 &&
                        destinationBase != 16)) {

                        System.out.println("\nERROR: Unsupported number system.");

                        break;
                    }

                    // SAME BASE CHECK

                    if(sourceBase == destinationBase) {

                        System.out.println("\nSource and destination bases are the same.");

                        break;
                    }

                    int decimalValue = 0;

                    boolean valid = true;

                    // =========================================
                    // SOURCE BASE TO DECIMAL
                    // =========================================

                    // BINARY TO DECIMAL

                    if(sourceBase == 2) {

                        System.out.println("\nConverting " + value + " from Binary (base 2) to Decimal (base 10):");

                        for(int i = 0; i < value.length(); i++) {

                            char ch = value.charAt(i);

                            if(ch != '0' && ch != '1') {

                                valid = false;
                                break;
                            }

                            int digit = ch - '0';

                            int power =
                                value.length() - 1 - i;

                            int result =
                                (int)(digit *
                                Math.pow(2, power));

                            System.out.println(
                                digit + " x 2^" +
                                power + " = " +
                                result
                            );

                            decimalValue += result;
                        }
                    }

                    // OCTAL TO DECIMAL

                    else if(sourceBase == 8) {

                        System.out.println(
                            "\nConverting " + value +
                            " from Octal (base 8) to Decimal (base 10):"
                        );

                        for(int i = 0; i < value.length(); i++) {

                            char ch = value.charAt(i);

                            if(ch < '0' || ch > '7') {

                                valid = false;
                                break;
                            }

                            int digit = ch - '0';

                            int power =
                                value.length() - 1 - i;

                            int result =
                                (int)(digit *
                                Math.pow(8, power));

                            System.out.println(
                                digit + " x 8^" +
                                power + " = " +
                                result
                            );

                            decimalValue += result;
                        }
                    }

                    // DECIMAL INPUT

                    else if(sourceBase == 10) {

                        for(int i = 0; i < value.length(); i++) {

                            char ch = value.charAt(i);

                            if(ch < '0' || ch > '9') {

                                valid = false;
                                break;
                            }
                        }

                        if(valid) {

                            decimalValue =
                                Integer.parseInt(value);
                        }
                    }

                    // HEXADECIMAL TO DECIMAL

                    else if(sourceBase == 16) {

                        System.out.println(
                            "\nConverting " + value +
                            " from Hexadecimal (base 16) to Decimal (base 10):"
                        );

                        for(int i = 0; i < value.length(); i++) {

                            char ch = value.charAt(i);

                            int digit;

                            if(ch >= '0' && ch <= '9') {

                                digit = ch - '0';

                            } else if(ch >= 'A' &&
                                      ch <= 'F') {

                                digit = ch - 'A' + 10;

                            } else {

                                valid = false;
                                break;
                            }

                            int power =
                                value.length() - 1 - i;

                            int result =
                                (int)(digit *
                                Math.pow(16, power));

                            System.out.println(
                                digit + " x 16^" +
                                power + " = " +
                                result
                            );

                            decimalValue += result;
                        }
                    }

                    // INVALID VALUE

                    if(!valid) {

                        System.out.println(
                            "\nERROR: Invalid input value."
                        );

                        break;
                    }

                    // =========================================
                    // DECIMAL TO DESTINATION BASE
                    // =========================================

                    String finalResult = "";

                    // DECIMAL TO BINARY

                    if(destinationBase == 2) {

                        System.out.println(
                            "\nConverting " + decimalValue +
                            " from Decimal (base 10) to Binary (base 2):\n"
                        );

                        int quotient = decimalValue;

                        int step = 1;

                        while(quotient > 0) {

                            int remainder = quotient % 2;

                            System.out.println(
                                "Step " + step + ": " +
                                quotient + " ÷ 2 = " +
                                (quotient / 2) +
                                ", remainder " +
                                remainder
                            );

                            finalResult =
                                remainder + finalResult;

                            quotient = quotient / 2;

                            step++;
                        }
                    }

                    // DECIMAL TO OCTAL

                    else if(destinationBase == 8) {

                        System.out.println(
                            "\nConverting " + decimalValue +
                            " from Decimal (base 10) to Octal (base 8):\n"
                        );

                        int quotient = decimalValue;

                        int step = 1;

                        while(quotient > 0) {

                            int remainder = quotient % 8;

                            System.out.println(
                                "Step " + step + ": " +
                                quotient + " ÷ 8 = " +
                                (quotient / 8) +
                                ", remainder " +
                                remainder
                            );

                            finalResult =
                                remainder + finalResult;

                            quotient = quotient / 8;

                            step++;
                        }
                    }

                    // DECIMAL TO DECIMAL

                    else if(destinationBase == 10) {

                        finalResult =
                            String.valueOf(decimalValue);
                    }

                    // DECIMAL TO HEXADECIMAL

                    else if(destinationBase == 16) {

                        System.out.println(
                            "\nConverting " + decimalValue +
                            " from Decimal (base 10) to Hexadecimal (base 16):\n"
                        );

                        char[] hexDigits = {
                            '0','1','2','3',
                            '4','5','6','7',
                            '8','9','A','B',
                            'C','D','E','F'
                        };

                        int quotient = decimalValue;

                        int step = 1;

                        while(quotient > 0) {

                            int remainder = quotient % 16;

                            System.out.println(
                                "Step " + step + ": " +
                                quotient + " ÷ 16 = " +
                                (quotient / 16) +
                                ", remainder " +
                                hexDigits[remainder]
                            );

                            finalResult =
                                hexDigits[remainder] +
                                finalResult;

                            quotient = quotient / 16;

                            step++;
                        }
                    }

                    // FINAL OUTPUT

                    System.out.println(
                        "\nConversion Result: " +
                        finalResult
                    );

                    break;

                case 2:

                    System.out.println(
                        "\nThank you for using the program."
                    );

                    break;

                default:

                    System.out.println(
                        "\nERROR: Invalid menu option."
                    );
            }

        } while(choice != 2);

        sc.close();
    }
}
