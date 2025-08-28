public class exceptionhandling {
//        public static void main(String[] args) {
//            try {
//                int a = 10;
//                int b = 0;
//                int result = a / b;
//                System.out.println("Result: " + result);
//            } catch (ArithmeticException e) {
//                System.out.println("Error: Division by zero is not allowed!");
//            }
//        }



//        public static void main(String[] args) {
//            try {
//                String str = null;
//                System.out.println(str.length());
//                int result = 10 / 0;
//            }
//            catch (ArithmeticException e) {
//                System.out.println("Arithmetic Exception: Cannot divide by zero.");
//            }
//            catch (NullPointerException e) {
//                System.out.println("Null Pointer Exception: String is null.");
//            }
//            catch (Exception e) {
//                System.out.println("General Exception: " + e.getMessage());
//            }
//        }
//    }


//        public static void main(String[] args) {
//            try {
//                // Outer try
//                int[] arr = {1, 2, 3};
//
//                try {
//                    // Inner try
//                    int result = 10 / 0; //
//                    System.out.println("Result: " + result);
//                } catch (ArithmeticException e) {
//                    System.out.println("Inner Catch: Division by zero.");
//                }
//
//                System.out.println("Array element: " + arr[5]);
//
//            } catch (ArrayIndexOutOfBoundsException e) {
//                System.out.println("Outer Catch: Array index is out of bounds.");
//            }
//        }
//    }




        public static void main(String[] args) {
            try {
                int a = 10, b = 0;
                int result = a / b;
                System.out.println("Result: " + result);
            } catch (ArithmeticException e) {
                System.out.println("Caught Exception: Division by zero.");
            } finally {
                System.out.println("Finally block always executes!");
            }

            try {
                int result = 10 / 2;
                System.out.println("Result: " + result);
            } catch (Exception e) {
                System.out.println("Exception caught.");
            } finally {
                System.out.println("Finally block executes again!");
            }
        }
    }

