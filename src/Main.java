public class Main {
    public static void main(String[] args) {
        // Task 1
        System.out.println("Task 1");
        int firstFriday = 1; // первая пятница
        for (int day=1; day<=31; day++) {  // все дни месяца
            if ((day - firstFriday) % 7 == 0) {
                  // вывод текста
                  System.out.println("Сегодня пятница, " + day + "-е число. " +
                          "Необходимо подготовить отчет");
            }
        }
        // Task 2
        System.out.println("Task 2");
        int totalDistance = 42195;  // Общая
        int currentDistance = 0;    // пройдено
        do {
            int remainingDistance = totalDistance - currentDistance; // остаток
            System.out.println("Держитесь! Осталось " + remainingDistance + " метров");
            currentDistance += 500;
        } while (currentDistance < totalDistance);

        System.out.println("Версия с for:");

        // Версия с использованием for
        for (int distance = 0; distance < totalDistance; distance += 500) {
            int remainingDistance = totalDistance - distance;
            System.out.println("Держитесь! Осталось " + remainingDistance + " метров");
        }
    }
}



