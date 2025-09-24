package main;

import  house.House; //імпортуємо клас House з пакету house

import java.util.*; // для зчитування з клавіатури  та список ArrayList

public class Main {
    public static  void main(String[] args){
        Scanner sc = new Scanner(System.in); // створюємо сканер для читання з клавіатури

        //Створення поточного масиву будинків
        House[] houses = new House[]{
                new House(1, 10, 50.5, 2, 2, "Зелена" ),
                new House(2, 15, 75.0, 5, 3, "Івана Франка"),
                new House(3, 20,90.0, 9, 4, "Погулянка"),
                new House(4, 5, 45.3, 1, 1, "Шухевича"),
                new House(5, 12, 120.0, 7, 3, "Івана Франка"),
                new House(6, 13, 37.2, 2, 5, "Тютюнників"),
                new House(7, 54, 210.5, 7, 24, "Високий замок"),
                new House(8, 1, 30.0, 1, 3,"Зелена"),
                new House(9, 6, 75.5, 3, 4, "Котрярська"),
                new House(10,8, 112.9, 9, 12, "Погулянка")
        };


        System.out.println("Початковий масив квартир:");
        for (House h : houses) {
            System.out.println(h);
        }

        System.out.println("\nЯкщо хочете доповнити масив, введіть дані квартири у форматі: ");
        System.out.print("id, номер квартири, площа, поверх, кількість кімнат, вулиця");
        System.out.println("Кожну квартиру вводьте з нового рядка. Для завершення введіть '0'.");
        System.out.println("Введіть: ");


        //Створення списока і додавання вже існуючого масиву
        List<House> houseList = new ArrayList<>(Arrays.asList(houses));


        //У циклі зчитування введених квартир
        while (true) {
            String line = sc.nextLine().trim(); // зчитування рядка
            if (line.equals("0")) break;

            String[] parts = line.split(",");   // розділення по комах введених даних
            if (parts.length !=6) {
                System.out.println("Помилка! Не було введено 6 значень через кому.");
                continue;
            }

            try{
                int id = Integer.parseInt(parts[0].trim());
                int apartmentNumber = Integer.parseInt(parts[1].trim());
                double area = Double.parseDouble(parts[2].trim());
                int floor = Integer.parseInt(parts[3].trim());
                int rooms = Integer.parseInt(parts[4].trim());
                String street = parts[5].trim();

                // додавання квартири в список
                houseList.add(new House(id, apartmentNumber, area, floor, rooms, street));
            } catch (NumberFormatException e){
                System.out.println("Помилка! Не правилно введений формат числових значень.");
            }
        }

        // оновлюення масиву після можливого доповнення
       houses = houseList.toArray(new House[0]);


        System.out.println("\nОновлений масив квартир:");
        for (House h : houses) {
            System.out.println(h);
        }

        System.out.print("\nВведіть кількість кімнат для пошуку: ");
        int rooms = sc.nextInt();

        System.out.print("Введіть мінімальний поверх: ");
        int fromFloor = sc.nextInt();

        System.out.print("Введіть максимальний поверх: ");
        int toFloor = sc.nextInt();

        System.out.print("Введіть мінімальну площу: ");
        double minArea = sc.nextDouble();

        // Вивід результатів
        System.out.println("\na) Квартири з " + rooms + " кімнатами:");
        PrintByRooms(houses, rooms);

        System.out.println("\nb) Квартири з " + rooms + " кімнатами у діапазоні поверхів " + fromFloor + "-" + toFloor + ":");
        PrintByRoomsAndFloorRange(houses, rooms, fromFloor, toFloor);

        System.out.println("\nc) Квартири з площею більшою ніж " + minArea + ":");
        PrintByArea(houses, minArea);
    }


    //a) Вивести квартири з певною к-стю кімнат
    public  static  void PrintByRooms(House[] houses, int rooms){
        for(House h: houses){           //проходимо по масиву
            if(h.getRooms() == rooms){
                System.out.println(h);
            }
        }
    }


    //b) Вивести квартири з певною к-стю кімнат і поверхів у проміжку
    public  static  void  PrintByRoomsAndFloorRange(House[] houses, int rooms, int fromFloor, int toFloor){
        for(House h : houses){  //
            if(h.getRooms() == rooms && h.getFloor() >= fromFloor && h.getFloor() <= toFloor){
                System.out.println(h);
            }
        }
    }


    //c) Вивести квартири, площа яких більша за задану
    public static void  PrintByArea(House[] houses, double minArea){
        for(House h : houses){
            if(h.getArea() > minArea){  //
                System.out.println(h);
            }
        }
    }
}
