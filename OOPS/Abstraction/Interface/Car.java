interface is blueprint of class that contains only abstract methods and is used to achive full abstration

interface vehicle{
    void start();   
}

 class Car implements vehicle{
    public void start(){
        System.out.println("car started");
    }

    public static void main(String[] args) {
        Car c1 = new Car();
        c1.start();
    }
}
