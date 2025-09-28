package com.example.gk02.dao;

import com.example.gk02.model.Department;
import com.example.gk02.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DepDao {
    private DBUtil dbUtil;

    public DepDao(DBUtil dbUtil) {
        this.dbUtil = dbUtil;
    }

    public List<Department> getAll(){
        String sql = "SELECT id, name FROM departments";
        Connection connection = dbUtil.getConnection();
        List<Department> departments = new ArrayList<>();
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()){
                Department department = new Department();
                department.setId(rs.getInt("id"));
                department.setName(rs.getString("name"));
                departments.add(department);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return departments;

    }

    public boolean addDep(Department department){
        String sql = "INSERT INTO departments (id, name) VALUES (? ,? )";
        Connection connection = dbUtil.getConnection();
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, department.getId());
            ps.setString(2, department.getName());
            return ps.executeUpdate()>0;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }



    public Department depById(int id){
        String sql = "SELECT id, name FROM departments WHERE id = ?";
        Connection connection = dbUtil.getConnection();
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()){
                Department department= new Department();
                department.setId(rs.getInt("id"));
                department.setName(rs.getString("name"));
                return department;
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    public boolean updateDep(Department department){
        String sql = "UPDATE departments SET name = ? WHERE id = ?";
        Connection connection = dbUtil.getConnection();
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, department.getName());
            ps.setInt(2, department.getId());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean deleteDep(int id){
        String sql = "DELETE FROM departments WHERE id = ?";
        Connection connection = dbUtil.getConnection();
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, id);

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
