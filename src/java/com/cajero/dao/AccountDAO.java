package com.cajero.dao;

import com.cajero.db.ConexionMySQL;
import com.cajero.model.Account;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AccountDAO {

    // Buscar una cuenta por número de tarjeta
    public Account getByCardNumber(String cardNumber) {
        Account acc = null;
        String sql = "SELECT * FROM accounts WHERE card_number = ?";
        ConexionMySQL conn = new ConexionMySQL();
        try {
            conn.open();
            PreparedStatement pstm = conn.getConnection().prepareStatement(sql);
            pstm.setString(1, cardNumber);
            ResultSet rs = pstm.executeQuery();
            if (rs.next()) {
                acc = new Account();
                acc.setId(rs.getInt("id"));
                acc.setCardNumber(rs.getString("card_number"));
                acc.setPin(rs.getString("pin"));
                acc.setBalance(rs.getDouble("balance"));
                acc.setHolderName(rs.getString("holder_name"));
            }
        } catch (SQLException e) {
            System.err.println("Error al consultar cuenta: " + e.getMessage());
        } finally {
            conn.close();
        }
        return acc;
    }

    // Actualizar el saldo de una cuenta
    public boolean updateBalance(Account account) {
        boolean exito = false;
        String sql = "UPDATE accounts SET balance = ? WHERE id = ?";
        ConexionMySQL conn = new ConexionMySQL();
        try {
            conn.open();
            PreparedStatement pstm = conn.getConnection().prepareStatement(sql);
            pstm.setDouble(1, account.getBalance());
            pstm.setInt(2, account.getId());
            int filasAfectadas = pstm.executeUpdate();
            if (filasAfectadas > 0) {
                exito = true;
            }
        } catch (SQLException e) {
            System.err.println("Error al actualizar saldo de cuenta: " + e.getMessage());
        } finally {
            conn.close();
        }
        return exito;
    }
}