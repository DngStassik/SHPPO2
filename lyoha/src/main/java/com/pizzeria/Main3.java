package com.pizzeria;

import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class Main3 {
    
    private static final int КОЛИЧЕСТВО_КЛИЕНТОВ = 8;
    private static final int КОЛИЧЕСТВО_ШЕФОВ = 5;
    private static final int ЕМКОСТЬ_КУХНИ = 10;
    
    private static final BlockingQueue<Заказ> очередьЗаказов = new LinkedBlockingQueue<>(ЕМКОСТЬ_КУХНИ);
    
    private static final Semaphore семафорШефа = new Semaphore(КОЛИЧЕСТВО_ШЕФОВ);
    
    private static final CyclicBarrier стартовыйБарьер = new CyclicBarrier(КОЛИЧЕСТВО_КЛИЕНТОВ + КОЛИЧЕСТВО_ШЕФОВ + 1);
    
    private static final AtomicInteger завершенныеЗаказы = new AtomicInteger(0);
    
    private static volatile boolean остановка = false;
    
    private static final int ДЛИТЕЛЬНОСТЬ_СЕКУНДЫ = 15;
    public static class Заказ {
        private static int counter = 0;
        private final int id;
        private final String имяКлиента;
        private final String типПиццы;
        private final long времяСоздания;
        private long времяНачалаГотовки = -1;
        private long времяЗавершения = -1;
        
        public Заказ(String имяКлиента, String типПиццы) {
            this.id = ++counter;
            this.имяКлиента = имяКлиента;
            this.типПиццы = типПиццы;
            this.времяСоздания = System.currentTimeMillis();
        }
        
        public int getId() { return id; }
        public String getИмяКлиента() { return имяКлиента; }
        public String getТипПиццы() { return типПиццы; }
        public long getВремяСоздания() { return времяСоздания; }
        
        public void setВремяНачалаГотовки() {
            this.времяНачалаГотовки = System.currentTimeMillis();
        }
        
        public void setВремяЗавершения() {
            this.времяЗавершения = System.currentTimeMillis();
        }
        
        public long getВремяОжидания() {
            return времяНачалаГотовки - времяСоздания;
        }
        
        public long getВремяГотовки() {
            return времяЗавершения - времяНачалаГотовки;
        }
        
        public long getОбщееВремя() {
            return времяЗавершения - времяСоздания;
        }
        
        @Override
        public String toString() {
            return String.format("Заказ #%d | Клиент: %s | Пицца: %s | Время в очереди: %dms | Готовка: %dms",
                    id, имяКлиента, типПиццы, getВремяОжидания(), getВремяГотовки());
        }
    }
    
    public static class Поток_Клиента extends Thread {
        private final int идентификаторКлиента;
        private final String имяКлиента;
        private final String[] типыПиццы = {"Margarita", "Pepperoni", "Four Cheese", "Vegetarian"};
        private final Random случайный = new Random();
        
        public Поток_Клиента(int идентификаторКлиента) {
            this.идентификаторКлиента = идентификаторКлиента;
            this.имяКлиента = "Клиент-" + идентификаторКлиента;
            setName("Customer-" + идентификаторКлиента);
        }
        
        @Override
        public void run() {
            try {
                стартовыйБарьер.await();
                логирватьИнфо("начал создавать заказы");
                
                while (!остановка && !Thread.currentThread().isInterrupted()) {
                    try {
                        String типПиццы = типыПиццы[случайный.nextInt(типыПиццы.length)];
                        Заказ заказ = new Заказ(имяКлиента, типПиццы);
                        
                        if (очередьЗаказов.offer(заказ, 100, TimeUnit.MILLISECONDS)) {
                            логирватьИнфо("Сделал заказ: " + заказ.getТипПиццы());
                        } else {
                            логирватьПредупреждение("Очередь полна! Заказ отклонен: " + заказ.getТипПиццы());
                        }
                        
                        Thread.sleep(случайный.nextInt(3000) + 1000);
                        
                    } catch (InterruptedException e) {
                        логирватьОшибка("прерван");
                        Thread.currentThread().interrupt();
                        break;
                    }
                }
                
                логирватьИнфо("Закончил создавать заказы");
                
            } catch (BrokenBarrierException | InterruptedException e) {
                логирватьОшибка("Ошибка: " + e.getMessage());
                Thread.currentThread().interrupt();
            }
        }
        
        private void логирватьИнфо(String сообщение) {
            System.out.printf("[%s] %s%n", Thread.currentThread().getName(), сообщение);
        }
        
        private void логирватьПредупреждение(String сообщение) {
            System.out.printf("[%s] %s%n", Thread.currentThread().getName(), сообщение);
        }
        
        private void логирватьОшибка(String сообщение) {
            System.out.printf("[%s] %s%n", Thread.currentThread().getName(), сообщение);
        }
    }
    
    public static class Поток_Шефа extends Thread {
        private final int идентификаторШефа;
        private final String имяШефа;
        private final Random случайный = new Random();
        private int обработаноЗаказов = 0;
        
        public Поток_Шефа(int идентификаторШефа) {
            this.идентификаторШефа = идентификаторШефа;
            this.имяШефа = "Шеф-" + идентификаторШефа;
            setName("Chef-" + идентификаторШефа);
        }
        
        @Override
        public void run() {
            try {
                стартовыйБарьер.await();
                логирватьИнфо("начал готовить");
                
                while (!остановка || !очередьЗаказов.isEmpty()) {
                    try {
                        Заказ заказ = очередьЗаказов.poll(100, TimeUnit.MILLISECONDS);
                        
                        if (заказ == null) {
                            if (остановка) {
                                break;
                            }
                            continue;
                        }
                        
                        логирватьИнфо("ждет доступности (очередь: " + очередьЗаказов.size() + ")");
                        
                        if (!семафорШефа.tryAcquire(5, TimeUnit.SECONDS)) {
                            логирватьПредупреждение("Таймаут ожидания! Заказ отложен");
                            очередьЗаказов.put(заказ);
                            continue;
                        }
                        
                        try {
                            заказ.setВремяНачалаГотовки();
                            логирватьИнфо("начал готовить " + заказ.getТипПиццы() + " для " + заказ.getИмяКлиента());
                            
                            int времяГотовки = случайный.nextInt(3000) + 2000;
                            Thread.sleep(времяГотовки);
                            
                            заказ.setВремяЗавершения();
                            завершенныеЗаказы.incrementAndGet();
                            обработаноЗаказов++;
                            
                            логирватьИнфо("готов заказ #" + заказ.getId() + ": " + заказ.getТипПиццы());
                            логирватьИнфо("   " + заказ);
                            
                        } finally {
                            семафорШефа.release();
                            логирватьИнфо("освободил место на кухне");
                        }
                        
                    } catch (InterruptedException e) {
                        логирватьОшибка("прерван");
                        Thread.currentThread().interrupt();
                        break;
                    }
                }
                
                логирватьИнфо("закончил работу (обработано " + обработаноЗаказов + " заказов)");
                
            } catch (BrokenBarrierException | InterruptedException e) {
                логирватьОшибка("Ошибка: " + e.getMessage());
                Thread.currentThread().interrupt();
            }
        }
        
        private void логирватьИнфо(String сообщение) {
            System.out.printf("[%s] %s%n", Thread.currentThread().getName(), сообщение);
        }
        
        private void логирватьПредупреждение(String сообщение) {
            System.out.printf("[%s] %s%n", Thread.currentThread().getName(), сообщение);
        }
        
        private void логирватьОшибка(String сообщение) {
            System.out.printf("[%s] %s%n", Thread.currentThread().getName(), сообщение);
        }
    }
    
    public static class Поток_Монитора extends Thread {
        public Поток_Монитора() {
            setName("Monitor");
            setDaemon(false);
        }
        
        @Override
        public void run() {
            try {
                стартовыйБарьер.await();
                System.out.println("\n" + "=".repeat(70));
                System.out.println("МОНИТОРИНГ СИСТЕМЫ");
                System.out.println("=".repeat(70) + "\n");
                
                long времяСтарта = System.currentTimeMillis();
                
                while (!остановка) {
                    Thread.sleep(2000);
                    long прошло = System.currentTimeMillis() - времяСтарта;
                    System.out.printf("[Монитор] Время: %d сек | Очередь: %d | Завершено: %d | Активных потоков: %d%n",
                            прошло / 1000,
                            очередьЗаказов.size(),
                            завершенныеЗаказы.get(),
                            Thread.activeCount() - 1);
                }
                
            } catch (InterruptedException | BrokenBarrierException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
    
    public static void main(String[] args) {
        System.out.println("\n=============================================================");
        System.out.println("Лабораторная работа 3: Основы многопоточности в Java");
        System.out.println("Система пиццерии с многопоточной обработкой заказов");
        System.out.println("=============================================================\n");
        
        System.out.println("Конфигурация:");
        System.out.println("   Клиенты (генераторы запросов): " + КОЛИЧЕСТВО_КЛИЕНТОВ);
        System.out.println("   Шефы (обработчики): " + КОЛИЧЕСТВО_ШЕФОВ);
        System.out.println("   Размер очереди кухни: " + ЕМКОСТЬ_КУХНИ);
        System.out.println("   Длительность: " + ДЛИТЕЛЬНОСТЬ_СЕКУНДЫ + " секунд\n");
        
        System.out.println("Механизмы многопоточности:");
        System.out.println("   BlockingQueue - очередь заказов (взаимодействие клиент-сервер)");
        System.out.println("   Semaphore - синхронизация доступа шефов (проблема спящего парикмахера)");
        System.out.println("   CyclicBarrier - синхронизация при запуске");
        System.out.println("   AtomicInteger - потокобезопасный счетчик");
        System.out.println("   volatile - флаг остановки\n");
        
        System.out.println("Запуск системы...\n");
        
        List<Thread> потокиКлиентов = new ArrayList<>();
        for (int i = 1; i <= КОЛИЧЕСТВО_КЛИЕНТОВ; i++) {
            потокиКлиентов.add(new Поток_Клиента(i));
        }
        
        List<Thread> потокиШефов = new ArrayList<>();
        for (int i = 1; i <= КОЛИЧЕСТВО_ШЕФОВ; i++) {
            потокиШефов.add(new Поток_Шефа(i));
        }
        
        Thread потокМонитора = new Поток_Монитора();
        
        for (Thread t : потокиКлиентов) {
            t.start();
        }
        for (Thread t : потокиШефов) {
            t.start();
        }
        потокМонитора.start();
        
        try {
            Thread.sleep(ДЛИТЕЛЬНОСТЬ_СЕКУНДЫ * 1000);
            
            System.out.println("\nСигнал остановки...\n");
            остановка = true;
            
            for (Thread t : потокиКлиентов) {
                t.interrupt();
                t.join(5000);
            }
            
            for (Thread t : потокиШефов) {
                t.interrupt();
                t.join(5000);
            }
            
            потокМонитора.interrupt();
            потокМонитора.join(5000);
            
            // Вывод итоговой статистики
            вывестиИтоговуюСтатистику();
            
        } catch (InterruptedException e) {
            System.out.println("Программа прервана: " + e.getMessage());
            Thread.currentThread().interrupt();
        }
        
        System.out.println("\n=============================================================");
        System.out.println("Программа завершена");
        System.out.println("=============================================================\n");
    }
    
    private static void вывестиИтоговуюСтатистику() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("ИТОГОВАЯ СТАТИСТИКА");
        System.out.println("=".repeat(70));
        System.out.printf("  Всего завершено заказов: %d%n", завершенныеЗаказы.get());
        System.out.printf("  Осталось в очереди: %d%n", очередьЗаказов.size());
        System.out.printf("  Активные потоки: %d%n", Thread.activeCount());
        System.out.println("=".repeat(70) + "\n");
    }
}
