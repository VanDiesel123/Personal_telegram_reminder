package com.vandieselbot.repository;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.vandieselbot.database.DatabaseConnection;

public class UserRepository {
    public void saveUser(long userid, String username){
        String sql = " INSERT INTO users(user_id, username) VALUES(?, ?) ON CONFLICT(user_id) DO NOTHING";
        try(Connection connection = DatabaseConnection.getConnect();
            PreparedStatement statement = connection.prepareStatement(sql)){
                statement.setLong(1, userid);
                statement.setString(2, username);
                statement.executeUpdate();
                
        }catch(SQLException e){
            e.printStackTrace();
        }
    }
}
