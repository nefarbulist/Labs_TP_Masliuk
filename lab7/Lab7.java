package lab7;

import com.j256.ormlite.dao.Dao;
import com.j256.ormlite.dao.DaoManager;
import com.j256.ormlite.jdbc.JdbcConnectionSource;
import com.j256.ormlite.table.TableUtils;
import java.sql.SQLException;

public class Lab7 {
    static void show(Dao<Product, Integer> products, Category category) throws SQLException {
        System.out.println(category.name);
        for (Product p : products.queryForEq("category_id", category.id))
            System.out.println(p.name + " — " + p.price + " руб.");
    }

    public static void main(String[] args) throws Exception {
        try (JdbcConnectionSource db = new JdbcConnectionSource("jdbc:h2:mem:shop;DATABASE_TO_UPPER=false")) {
            TableUtils.createTable(db, Category.class);
            TableUtils.createTable(db, Product.class);
            Dao<Category, Integer> categories = DaoManager.createDao(db, Category.class);
            Dao<Product, Integer> products = DaoManager.createDao(db, Product.class);

            Category drinks = new Category("Напитки");
            Category coffee = new Category("Кофе");
            categories.create(drinks);
            categories.create(coffee);

            Product latte = new Product("Латте", 250, drinks);
            products.create(latte);
            products.create(new Product("Морс", 120, drinks));
            products.create(new Product("Чай", 100, drinks));
            show(products, drinks);

            latte.category = coffee;
            products.update(latte);
            System.out.println("После переноса латте");
            show(products, drinks);
            show(products, coffee);

            // Морс и чай удалятся по внешнему ключу
            categories.delete(drinks);
            System.out.println("После удаления категории «Напитки»");
            for (Category c : categories.queryForAll())
                show(products, c);
            System.out.println("Всего товаров в базе — " + products.countOf());
        }
    }
}
