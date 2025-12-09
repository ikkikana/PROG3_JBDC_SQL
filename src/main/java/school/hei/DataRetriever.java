package school.hei;

import java.sql.*;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class DataRetriever {

    private DBConnection dbConnection;

    public DataRetriever() {
        dbConnection = new DBConnection();
    }

    public List<Category> getAllCategories() {
        List<Category> categories = new ArrayList<>();
        String sql = "SELECT id, name FROM Product_category";

        try (Connection conn = dbConnection.getDBConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                categories.add(new Category(rs.getInt("id"), rs.getString("name")));
            }

        } catch (SQLException e) {
            System.err.println("Erreur SQL getAllCategories : " + e.getMessage());
        }

        return categories;
    }

    public List<Product> getProductList(int page, int size) {
        List<Product> products = new ArrayList<>();
        int offset = (page - 1) * size;
        String sql = "SELECT p.id, p.name, p.price, p.creation_datetime, c.id AS cat_id, c.name AS cat_name " +
                "FROM Product p LEFT JOIN Product_category c ON p.id = c.product_id " +
                "ORDER BY p.id LIMIT " + size + " OFFSET " + offset;

        try (Connection conn = dbConnection.getDBConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Category category = null;
                String catName = rs.getString("cat_name");
                if (catName != null) {
                    category = new Category(rs.getInt("cat_id"), catName);
                }
                products.add(new Product(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getTimestamp("creation_datetime").toInstant(),
                        category
                ));
            }

        } catch (SQLException e) {
            System.err.println("Erreur SQL getProductList : " + e.getMessage());
        }

        return products;
    }

    public List<Product> getProductsByCriteria(String productName, String categoryName, Instant creationMin, Instant creationMax) {
        List<Product> products = new ArrayList<>();
        StringBuilder sql = new StringBuilder(
                "SELECT p.id, p.name, p.price, p.creation_datetime, c.id AS cat_id, c.name AS cat_name " +
                        "FROM Product p LEFT JOIN Product_category c ON p.id = c.product_id WHERE 1=1"
        );

        if (productName != null && !productName.isEmpty()) {
            sql.append(" AND p.name ILIKE '%").append(productName).append("%'");
        }
        if (categoryName != null && !categoryName.isEmpty()) {
            sql.append(" AND c.name ILIKE '%").append(categoryName).append("%'");
        }
        if (creationMin != null) {
            sql.append(" AND p.creation_datetime >= '").append(Timestamp.from(creationMin)).append("'");
        }
        if (creationMax != null) {
            sql.append(" AND p.creation_datetime <= '").append(Timestamp.from(creationMax)).append("'");
        }

        try (Connection conn = dbConnection.getDBConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql.toString())) {

            while (rs.next()) {
                Category category = null;
                String catName = rs.getString("cat_name");
                if (catName != null) {
                    category = new Category(rs.getInt("cat_id"), catName);
                }
                products.add(new Product(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getTimestamp("creation_datetime").toInstant(),
                        category
                ));
            }

        } catch (SQLException e) {
            System.err.println("Erreur SQL getProductsByCriteria : " + e.getMessage());
        }

        return products;
    }

    public List<Product> getProductsByCriteria(String productName, String categoryName, Instant creationMin, Instant creationMax, int page, int size) {
        List<Product> allFiltered = getProductsByCriteria(productName, categoryName, creationMin, creationMax);

        int fromIndex = Math.max(0, (page - 1) * size);
        int toIndex = Math.min(allFiltered.size(), fromIndex + size);

        return allFiltered.subList(fromIndex, toIndex);
    }
}
