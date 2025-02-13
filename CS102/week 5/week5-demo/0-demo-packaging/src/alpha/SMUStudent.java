package alpha;

import beta.*;

//public -means for everyone
//protected - means same package or subclass
//default - means same package
//private - means only for this class
public class SMUStudent extends Student {
    public SMUStudent() {
        age = 4; //this.age = 4; //super.age = 4;
    }
}