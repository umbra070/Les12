//Создайте класс Product.

// Поля id (артикул, int), name(String), price(int) и category(String).
// Переопределите toString() "Товар[артикул=..., название=..., цена=..., категория=...]".
// Реализуйте сравнение товаров. Переопределите equals(): товары равны при совпадении id и category.
// Не забудьте, что null может быть у любого товара в любом строковом поле, поэтому такие поля удобно сравнивать через
// Objects.equals(string1, string2).
// Протестируйте сравнение товаров через main() — создайте несколько товаров, выведите их на экран, затем выведите на экран результат
// сравнения попарно.

// Создайте класс Order.

// Поля customer(String), массив Product - basket.
// Переопределите toString().
// Для вывода массива используйте Arrays.toString().
//Создайте и выведите на экран объект класса Order с заполненным массивом товаров. Обратите внимание на формат вывода массива —
//Arrays.toString переиспользует внутри реализованный вами метод toString() класса Product.
//Реализуйте сравнение заказов.
// В сравнении участвуют все поля класса, включая массив — товары в нем должны полностью совпадать с последовательностью, в которой они лежат в массиве.
// Вспомните, как вы сравнивали массивы примитивов.
// Реализуйте аналогичный алгоритм, но сравнение сделайте не через == и !=, а через метод equals(), который вы реализовывали в классе Product — product1.equals(product2).
//Не забудьте проверить product1 на null, чтобы не получить NullPointerException. Протестируйте сравнение заказов через main()
//— создайте несколько заказов, выведите их на экран, затем выведите на экран результат сравнения попарно.

import java.util.Arrays;
import java.util.Objects;

public class Main {
    static void main() {
        Product product1 = new Product(1, "Nokia 3970", 3990, "mobile phone");
        Product product2 = new Product(2, "Sony G100", 10300, "mobile phone");
        Product product3 = new Product(3, "Samsung Galaxy a30", 18300, "mobile phone");
        Product product4 = new Product(4, "Polaris 3487", 8400, "Kitchen appliances");
        Product product5 = new Product(5, "Bosh l4356", 25000, "Kitchen appliances");
        Product product6 = new Product(6, "Yandex Smart A", 43000, "TV");
        Product product7 = new Product(7, "Exel 9812", 10300, "TV accessories");
        Product product8 = new Product(8, "Oncron 124", 2600, "TV accessories");
        Product product9 = new Product(9, "LG gw2450", 16400, "Computer accessories");
        Product product10 = new Product(10, "Raskat 87", 32000, "Computers");
        System.out.println(product1.equals(product2));
        System.out.println(product1.toString());
        System.out.println(product2.toString());
        System.out.println(product3.toString());
        System.out.println(product4.toString());
        System.out.println(product5.toString());
        System.out.println(product6.toString());
        System.out.println(product7.toString());
        System.out.println(product8.toString());
        System.out.println(product9.toString());
        System.out.println(product10.toString());
        Order order1 = new Order("Вася Пупкин", new Product[]{product1, product2, product3, product4, product5});
        Order order2 = new Order("Вася Пупкин", new Product[]{product1, product2, product3, product4, product5});
        Order order3 = new Order("Кукушкин Василий", new Product[]{product6, product7, product8, product9, product10});
        Order order4 = new Order("Вася Пупкин", new Product[]{product1, new Product(), product3, product4, product5});
        Order order5 = new Order("Вася Пупкин", new Product[]{product1, product2, null, product4, product5});
        Order order6 = new Order("Джон Сноу", new Product[]{product1, product2, null, product4, product5});
        System.out.println(order1.toString());
        System.out.println(order2.toString());
        System.out.println(order3.toString());
        System.out.println(order4.toString());
        System.out.println(order5.toString());
        System.out.println(order1.equals(order2));
        System.out.println(order1.equals(order3));
        System.out.println(order1.equals(order4));
        System.out.println(order1.equals(order5));
        System.out.println(order1.equals(order6));
    }
}

class Product {
    private int id = 0;
    private String name = "";
    private int price = 0;
    private String category = "";

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    public String getCategory() {
        return category;
    }

    public Product() {

    }

    public Product(int id, String name, int price, String category) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.category = category;
    }

    @Override
    public String toString() {
        return String.format("Товар[артикул=%d, название=%s, цена=%d, категория=%s]", id, name, price, category);
    }

    @Override
    public boolean equals(Object o) {
        boolean resalt = false;
        try {
            if (o == null) {
                throw new Exception("Второй товар для сравнения содержит Null");
            }
            Product product = (Product) o;
            if (product.id == 0 || product.category == null || Objects.equals(product.category, "")) {
                throw new Exception("артикул или категория продукта не могут быть пустыми");
            }
            if (id == product.id && category.equals(product.category)) {
                resalt = true;
            }
        } catch (Exception e) {
            System.out.println(String.format("Ошибка сравнения товаров:\n\r%s", e.getMessage()));
        }
        return resalt;
    }
}

class Order {
    private String customer = "";
    private Product[] basket;

    public Order() {

    }

    public Order(String customer, Product[] basket) {
        this.customer = customer;
        this.basket = basket;
    }

    @Override
    public String toString() {
        return String.format("[Покупатель[Имя=%s]\n\r[Список товаров[%s]]]", customer, Arrays.toString(basket));
    }

    @Override
    public boolean equals(Object o) {
        boolean resalt = false;
        Order order;
        try {
            if (o == null) {
                throw new Exception(String.format("Второй сравниваемый чек содержит Null"));
            }
            order = (Order) o;
            if (this.customer.equals(order.customer)) {
                if (this.basket.length == order.basket.length) {
                    int i = 0;
                    for (; i < this.basket.length; i++) {
                        if (this.basket[i] == null || this.basket[i].getName().equals("") || this.basket[i].getCategory().equals("")) {
                            throw new Exception(String.format("Товар под номером %d в чеке 1 покупателя %s содержит Null или недопустимые значения", i + 1, this.customer));
                        }
                        if (order.basket[i] == null || order.basket[i].getName().equals("") || order.basket[i].getCategory().equals("")) {
                            throw new Exception(String.format("Товар под номером %d в чеке 2 покупателя %s содержит Null или недопустимые значения", i + 1, order.customer));
                        }
                        if (!this.basket[i].equals(order.basket[i])) {
                            break;
                        }
                    }
                    if (i == this.basket.length) {
                        resalt = true;
                    }
                }
            }
        } catch (Exception e) {
            System.out.println(String.format("Ошибка сравнения чеков:\n\r%s", e.getMessage()));
        }
        return resalt;
    }

}