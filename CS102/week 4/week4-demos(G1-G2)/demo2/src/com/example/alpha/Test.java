public class Test {
    public static void main(String[] args) {
        System.out.println("apple");
    }
}

/*
 * /Users/yeowleong/cs102(2025)/week4/demos
+ demo 1
    |- Test.classes

java Test
java -cp . Test

Demo 1
/Users/yeowleong/cs102(2025)/week4
java -cp demo1 Test --> Correct
java -cp ./demo1 Test

java -classpath <classpath value> <className>
java -cp <classpath value> <className>

java -cp demo1/Test 

Java classpath
-> used by java/javac
-> locate class files (*.class)

Demo 2
javac com/example/alpha/Test.java -> compile into class
java -cp "com/example/beta" Test --> orange

When a class is found, classpath values are sourced from left to right.
java -cp "com/example/beta:com/example/alpha" Test --> orange
java -cp "com/example/alpha:com/example/beta" Test --> apple

Before adding package com.example
javap com/example/alpha/Test.class -->
Compiled from "Test.java"
public class Test {
  public Test();
  public static void main(java.lang.String[]);
}

After adding package com.example
javac com/example/alpha/Test.java --> recompile
javap com/example/alpha/Test.class -->
Compiled from "Test.java"
public class com.example.Test {
  public com.example.Test();
  public static void main(java.lang.String[]);
}

(public class Test --> com.example.Test)
 */

 /*
  * Change into package com.example.alpha
javac com/example/alpha/Test.java --> recompile
javap -cp . com.example.alpha.Test -->
Compiled from "Test.java"
public class com.example.alpha.Test {
  public com.example.alpha.Test();
  public static void main(java.lang.String[]);
}
  */