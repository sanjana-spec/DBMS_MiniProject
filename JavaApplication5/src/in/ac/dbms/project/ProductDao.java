
package in.ac.dbms.project;

import java.util.List;


public interface ProductDao {
    public List<Product> getAllProducts(String tableName);
    public int insert(Product product);
    public int delete(int PID);
}
