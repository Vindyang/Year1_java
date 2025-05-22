import java.lang.reflect.*;

public class AppException extends RuntimeException {
    public AppException(String message) {
        super(message);
    }

    public AppException(String message, Throwable e) {
        super(message, e);
    }

        // Below is the test code to check if you have implemented AppException correctly
        public static void main(String[] args) {
            int tcNum = 1;
            {   // TC1
                System.out.printf("TC%d:Checking superclass%n", tcNum++);
                Class<?> superClass = AppException.class.getSuperclass();
                System.out.println("Expected:Pass");
                if (superClass.getName().equals("java.lang.RuntimeException")) {
                    System.out.println("Actual  :Pass");
                } else {
                    System.out.println("Actual  :Fail");
                }
                System.out.println();
            }
            {   // TC2
                System.out.printf("TC%d:Checking constructors%n", tcNum++);
                Constructor<?>[] constructors = AppException.class.getConstructors();
                int numPassed = 0;
                for (Constructor<?> c : constructors) {
                    if (c.getModifiers() != Modifier.PUBLIC) {
                        continue;
                    }
                    Class<?>[] params = c.getParameterTypes();
                    if (params.length == 1 && params[0].getName().equals("java.lang.String")) {
                        numPassed++;
                    } else if (params.length == 2
                            && params[0].getName().equals("java.lang.String")
                            && params[1].getName().equals("java.lang.Throwable")) {
                        numPassed++;
                    }
                }
                System.out.println("Expected:Pass");
                if (numPassed == 2 && constructors.length == 2) {
                    System.out.println("Actual  :Pass");
                } else {
                    System.out.println("Actual  :Fail");
                }
                System.out.println();
            }
            {   // TC3
                System.out.printf("TC%d:Checking fields inherited properly%n", tcNum++);
    
                String msg = "whatever";
                AppException e = new AppException(msg);
                boolean tcFailed = false;
                String actualMsg = e.getMessage();
                if (actualMsg != null && !actualMsg.equals(msg)) {
                    tcFailed = true;
                }
    
                String msg2 = "whatever";
                NullPointerException sampleException = new NullPointerException();
                AppException e2 = new AppException(msg2, sampleException);
                String actualMsg2 = e2.getMessage();
                Throwable actualCause = e2.getCause();
                if (actualMsg2 == null || !actualMsg2.equals(msg2)
                        || actualCause == null || actualCause != sampleException) {
                    tcFailed = true;
                }
                if (!tcFailed) {
                    System.out.println("Actual  :Pass");
                } else {
                    System.out.println("Actual  :Fail");
                }
                System.out.println();
            }
            {   // TC4
                System.out.printf("TC%d:Checking methods not inherited%n", tcNum++);
                Method[] methods = AppException.class.getDeclaredMethods();
                int count = 0;
                for (Method m : methods) {
                    if (!m.getName().equals("main")) {
                        count++;
                    }
                }
                if (count == 0) {
                    System.out.println("Actual  :Pass");
                } else {
                    System.out.println("Actual  :Fail");
                }
                System.out.println();
            }
            {   // TC5
                System.out.printf("TC%d:Checking fields not inherited%n", tcNum++);
                Field[] fields = AppException.class.getDeclaredFields();
                if (fields.length == 0) {
                    System.out.println("Actual  :Pass");
                } else {
                    System.out.println("Actual  :Fail");
                }
            }
            System.out.println();
        }
}
