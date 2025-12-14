public class Main {
    public static void main(String[] args) {
        // Переменные для входных данных
        int initialBalance = 100; // начальный счёт клиента
        int depositAmount = 1100; // сумма пополнения

        // Переменные для расчётов
        int bonus = 0; // количество бонусных рублей
        int totalBalance; // итоговая сумма на счету

        // Проверяем, превысила ли сумма пополнения порог в 1000 рублей
        if (depositAmount > 1000) {
            // Вычисляем бонус: по 1 рублю за каждые полные 100 рублей пополнения
            bonus = depositAmount / 100;
        }

        // Рассчитываем итоговую сумму на счету
        totalBalance = initialBalance + depositAmount + bonus;

        // Выводим результаты
        System.out.println("Итоговая сумма на счету: " + totalBalance + " рублей");
        System.out.println("Количество бонусных рублей: " + bonus);
    }
}
