package lab7;

import com.j256.ormlite.field.DatabaseField;
import com.j256.ormlite.table.DatabaseTable;

@DatabaseTable(tableName = "categories")
public class Category {
    @DatabaseField(generatedId = true)
    int id;

    @DatabaseField(canBeNull = false)
    String name;

    public Category() {}

    Category(String name) {
        this.name = name;
    }
}
