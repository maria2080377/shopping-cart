package org.example;

public class Main {
    public static void main(String[] args) {
        // Создаем товары
        Product laptop = new Product("Ноутбук", 75000.0);
        Product mouse = new Product("Мышка", 1500.0);
        Product keyboard = new Product("Клавиатура", 3000.0);
        Product headphones = new Product("Наушники", 5000.0);

        // Создаем корзину
        Cart cart = new Cart();

        // Добавляем товары в корзину
        cart.addProduct(laptop);
        cart.addProduct(mouse);
        cart.addProduct(keyboard);
        cart.addProduct(headphones);

        // Показываем начальное состояние корзины
        cart.printCart();

        // Удаляем мышку
        System.out.println("Удаляем: Мышка\n");
        cart.removeProduct("Мышка");

        // Показываем корзину после удаления
        cart.printCart();

        // Добавляем новый товар
        Product monitor = new Product("Монитор", 25000.0);
        cart.addProduct(monitor);
        System.out.println("Добавлен: Монитор");
        cart.printCart();

        // Пытаемся удалить несуществующий товар
        boolean removed = cart.removeProduct("Телефон");
        if (!removed) {
            System.out.println("Товар 'Телефон' не найден в корзине\n");
        }
    }
}