package com.company;

import java.util.Random;

public class Main {

    public static int summ (int a, int b) {
        return a + b;
    }

    public static int summ (int a, int b, int g) {
        return a + b + g;
    }

    public static void main(String[] args) {

        int[] a = new int[] {0, 100};
        System.out.println(generateRandomInt(1, 100));


        boolean qweq = true;
        boolean qew = false;
        int i;


//        SimpleGUI app = new SimpleGUI();
//        app.setVisible(true);

//        Scanner in =  new Scanner(System.in);
//        int [] a;
//        int n;
//        System.out.println("Enter numbers of array : ");
//        n = in.nextInt();
//        a = new int[n];
//        for (int i =0; i < n; i++) {
//            System.out.println("Enter a[" + i + "] = ");
//            a[i] = in.nextInt();
//        }

//        Array a = new MyArray();
//        System.out.println(a.Add(3));
//        System.out.println(a.Add(31));
//        System.out.println(a.Add(23));
//        System.out.println(a.Add(35));
//        System.out.println(a.Get(8));
//      Реализуем интерфейс



//
//        System.out.println(summ (23, 12));
//        System.out.println(summ (23, 12, 16));
//
//
//        Person Vitya = new Person(120, "Vitya");
////      Создаем новый объект
//        Vitya.say("George");
//        System.out.println(Vitya.name + "\'s height is " + Vitya.height);
//        Person vlad = new Person();
////      СОздаем новый объект
//        System.out.println(vlad.height);
//
//        Person Dima = new Person("Dima");
////      Создаем новый объект
//        System.out.println(Dima.name);
//
//        Student freshman = new Student(76, "Victor", 2);
////      Создаем новый объект и добавляем значения этому объекту
//        freshman.tell();
//
//        Shape circle = new Circle();
//        circle.draw();
////      Создаем абстрактный класс и выводим его
//
//        int x = Math.summ(12, 13);
//        System.out.println(x);


//        Shape [] arr = new Shape[] {new Circle(), new square(), new Triangle()};
//        for (int i = 0; i <arr.length; i++)
//            arr[i].draw();

//        Computer com = new Computer();
//        com.I7.start();
//        com.trasfer.start();
//        com.trasfer.shutdown();

//        new Computer() {
//            void superCom (){
//                this.I7.start();
//                this.trasfer.start();
//            }
//        };
        //Создание анонимного класса

        // Принимаем инфу от мамонта
        //String sim = "LOx";
        //byte num1 = 23;
        // переменная байт
        //System.out.print("Enter first num: ");

        //int num_1 = 123132;
        //float num_3 = 23.12f;
        // Хз как работает, но пофиг)))
//        Добавляем 3 переменных и еще булинг
//        boolean isTrue = true;
//        int first, second, result;
//        first = num.nextInt();
//        isTrue = first == 51;
//        second = 54;
//        присваиваемый значений переменной
//        int[] name;
//        Добавляем массив
//        name = new int[5];
//        Присваеваем ей некое количество значений
//        int[] name = new int[5]; Или вот так можно записать эти 2 строчки сверху
//        name[0] = 23;
//        Можно так записать int[] name = new int[] {23,12,51};

//        if (first == second && isTrue ) {
//            System.out.println("Num is 54");
//        }
//        else if (first == 45) {
//            System.out.println("Num is equal 45");
//        }
//        else {
//            System.out.println("Num is lowwwer than " + second);
//        }
//        // условный оператор If
//        switch (first) {
//            case 51:
//                System.out.println("Num is equal 51");
//            case 46:
//                System.out.println("Num is equal 46");
//            case 13:
//                System.out.println("Num is equal 13");
//                break;
//            default:
//                System.out.println("Num is equal something");
//        }
//        for (int i = 0; i < 10; i++) {
//            System.out.println(i);
//        }
//        int j = 0;
//        while (j < 100) {
//            j += 1;
//            if (j % 2 == 0) {
//                continue;
//            }
//            System.out.println(j);
//        }
//        int x = 0;
//        do {
//            System.out.println(x);
//        } while (x < 0);
//       System.out.print("Enter second num: ");

//      result = first + second;
//      System.out.println("Result is - " + result);

//      int temp = func(3, 4);
//      System.out.println(temp);
//    }
//
//    public static int func (int a, int b) {
//        int result = 1;
//        for (int i = 0; i < b; i++)
//            result *= a;
//        return result;
    }


    public static int generateRandomInt (int min, int max) {
        Random random = new Random();
        return random.nextInt((max - min) + 1) + min;
//        if () {
//            min = 1;
//        } else {
//            min = 1;
//        } {
//            min = 1;
//
//
//        }

    }

}



