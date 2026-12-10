package model.Dao.IMPL;

import config.DbException;
import model.Dao.DepartmentDao;
import model.entites.Department;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DepartmentDaoIMPL implements DepartmentDao {

    private Connection conn;

    public DepartmentDaoIMPL(Connection conn) {
        this.conn = conn;
    }

    @Override
    public void insert(Department obj) {
        try (PreparedStatement preparedStatement = this.conn.prepareStatement(
                "INSERT INTO department (Name) VALUES (?)")) {

            preparedStatement.setString(1, obj.getName());

            int rowsAffected = preparedStatement.executeUpdate();
            if (rowsAffected < 1) {
                throw new DbException("Erro no insert do departamento: nenhuma linha afetada");
            }
        } catch (SQLException e) {
            throw new DbException("Erro no insert do departamento: " + e.getMessage());
        }
    }

    @Override
    public void update(Department obj) {
        try (PreparedStatement statement = this.conn.prepareStatement(
                "UPDATE department SET Name = ? WHERE Id = ?")) {

            statement.setString(1, obj.getName());
            statement.setInt(2, obj.getId());

            int rows = statement.executeUpdate();
            if (rows < 1) {
                throw new DbException("Erro no Update: departamento não encontrado.");
            }

        } catch (SQLException e) {
            throw new DbException(e.getMessage());
        }
    }
    @Override
    public void deleteById(Integer id) {
        try(PreparedStatement preparedStatement = this.conn.prepareStatement("DELETE FROM department where Id = ?")){
            int result = preparedStatement.executeUpdate();
            if (result < 1) {
                throw new DbException("Erro ao deletar  departamento no meio do processo");
            }
        } catch (SQLException e) {
            throw new DbException("erro no método de deletar departamento: " + e.getMessage());
        }
    }
    @Override
    public Department findById(Integer id) {
        try(PreparedStatement prep = conn.prepareStatement("SELECT * from department where id = ? ")){
            prep.setInt(1,id);
            ResultSet resultSet = prep.executeQuery();
            if (resultSet.next()) {
                return new Department(id,resultSet.getString("Name"));
            }
            return  null;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    @Override
    public List<Department> findAll() {
        try(PreparedStatement statement = this.conn.prepareStatement("select * from department"); ResultSet resultSet = statement.executeQuery() ){
            List<Department> list = new ArrayList<>();
            while (resultSet.next()) {
                list.add(new Department(resultSet.getInt("id"), resultSet.getString("Name")));
            }
            return list;
        } catch (SQLException e) {
            throw new DbException(e.getMessage());
        }
    }
}
