import java.util.Arrays;
import java.util.Objects;

public class Order {
    private String customer;            //Написано в рамках учебного пособия, в боевом коде необходимо задать значение по-умолчанию "" во избежание NullException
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
        if (o == null) {                                                            //Проверка на null
            //System.out.println("Второй чек для сравнения содержит Null");
            return false;
        }
        if (this == o) {                                                            //Проверка на равенство объектов
            return true;
        }
        if (o.getClass() != this.getClass()) {                                      //Проверка на соответствие типов
            //System.out.println("Не верные вводные дынные для сравнения");
            return false;
        }
        order = (Order) o;
        if (order.basket == null || this.basket == null) {                          //Проверка на null в массивах списков товаров
            return false;
        }
        if (!Objects.equals(order.customer, this.customer)) {                        //Проверка на равенство покупателя
            return false;
        }
        if (this.basket.length != order.basket.length) {                              //Проверка на равенство длинны массивов списков покупок
            return false;
        }
        int i = 0;
        for (; i < this.basket.length; i++) {
            if (this.basket[i] == null || this.basket[i].getName().isEmpty() || this.basket[i].getCategory().isEmpty()) {        //Проверка на null или пустые строки в критичных полях товара Product первого чека
                //System.out.println(String.format("Товар под номером %d в чеке 1 покупателя %s содержит Null или недопустимые значения", i + 1, this.customer));
                return false;
            }
            if (order.basket[i] == null || order.basket[i].getName().isEmpty() || order.basket[i].getCategory().isEmpty()) {     //Проверка на null или пустые строки в критичных полях товаров Product второго чека
                //System.out.println(String.format("Товар под номером %d в чеке 2 покупателя %s содержит Null или недопустимые значения", i + 1, order.customer));
                return false;
            }
            if (!this.basket[i].equals(order.basket[i])) {         //Поэлементное сравнение списков товаров в чеке
                return false;
            }
        }
        return i == this.basket.length;                          //Проверка, что цикл дошел до последнего элемента
    }
}