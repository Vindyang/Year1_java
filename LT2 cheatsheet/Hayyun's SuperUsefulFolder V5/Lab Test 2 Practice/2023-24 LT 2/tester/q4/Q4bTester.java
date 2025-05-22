import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

public class Q4bTester {
    public static void main(String[] args) {
        int tcNum = 1;
        int total = 0;
        {
            int subTotal = 0;
            try {
                Class<?> superClass = AppException.class.getSuperclass();
                if (superClass.getName().equals("java.lang.RuntimeException")) {
                    subTotal += 2;
                    total += subTotal;
                } 
            } catch (Throwable e) {

            }
            System.out.printf("TC%d  :%2d/2%n", tcNum++, subTotal);
        }
        {
            int subTotal = 0;
            try {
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
                if (numPassed == 2 && constructors.length == 2) {
                    subTotal += 1;
                    total += subTotal;
                }
            } catch (Throwable e) {
            }
            System.out.printf("TC%d  :%2d/1%n", tcNum++, subTotal);
        }
        { // TC3
            int subTotal = 0;
            try {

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
                    subTotal += 1;
                    total += subTotal;
                }
            } catch (Throwable e) {
            }
            System.out.printf("TC%d  :%2d/1%n", tcNum++, subTotal);
        }
        { // TC4
            int subTotal = 0;
            try {
                Method[] methods = AppException.class.getDeclaredMethods();
                int count = 0;
                for (Method m : methods) {
                    if (!m.getName().equals("main")) {
                        count++;
                    }
                }
                if (count == 0) {
                    subTotal += 1;
                    total += subTotal;
                }
            } catch (Throwable e) {
            }
            System.out.printf("TC%d  :%2d/1%n", tcNum++, subTotal);
        }
        { // TC5
            int subTotal = 0;
            try {
                Field[] fields = AppException.class.getDeclaredFields();
                if (fields.length == 0) {
                    subTotal += 1;
                    total += subTotal;
                }
            } catch (Throwable e) {
            }
            System.out.printf("TC%d  :%2d/1%n", tcNum++, subTotal);
        }
        System.out.printf("Total:%2d/6%n", total);
    }
}
