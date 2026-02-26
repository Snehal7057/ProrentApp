package org.techhub.repo;

import org.techhub.dbconfig.DBInitialize;
import org.techhub.model.UserLogin;

public class RegisterUserRepoImpl extends DBInitialize
        implements RegisterUserRepo {

    @Override
    public boolean isAdduser(UserLogin login) {
        try {
            stmt = conn.prepareStatement(
                "INSERT INTO user (name,email,contact,username,password) VALUES (?,?,?,?,?)"
            );

            stmt.setString(1, login.getName());
            stmt.setString(2, login.getEmail());
            stmt.setString(3, login.getContact());
            stmt.setString(4, login.getUsername());
            stmt.setString(5, login.getPassword());

            return stmt.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean isUserExists(String username) {
        try {
            stmt = conn.prepareStatement(
                "SELECT uid FROM `user` WHERE username = ?"
            );
            stmt.setString(1, username);
            rs = stmt.executeQuery();
            return rs.next(); // true if user exists
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

}
