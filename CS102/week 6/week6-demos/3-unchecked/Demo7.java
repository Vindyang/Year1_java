/*
 * NumberFormatException
 * thrown when an attempt is made to convert an "inappropriate"
 * string to a numeric value
 */
public class Demo7 {
    public static void main(String[] args) {
        String s = "abc";
        System.out.println(Integer.parseInt(s));
    }
}
#week5  #inheritance #start_brain

https://pythontutor.com/visualize.html#code=interface%20Reproducible%20%7B%0A%20%20void%20reproduce%28%29%3B%0A%7D%0A%0Ainterface%20Vocal%20%7B%0A%20%20void%20makeNoise%28%29%3B%0A%7D%0A%0Ainterface%20Herbivoire%7B%0A%20%20void%20eat%28%29%3B%0A%7D%0A%0Aabstract%20class%20Life%20implements%20Reproducible%20%7B%0A%20%20public%20abstract%20void%20move%28%29%3B%0A%7D%0A%0Aabstract%20class%20Mammal%20extends%20Life%20implements%20Vocal%20%7B%0A%20%20public%20void%20reproduce%28%29%20%7B%0A%20%20%20%20System.out.println%28%22babies%22%29%3B%0A%20%20%7D%0A%20%20public%20void%20move%28%29%20%7B%0A%20%20%20%20System.out.println%28%22walk%22%29%3B%0A%20%20%7D%0A%20%20public%20void%20eat%28%29%20%7B%0A%20%20%20%20System.out.println%28%22munch%22%29%3B%0A%20%20%7D%0A%7D%0A%0Aclass%20Rabbit%20extends%20Mammal%20implements%20Herbivoire%20%7B%0A%20%20public%20void%20move%28%29%20%7B%0A%20%20%20%20System.out.println%28%22jump%22%29%3B%0A%20%20%7D%0A%20%20public%20void%20makeNoise%28%29%20%7B%0A%20%20%20%20System.out.println%28%22purr%22%29%3B%0A%20%20%7D%0A%7D%0A%0Apublic%20class%20MainClass%20%7B%0A%20%20public%20static%20void%20main%28String%5B%5D%20args%29%20%7B%0A%20%20%20%20Mammal%20mammal%20%3D%20new%20Rabbit%28%29%3B%20%20%20%20%0A%20%20%20%20%0A%20%20%20%20System.out.println%28%22--%20Life%20--%22%29%3B%0A%20%20%20%20Life%20life%3B%0A%20%20%20%20life%20%3D%20new%20Life%28%29%3B%0A%20%20%20%20life%20%3D%20mammal%3B%0A%20%20%20%20life.reproduce%28%29%3B%0A%20%20%20%20life.move%28%29%3B%0A%20%20%20%20life.makeNoise%28%29%3B%0A%20%20%20%20life.eat%28%29%3B%0A%0A%20%20%20%20System.out.println%28%22--%20Vocal%20--%22%29%3B%0A%20%20%20%20Vocal%20vocal%3B%0A%20%20%20%20vocal%20%3D%20life%3B%0A%20%20%20%20vocal%20%3D%20mammal%3B%0A%20%20%20%20%0A%20%20%20%20vocal.reproduce%28%29%3B%0A%20%20%20%20vocal.move%28%29%3B%0A%20%20%20%20vocal.makeNoise%28%29%3B%0A%20%20%20%20vocal.eat%28%29%3B%0A%0A%20%20%20%20System.out.println%28%22--%20Mammal%20--%22%29%3B%0A%20%20%20%20mammal%20%3D%20life%0A%20%20%20%20mammal.reproduce%28%29%3B%0A%20%20%20%20mammal.move%28%29%3B%0A%20%20%20%20mammal.makeNoise%28%29%3B%0A%20%20%20%20mammal.eat%28%29%3B%0A%20%20%7D%0A%7D&py=java

Q1. Take a look at this code snippet. 
Without compiling and running the code, 
1. Comment out the minimal number of lines in the main() to remove compilation errors.
2. After that, ask yourself what the output is.

The answer is here.