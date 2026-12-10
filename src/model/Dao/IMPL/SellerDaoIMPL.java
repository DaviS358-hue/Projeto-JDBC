package model.Dao.IMPL;

import config.DbException;
import model.Dao.SellerDao;
import model.entites.Department;
import model.entites.Seller;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SellerDaoIMPL implements SellerDao {

    private Connection conn;

    public SellerDaoIMPL(Connection conn) {
        this.conn = conn;
    }

    @Override
    public void insert(Seller obj) {
        try(PreparedStatement preparedStatement = this.conn.prepareStatement("INSERT INTO seller (Name, Email, BirthDate, BaseSalary, DepartmentId) \n" +
                "VALUES (?, ?, ?, ?, ?)")){
            this.conn.setAutoCommit(false);
            int result = preparedStatement.executeUpdate();
            if (result < 1) {
                throw new SQLException("Could not update seller");
            }
            this.conn.commit();
        }catch (SQLException e){
            try {
                this.conn.rollback();
            } catch (SQLException ex) {
                throw new RuntimeException(ex);
            }
            throw  new DbException("Erro no método insert: " + e.getMessage());
        }
    }

    @Override
    public void update(Seller obj) {
        try (PreparedStatement statement = this.conn.prepareStatement(
                "UPDATE seller SET Email = ? WHERE Id = ?")) {

            statement.setString(1, obj.getEmail());
            statement.setInt(2, obj.getId());

            int rows = statement.executeUpdate();
            if (rows < 1) {
                throw new DbException("Erro no Update: vendedor não encontrado.");
            }

        } catch (SQLException e) {
            throw new DbException(e.getMessage());
        }
    }

    @Override
    public void deleteById(Integer id) {
        try (PreparedStatement preparedStatement = this.conn.prepareStatement("DELETE FROM seller WHERE Id = ?")) {
            preparedStatement.setInt(1, id);
            int result = preparedStatement.executeUpdate();
            if (result != 1) {
                throw new DbException("Erro em deletar o Seller");
            }
        } catch (SQLException e) {
            throw new DbException("Erro no método de deletar o seller" + e.getMessage());
        }

    }

    @Override
    public Seller findById(Integer id) {
        try (PreparedStatement preparedStatement = this.conn.prepareStatement(
                "SELECT seller.*, department.Name as DepName " +
                        "FROM seller INNER JOIN department " +
                        "ON seller.DepartmentId = department.Id " +
                        "WHERE seller.Id = ?")) {

            preparedStatement.setInt(1, id);

            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    Department department = new Department();
                    department.setId(resultSet.getInt("DepartmentId"));
                    department.setName(resultSet.getString("Name"));
                    return new Seller(resultSet.getInt("Id"), resultSet.getString("Name"), resultSet.getString("Email"), resultSet.getDouble("BaseSalary"), resultSet.getDate("BirthDate"), department);
                }
                return null;
            }
        } catch (SQLException e) {
            throw new DbException("Erro no findById do Seller: " + e.getMessage());
        }
    }

    @Override
    public List<Seller> findAll() {
        try (PreparedStatement prep = this.conn.prepareStatement("SELECT seller.*, department.Name as DepName \n" +
                "FROM seller INNER JOIN department  \n" +
                "ON seller.DepartmentId = department.Id "); ResultSet resultSet = prep.executeQuery();) {

            List<Seller> list = new ArrayList<>();;
            while (resultSet.next()) {
                list.add(new Seller(resultSet.getInt("Id"), resultSet.getString("Name"), resultSet.getString("Email"), resultSet.getDouble("BaseSalary"), resultSet.getDate("BirthDate"), new Department(resultSet.getInt("DepartmentId"),resultSet.getString("Name"))));
            }

            return list;
        } catch (SQLException e) {
            throw new DbException("Erro no método de procurar todos os cellers: " + e.getMessage());
        }
    }
}
