import java.util.Scanner;
// AI-log: С ChatGPT разбирал ввод данных и проверку скорости; код дорабатывал по шагам сам.


class Main{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        Race race = new Race();
       for (int i = 0; i<3; i++){
           String name;
           while (true){
               System.out.println("Введите название: ");
               name = scanner.nextLine();
               if (!name.trim().isEmpty()){
                   break;
               }else{
                   System.out.println("ты ничего не написал, напиши пж");
               }
           }

           int speed;

           while (true) {
               System.out.println("Введите скорость: ");
               String speedText = scanner.nextLine();
               Scanner speedScanner = new Scanner(speedText);
               if (!speedScanner.hasNextInt()) {
                   System.out.println("Введите целое число");
                   continue;
               }
               speed = speedScanner.nextInt();
               if (speedScanner.hasNext()) {
                   System.out.println("Введите только одно целое число");
                   continue;
               }
               if (speed > 0 && speed <= 250) {
                   break;
               }
               System.out.println("Скорость должна быть от 1 до 250");
           }

           Car car = new Car(name,speed);
           race.newLeader(car);

       }
        System.out.println("Лидер: " + race.leader);
    }
}



