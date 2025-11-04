package com.cajero.dao;

import com.cajero.db.ConexionMySQL;
import com.cajero.model.Atm;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AtmDAO {

    // Obtener los datos de un cajero (para saber su saldo)
    public Atm getAtmById(int id) {
        Atm atm = null;
        String sql = "SELECT * FROM atms WHERE id = ?";
        ConexionMySQL conn = new ConexionMySQL();
        try {
            conn.open();
            PreparedStatement pstm = conn.getConnection().prepareStatement(sql);
            pstm.setInt(1, id);
            ResultSet rs = pstm.executeQuery();
            if (rs.next()) {
                atm = new Atm();
                atm.setId(rs.getInt("id"));
                atm.setLocation(rs.getString("location"));
                atm.setBalance(rs.getDouble("balance"));
            }
        } catch (SQLException e) {
            System.err.println("Error al consultar cajero: " + e.getMessage());
        } finally {
            conn.close();
        }
        return atm;
    }

    // Actualizar el saldo del cajero
    public boolean updateBalance(Atm atm) {
        boolean exito = false;
        String sql = "UPDATE atms SET balance = ? WHERE id = ?";
        ConexionMySQL conn = new ConexionMySQL();
        try {
            conn.open();
            PreparedStatement pstm = conn.getConnection().prepareStatement(sql);
            pstm.setDouble(1, atm.getBalance());
            pstm.setInt(2, atm.getId());
            int filasAfectadas = pstm.executeUpdate();
            if (filasAfectadas > 0) {
                exito = true;
            }
        } catch (SQLException e) {
            System.err.println("Error al actualizar saldo de cajero: " + e.getMessage());
        } finally {
            conn.close();
        }
        return exito;
    }
}