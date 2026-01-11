import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Hello, World!");

        int age = 17;
        if (age >= 18) {
            System.out.println("Если возраст человека равен " + age + ", то он совершеннолетний");
        } else {
            System.out.println("Если возраст человека равен " + age + ", то он не достиг совершеннолетия, нужно немного подождать");
        }


        System.out.println("Задание 2");
        int temperature = 9;
        if (temperature < 5) {
            System.out.println("На улице " + temperature + " градусов, нужно надеть шапку");
        } else {
            System.out.println("На улице " + temperature + " градусов, можно идти без шапки");
        }


        System.out.println("Задание 3");
        int speed = 61;
        if (speed > 60) {
            System.out.println("Если скорость " + speed + ", то придется заплатить штраф.");
        } else {
            System.out.println("Если скорость " + speed + ", то можно ездить спокойно.");
        }


        System.out.println("Задача 4");
        int years = 10;
        if (years >= 2 && years <= 6) {
            System.out.println("Если возраст человека равен " + years + ", то ему нужно ходить в детский сад");
        } else if (years >= 7 && years <= 17) {
            System.out.println("Если возраст человека равен " + years + ", то ему нужно ходить в школу");
        } else if (years >= 18 && years <= 24) {
            System.out.println("Если возраст человека равен " + years + ", то его место в университете");
        } else {
            System.out.println("Если возраст человека равен " + years + ", то ему пора ходить на работу");

        }
           System.out.println(" Задание 5");
            int kid = 15;
            if (kid < 5) {
                System.out.println("Если возраст ребенка равен " + kid + ", то ему нельзя кататься на аттракционе.");
            } else if (kid <= 14) {
                System.out.println("Если возраст ребенка равен " + kid + ", то ему можно кататься на аттракционе только в сопровождении взрослого.");
            } else {
                System.out.println("Если возраст ребенка равен " + kid + ", то ему можно кататься на аттракционе без сопровождения взрослого.");
            }

            System.out.println(" Задание 6");
        int passengers = 75;
        if (passengers < 60) {
            System.out.println("Есть сидячие места.");
        } else if (passengers < 102) {
            System.out.println("Только стоячие места.");
        } else {
            System.out.println("Вагон забит.");
        }
            System.out.println(" Задание 7");
        int one = 10;
        int two = 25;
        int three = 17;

        if (one >= two && one >= three) {
            System.out.println("Наибольшее число: " + one);
        } else if (two >= one && two >= three) {
            System.out.println("Наибольшее число: " + two);
        } else {
            System.out.println("Наибольшее число: " + three);
        }

            }
        }






