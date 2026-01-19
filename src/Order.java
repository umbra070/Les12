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
        if(this.basket == null && order.basket == null){
            return true;
        }
        if (this.basket.length != order.basket.length) {                              //Проверка на равенство длинны массивов списков покупок
            return false;
        }
        for (int i = 0; i < this.basket.length; i++) {
            if(this.basket[i] == null && order.basket[i] == null){
                continue;
            }
            if((this.basket[i] == null && order.basket[i] != null) || (this.basket[i] != null && order.basket[i] == null)){
                return false;
            }
            if((this.basket[i].getName().isEmpty() && !order.basket[i].getName().isEmpty()) || (!this.basket[i].getName().isEmpty() && order.basket[i].getName().isEmpty())){
                return false;
            }
            if((this.basket[i].getCategory().isEmpty() && !order.basket[i].getCategory().isEmpty()) || (!this.basket[i].getCategory().isEmpty() && order.basket[i].getCategory().isEmpty())){
                return false;
            }
            if (!this.basket[i].equals(order.basket[i])) {         //Поэлементное сравнение списков товаров в чеке
                return false;
            }
        }
        return true;
    }
}