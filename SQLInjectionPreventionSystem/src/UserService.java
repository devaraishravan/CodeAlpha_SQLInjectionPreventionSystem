import java.sql.Connection;
import java.sql.PreparedStatement;

public class UserService {

    private static final String VALID_CODE =
            "SECURE2026";

    public void registerUser(
            String username,
            String password,
            String capabilityCode) {

        try {

            if (!capabilityCode.equals(VALID_CODE)) {

                System.out.println(
                        "Access Denied!"
                );
                return;
            }

            String encryptedPassword =
                    AESUtil.encrypt(password);

            Connection con =
                    DBConnection.getConnection();

            String sql =
                    "INSERT INTO users(username,password,capability_code) VALUES(?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, username);
            ps.setString(2, encryptedPassword);
            ps.setString(3, capabilityCode);

            ps.executeUpdate();

            System.out.println(
                    "User Registered Successfully!"
            );

            con.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}