package in.ac.dbms.project;

import java.util.List;
import java.sql.ResultSet;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.SQLException;
import java.util.ArrayList;

public class ProductDaoImpl implements ProductDao {

    @Override
    public List<Product> getAllProducts(String tableName) {
        Connection con = null;
        Statement st = null;
        ResultSet rs = null;

        String sql = "SELECT * FROM " + tableName;
        List<Product> productList = new ArrayList<>();
        Product products;

        try {
            con = JdbcUtilities.getConnection("ecommerce");
            st = con.createStatement();
            rs = st.executeQuery(sql);

            while (rs.next()) {
                products = new Product(rs.getInt("PID"),
                        rs.getString("PName"),
                        rs.getString("Descp"),
                        rs.getDouble("Price"));
                productList.add(products);
            }
        } catch (SQLException sqle) {
            System.out.println("DaoImpl - getAllProducts " + sqle);
        } finally {
            try {
                if (rs != null) {
                    rs.close();
                }
            } catch (SQLException ignored) {
            }
            try {
                if (st != null) {
                    st.close();
                }
            } catch (SQLException ignored) {
            }
            try {
                if (con != null) {
                    con.close();
                }
            } catch (SQLException ignored) {
            }
        }

        return productList;
    }
    @Override
    public int insert(Product product){
        Connection con = null;
        PreparedStatement pst = null;
        
        String sql = "insert into cart values(?,?,?,?)";
        int n = 0;
        try{
            con = JdbcUtilities.getConnection("ecommerce");
            pst = con.prepareStatement(sql);
            pst.setInt(1,product.getPID());
            pst.setString(2, product.getPName());
            pst.setString(3,product.getDescp());
            pst.setDouble(4,product.getPrice());
            
            n = pst.executeUpdate();
        }
        catch(SQLException sqle){
            System.out.println("Cart insert "+ sqle);
        }
        return n;
    }
    @Override
    public int delete(int PID) {
        Connection con = null;
        PreparedStatement pst = null;
        String sql = "delete from cart where PID = ?";
        
        int n = 0;
        try{
            con = JdbcUtilities.getConnection("ecommerce");
            pst = con.prepareStatement(sql);
            pst.setInt(1,PID);
            n = pst.executeUpdate();
        }
        catch(SQLException sqle){
            System.out.println("ProductDaoImpl delete" + sqle);
        }
        
        return n;
    }
    

}
