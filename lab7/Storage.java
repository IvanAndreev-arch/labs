import java.util.*;
import java.util.concurrent.locks.*;

/**
 * Товар: имеет название и вес.
 */
class Product {
    String name;   // Название товара
    int weight;    // Вес товара в килограммах

    Product(String name, int weight) {
        this.name = name;
        this.weight = weight;
    }
}

/**
 * Склад с синхронизированным доступом.
 * Товары добавляются и забираются несколькими грузчиками одновременно.
 */
class Warehouse {
    private Queue<Product> goods = new LinkedList<>();   // Очередь товаров на складе
    private Lock lock = new ReentrantLock();             // Блокировка для потокобезопасности
    private Condition ready = lock.newCondition();       // Сигнал о появлении товаров
    private boolean working = true;                      // Флаг: склад ещё работает

    /**
     * Добавление товара на склад.
     * После добавления уведомляем один ожидающий поток.
     */
    void add(Product p) {
        lock.lock();
        try {
            goods.add(p);
            System.out.println("+ " + p.name + " (" + p.weight + "кг)");
            ready.signal();   // Будим один поток, который ждёт товаров
        } finally {
            lock.unlock();
        }
    }

    /**
     * Грузчик забирает товары со склада.
     * Суммарный вес не может превышать maxWeight.
     * Если товаров нет — грузчик ждёт.
     */
    List<Product> take(int maxWeight) {
        lock.lock();
        try {
            // Ждём, пока появятся товары или склад не остановят
            while (goods.isEmpty() && working) {
                try {
                    ready.await();
                } catch (InterruptedException e) {
                }
            }

            List<Product> load = new ArrayList<>();
            int currentWeight = 0;

            // Берём товары, пока не превысим лимит веса
            while (!goods.isEmpty() && currentWeight + goods.peek().weight <= maxWeight) {
                Product p = goods.poll();
                load.add(p);
                currentWeight += p.weight;
                System.out.println(Thread.currentThread().getName() + " взял " + p.name);
            }
            return load;
        } finally {
            lock.unlock();
        }
    }

    /**
     * Останавливает склад.
     * Больше новых товаров не будет.
     * Будим все ожидающие потоки, чтобы они завершились.
     */
    void stop() {
        lock.lock();
        try {
            working = false;
            ready.signalAll();   // Будим всех грузчиков
        } finally {
            lock.unlock();
        }
    }
}

/**
 * Грузчик — поток, который забирает товары и перевозит их.
 */
class Loader extends Thread {
    private Warehouse warehouse;               // Ссылка на склад
    private static final int MAX_WEIGHT = 150; // Максимальный вес одной партии

    Loader(Warehouse warehouse, String name) {
        super(name);   // Передаём имя потоку
        this.warehouse = warehouse;
    }

    /**
     * Основной цикл грузчика:
     * забирает партию товаров, имитирует перевозку, повторяет.
     * Если товаров больше нет — завершает работу.
     */
    public void run() {
        while (true) {
            List<Product> load = warehouse.take(MAX_WEIGHT);
            if (load.isEmpty()) break;   // Товаров больше нет — выходим

            // Считаем общий вес партии
            int totalWeight = 0;
            for (Product p : load) {
                totalWeight += p.weight;
            }
            System.out.println(getName() + " несет " + load.size() + " товаров (" + totalWeight + "кг)");

            // Имитация перевозки
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
            }
            System.out.println(getName() + " разгрузил");
        }
        System.out.println(getName() + " закончил");
    }
}

/**
 * Главный класс.
 * Создаёт склад, трёх грузчиков, добавляет товары и запускает процесс.
 */
public class Storage {
    public static void main(String[] args) throws InterruptedException {
        Warehouse warehouse = new Warehouse();

        // Создаём трёх грузчиков и запускаем их
        Loader[] loaders = {
                new Loader(warehouse, "Грузчик-1"),
                new Loader(warehouse, "Грузчик-2"),
                new Loader(warehouse, "Грузчик-3")
        };
        for (Loader l : loaders) {
            l.start();
        }

        // Список товаров (название и вес)
        String[] names = {"Ящик", "Коробка", "Мешок", "Бочка", "Паллета", "Стойка"};
        int[] weights = {30, 45, 60, 80, 55, 40};

        // Добавляем товары на склад с задержкой 200 мс
        for (int i = 0; i < names.length; i++) {
            warehouse.add(new Product(names[i] + (i + 1), weights[i]));
            Thread.sleep(200);
        }

        // Даём грузчикам время доработать
        Thread.sleep(1000);
        warehouse.stop();   // Останавливаем склад

        // Ждём завершения всех грузчиков
        for (Loader l : loaders) {
            l.join();
        }
        System.out.println("Все товары перевезены!");
    }
}