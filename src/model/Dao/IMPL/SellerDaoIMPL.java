package model.Dao.IMPL;

import config.DbException;
import model.Dao.SellerDao;
import model.entites.Department;
import model.entites.Seller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class SellerDaoIMPL implements SellerDao {

    private Connection conn;

    public SellerDaoIMPL(Connection conn) {
        this.conn = conn;
    }

    @Override
    public void insert(Seller obj) {

    }

    @Override
    public void update(Seller obj) {

    }

    @Override
    public void deleteById(Integer id) {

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
        return List.of();
    }
}
