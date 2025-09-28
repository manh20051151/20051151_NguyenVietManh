package com.example.gk02.dao;

import com.example.gk02.model.Employee;
import com.example.gk02.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EmDao {
    private DBUtil dbUtil;

    public EmDao(DBUtil dbUtil) {
        this.dbUtil = dbUtil;
    }

    public List<Employee> listByDep(int id){
        String sql = "SELECT id, name, department_id, salary FROM employees WHERE department_id = ?";
        Connection connection = dbUtil.getConnection();
        List<Employee> employees =new ArrayList<>();
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1,id);
            ResultSet rs = ps.executeQuery();
            while (rs.next()){
                Employee employee = new Employee();
                employee.setId(rs.getInt("id"));
                employee.setName(rs.getString("name"));
                employee.setDepartmentId(rs.getInt("department_id"));
                employee.setSalary(rs.getDouble("salary"));
                employees.add(employee);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return employees;
    }

    public List<Employee> getAll(){
        String sql = "SELECT id, name, department_id, salary FROM employees";
        Connection connection = dbUtil.getConnection();
        List<Employee> employees = new ArrayList<>();
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()){
                Employee employee = new Employee();
                employee.setId(rs.getInt("id"));
                employee.setName(rs.getString("name"));
                employee.setDepartmentId(rs.getInt("department_id"));
                employee.setSalary(rs.getDouble("salary"));

                employees.add(employee);

            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return employees;
    }

    public boolean addEmp (Employee employee){
        String sql = "INSERT INTO employees (id, name, department_id, salary ) VALUES (? ,? ,? ,? )";
        Connection connection = dbUtil.getConnection();
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, employee.getId());
            ps.setString(2, employee.getName());
            ps.setInt(3, employee.getDepartmentId());
            ps.setDouble(4, employee.getSalary());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public Employee empById(int id){
        String sql = "SELECT id, name, department_id, salary FROM employees WHERE  id = ?";
        Connection connection = dbUtil.getConnection();
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                Employee employee = new Employee();
                employee.setId(rs.getInt("id"));
                employee.setName(rs.getString("name"));
                employee.setDepartmentId(rs.getInt("department_id"));
                employee.setSalary(rs.getDouble("salary"));
                return employee;
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    public boolean updateEmp(Employee employee){
        String sql = "UPDATE employees SET  name = ?, department_id = ?, salary = ? WHERE id = ?";
        Connection connection = dbUtil.getConnection();
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, employee.getName());
            ps.setInt(2, employee.getDepartmentId());
            ps.setDouble(3, employee.getSalary());
            ps.setInt(4, employee.getId());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean deleteEmp(int id){
        String sql = "DELETE FROM employees WHERE id = ?";
        Connection connection = dbUtil.getConnection();
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    public List<Employee> timKiem(double min, double max){
        String sql = "SELECT id, name, department_id, salary FROM employees WHERE salary BETWEEN ? AND  ?";
        Connection connection = dbUtil.getConnection();
        List<Employee> employees = new ArrayList<>();
        try {
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setDouble(1, min);
            statement.setDouble(2, max);
            ResultSet resultSet =  statement.executeQuery();

            while (resultSet.next()){
                Employee employee = new Employee();
                employee.setId(resultSet.getInt("id"));
                employee.setName(resultSet.getString("name"));
                employee.setDepartmentId(resultSet.getInt("department_id"));
                employee.setSalary(resultSet.getInt("salary"));

                employees.add(employee);

            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return employees;
    }

    public List<Employee> searchByName(String keyword) {
        List<Employee> employees = new ArrayList<>();
        String sql = "SELECT id, name, department_id, salary FROM employees WHERE name LIKE ? ORDER BY name";
        Connection conn = dbUtil.getConnection();
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, "%" + keyword + "%");

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Employee emp = new Employee();
                emp.setId(rs.getInt("id"));
                emp.setName(rs.getString("name"));
                emp.setDepartmentId(rs.getInt("department_id"));
                emp.setSalary(rs.getDouble("salary"));
                employees.add(emp);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return employees;
    }
}
