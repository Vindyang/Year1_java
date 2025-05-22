/*
 *
 * Name:
 */

import java.io.*;
import java.util.*;

public class Utility {
    public static Map<String, List<Person>> load(String filename) throws FileNotFoundException, InvalidInfoException {
        Map<String, List<Person>> result = new HashMap<>();

        int count = 0;
        String name = "";

        try (Scanner sc = new Scanner(new File(filename))) {
            sc.nextLine();
            while (sc.hasNext()) {
                count++;
                // System.out.println(sc.nextLine());
                String line = sc.nextLine();
                Scanner lineSc = new Scanner(line);
                lineSc.useDelimiter(":");

                name = lineSc.next();
                int age = lineSc.nextInt();
                List<String> medicalCondition = new ArrayList<>();
                String mcString = lineSc.next();
                if (!mcString.equals("NA")) {
                    medicalCondition = Arrays.asList(mcString.split(","));
                }

                String school = "";
                if (age <= 18) {
                    school = lineSc.next();
                }

                String vaccineCentre = lineSc.next();
                String vaccine = lineSc.next();
                char shotType = lineSc.next().charAt(0);

                Person person = null;
                if (age <= 18) {
                    person = new Youth(name, age, medicalCondition, school, vaccineCentre, vaccine, shotType);
                } else {
                    person = new Adult(name, age, medicalCondition, vaccineCentre, vaccine, shotType, age >= 65);
                }

                List<Person> p = new ArrayList<>();
                if (result.containsKey(vaccineCentre)) {
                    p = result.get(vaccineCentre);
                }

                p.add(person);
                Collections.sort(p);
                result.put(vaccineCentre, p);
                lineSc.close();

                lineSc.close();
                // System.out.printf("Name: %s\n", name);
                // System.out.printf("age: %d %n", age);
                // System.out.printf("medicalCondition: %s %n", medicalCondition);
                // System.out.printf("school: %s %n", school);
                // System.out.printf("vaccineCentre: %s %n", vaccineCentre);
                // System.out.printf("vaccine: %s %n", vaccine);
                // System.out.printf("shotType: %c %n", shotType);
                // System.out.println("----------------------------------------");

            }
        } catch (FileNotFoundException e) {
            throw new InvalidInfoException("Missing file - " + filename);
        } catch (InputMismatchException e) {
            throw new InvalidInfoException(String.format("Missing information at Line %d - %s", count, name));
        }

        return result;
    }

    public static void main(String[] args) throws FileNotFoundException {
        try {
            Map<String, List<Person>> temp = load("testdata1.txt");
        } catch (InvalidInfoException e) {
            System.out.println(e);
        }
    }
}