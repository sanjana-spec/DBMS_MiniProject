
package in.ac.dbms.project;

import in.ac.dbms.project.LoginDao;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LoginDaoImpl implements LoginDao {
    @Override
   public User checkCredentials(String username, String password) {
    User user = null;
    try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/ecommerce", "root", "");
         PreparedStatement stmt = conn.prepareStatement("SELECT Username, Email, Phno, Address FROM user WHERE Username = ? AND Password = ?")) {

        stmt.setString(1, username);
        stmt.setString(2, password);

        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            user = new User(rs.getString("Username"),
                            rs.getString("Email"),
                            rs.getString("Phno"),
                            rs.getString("Address"));
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return user;
}
}
