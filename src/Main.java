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
        // Версия с for
        for (int distance = 0; distance < totalDistance; distance += 500) {
            int remainingDistance = totalDistance - distance;
            System.out.println("Держитесь! Осталось " + remainingDistance + " метров");
        }
        // Task 3
        System.out.println(" Task 3");
        int budget = 1500; // Бюджет

        // Версия  while
        System.out.println("Версия с while:");
        int currentDay = 1; // Текущий день
        int remainingBudget = budget; // Оставшийся бюджет

        while (remainingBudget >= 100) {
            // Проверяем, является ли день пятым
            if (currentDay % 5 == 0) {
                System.out.println("День " + currentDay + ": парковка бесплатная!");
                currentDay++;
                continue;
            }

            // Вычитаем стоимость парковки
            remainingBudget -= 100;
            System.out.println("День " + currentDay + ": потрачено 100₽, осталось " + remainingBudget + "₽");
            currentDay++;
        }
        System.out.println("Всего дней с while: " + (currentDay - 1));
        // Версия с использованием for
        System.out.println("Версия с for:");
        currentDay = 1; // Сбрасываем счетчик дней
        remainingBudget = budget; // Восстанавливаем бюджет
        for (; remainingBudget >= 100; currentDay++) {
            if (currentDay % 5 == 0) {
                System.out.println("День " + currentDay + ": парковка бесплатная!");
                continue;
            }
            remainingBudget -= 100;
            System.out.println("День " + currentDay + ": потрачено 100₽, осталось " + remainingBudget + "₽");
        }

        System.out.println("Всего дней с for: " + (currentDay - 1));

                   // Task 4
        System.out.println("Task 4");
        int month = 0;      // текущий месяц
        double total = 0.0; // общая сумма накоплений
        while (true) {
            // Увеличиваем счетчик месяцев
            month++;
        // пополнение
            total += 15000;
            if (month % 6 == 0) {             // Проверка на полугодовое начисление процентов
                total += total * 0.07;  // Начисляем 7% от текущей суммы
            }
            // Выводим информацию о текущем состоянии
            System.out.printf("Месяц %d: накоплено %.2f рублей%n", month, total);
            // Проверяем достижение целевой суммы
            if (total >= 12000000) {
                System.out.println("Целевая сумма достигнута!");
                break; // завершаем цикл
            }
        }

        //Task 5
        System.out.println("Task 5");
        int charge = 20;     // начальный заряд в процентах
        int minute = 0;      // счетчик минут
        int overheats = 0;   // счетчик перегревов

        // Основной цикл зарядки
        while (charge < 100 && overheats <= 3) {
            minute++;  // увеличиваем счетчик времени

            // Проверяем, наступил ли перегрев
            if (minute % 10 == 0) {
                overheats++;  // увеличиваем счетчик перегревов
                System.out.println("Минута " + minute + ": Перегрев! Зарядка приостановлена на 2 минуты");

                // Пропускаем 2 минуты с помощью continue
                if (minute + 1 <= 100) {
                    minute++;
                    System.out.println("Минута " + minute + ": Зарядка приостановлена");
                }
                if (minute + 2 <= 100) {
                    minute++;
                    System.out.println("Минута " + minute + ": Зарядка возобновлена");
                }
                continue;
            }

            // Если нет перегрева - заряжаем устройство
            charge += 2;
            System.out.println("Минута " + minute + ": Текущий заряд: " + charge + "%");

            // Проверяем достижение максимального заряда
            if (charge >= 100) {
                System.out.println("Зарядка завершена успешно!");
                break;
            }
        }

        // Проверяем, не было ли аварийного завершения
        if (overheats > 3) {
            System.out.println("Зарядка прекращена. Текущий заряд: " + charge + "%");
        }

        // Выводим итоговое время
        System.out.println("Время зарядки составило " + minute + " минут");

    }
}



