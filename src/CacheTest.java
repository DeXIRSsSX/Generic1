public class CacheTest {
    public static void main(String[] args) {
        // Тестируем с числами
        System.out.println("Тест с числами");
        Cache<Integer> numberCache = new Cache<>(3);

        numberCache.add(10);
        numberCache.add(20);
        numberCache.add(30);
        System.out.println("Добавили 10, 20, 30: " + numberCache);

        numberCache.add(40);
        System.out.println("Добавили 40: " + numberCache);

        System.out.println("Есть ли 20? " + numberCache.exists(20));
        System.out.println("Есть ли 10? " + numberCache.exists(10));

        System.out.println("Первый: " + numberCache.getFirst());
        System.out.println("Последний: " + numberCache.getLast());

        System.out.println("Элемент на позиции 1: " + numberCache.getItemByIndex(1));

        System.out.println("Удалили 30: " + numberCache.remove(30));
        System.out.println("После удаления: " + numberCache);

        // Тестируем со строками
        System.out.println("\n=== Тест со строками ===");
        Cache<String> stringCache = new Cache<>(2);

        stringCache.add("яблоко");
        stringCache.add("банан");
        System.out.println("Добавили строки: " + stringCache);

        stringCache.add("апельсин");
        System.out.println("Добавили апельсин: " + stringCache);

        // Проверяем очистку
        System.out.println("\n=== Проверка очистки ===");
        stringCache.clear();
        System.out.println("После очистки: " + stringCache);
        System.out.println("Размер: " + stringCache.size());
    }
}