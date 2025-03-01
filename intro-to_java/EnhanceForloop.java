class Student {
    int rollno;
    String name;
    int marks;
}

public class EnhanceForloop {
        public static void main(String[] args) {

            Student s1 = new Student();
            s1.rollno = 1;
            s1.name = "Navin";
            s1.marks = 88;
            
            Student s2 = new Student();
            s2.rollno = 2;
            s2.name = "Vindy";
            s2.marks = 98;

            Student s3 = new Student();
            s3.rollno = 3;
            s3.name = "Cindy";
            s3.marks = 78;

            Student students[] = new Student[3];
            students[0] = s1;
            students[1] = s2;
            students[2] = s3;

            for ( Student studs : students ) {
                System.out.println(studs.name + " : " + studs.marks);
            }

            // int nums[] = new int[4];

            // nums[0] = 4;
            // nums[1] = 8;
            // nums[2] = 3;
            // nums[3] = 9;

            // for ( int i = 0; i < nums.length; i++) {
            //     System.out.println(nums[i]);
            // }

            // for (int n : nums) {
            //     System.out.println(n);
            // }
        }
}
