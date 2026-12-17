package lab7;

import com.j256.ormlite.field.DatabaseField;
import com.j256.ormlite.table.DatabaseTable;

@DatabaseTable(tableName = "products")
public class Product {
    @DatabaseField(generatedId = true)
    int id;

    @DatabaseField(canBeNull = false)
    String name;

    @DatabaseField
    int price;

    @DatabaseField(foreign = true, columnName = "category_id", canBeNull = false,
            columnDefinition = "INT NOT NULL REFERENCES categories(id) ON DELETE CASCADE")
    Category category;

    public Product() {}

    Product(String name, int price, Category category) {
        this.name = name;
        this.price = price;
        this.category = category;
    }
}
