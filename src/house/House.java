package house;

public class House {
    private static int counter =1;  // лічильник для автоматичного запису id

    private int id;                 // ідентифікатор
    private int apartmentNumber;    // номер квартири
    private double area;            // площа
    private int floor;              // поверх
    private int rooms;              // к-сть кімнат
    private String street;          // вулиця


    // Конструктор
    public House(int apartmentNumber, double area, int floor, int rooms, String street){
        this.id= counter++; // щоразу при створенні обєкта буде автоматично створюватися id
        this.apartmentNumber=apartmentNumber;
        this.area=area;
        this.floor=floor;
        this.rooms=rooms;
        this.street=street;
    }


    //Геттери
    public int getId() {return id;}
    public int getApartmentNumber() {return apartmentNumber;}
    public double getArea() {return area;}
    public int getFloor() {return floor;}
    public int getRooms() {return rooms;}
    public String getStreet() {return street;}


    //Сеттери
    public void setId(int id){this.id=id;}
    public void setApartmentNumber(int apartmentNumber){this.apartmentNumber=apartmentNumber;}
    public void setArea(double area) {this.area = area;}
    public void setFloor(int floor) {this.floor = floor;}
    public void setRooms(int rooms) {this.rooms = rooms;}
    public void setStreet(String street) {this.street = street;}


    //Перевизначений метод для виводу інформації
    @Override
    public String toString(){
        return "Квартира {" + "id: " + id +
                ", номер квартири: " + apartmentNumber +
                ", площа: " + area +
                ", поверх: " + floor +
                ", кількість кімнат: " + rooms +
                ", вулиця: " + street  +
                '}';
    }
}
