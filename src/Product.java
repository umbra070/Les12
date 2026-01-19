import java.util.Objects;

public class Product {
    private int id;
    private String name;            //Написано в рамках учебного пособия, в боевом коде необходимо задать значение по-умолчанию "" во избежание NullException
    private int price;
    private String category;       //Написано в рамках учебного пособия, в боевом коде необходимо задать значение по-умолчанию "" во избежание NullException


    public Product() {

    }

    public Product(int id, String name, int price, String category) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.category = category;
    }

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

    @Override
    public String toString() {
        return String.format("Товар[артикул=%d, название=%s, цена=%d, категория=%s]", id, name, price, category);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {                                                         //Проверка на равенство объектов
            return true;
        }
        if (o == null) {                                                         //Проверка на null
            //System.out.println("Второй товар для сравнения содержит Null");
            return false;
        }
        if (this.getClass() != o.getClass()) {                                   //Проверка на соответствие типов
            //System.out.println("Не верные вводные данные для сравнения");
            return false;
        }
        Product product = (Product) o;
        if (this.id == 0 || this.category == null || this.category.isEmpty()) {               //Проверка на Null, 0 или пустую строку в id и категории второго товара
            //System.out.println("Артикул или категория первого продукта не могут быть пустыми");
            return false;
        }
        if (product.id == 0 || product.category == null || product.category.isEmpty()) {      //Проверка на Null, 0 или пустую строку в id и категории второго товара
            //System.out.println("Артикул или категория второго продукта не могут быть пустыми");
            return false;
        }
        return id == product.id && Objects.equals(this.category, product.category);
    }
}