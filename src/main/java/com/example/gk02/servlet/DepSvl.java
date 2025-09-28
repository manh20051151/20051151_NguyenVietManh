package com.example.gk02.servlet;

import com.example.gk02.dao.DepDao;
import com.example.gk02.model.Department;
import com.example.gk02.util.DBUtil;
import jakarta.annotation.Resource;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import javax.sql.DataSource;
import java.io.IOException;
import java.util.List;

@WebServlet("/departments")
public class DepSvl extends HttpServlet {

    @Resource(name = "jdbc/bai05")
    private DataSource dataSource;
    private DepDao depDao;

    @Override
    public void init() throws ServletException {
        super.init();
        DBUtil dbUtil = new DBUtil(dataSource);
        depDao = new DepDao(dbUtil);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");

        if (action == null){
            action = "list";
        }
        switch (action){
            case "list":
                listAll(req,resp);
                break;
            case "add":
                req.getRequestDispatcher("/add-dep.jsp").forward(req,resp);
                break;
            case "update":
                String idSU= req.getParameter("id");
                Department department = depDao.depById(Integer.parseInt(idSU));
                req.setAttribute("department",department);
                req.getRequestDispatcher("/update-dep.jsp").forward(req,resp);
                break;
            case "delete":
                String idS = req.getParameter("id");
                depDao.deleteDep(Integer.parseInt(idS));
                resp.sendRedirect("departments?action=list");
                break;
            default:
                listAll(req,resp);
                break;
        }
    }

    private void listAll(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<Department> departments = depDao.getAll();
        req.setAttribute("departments",departments);
        req.getRequestDispatcher("/list-dep.jsp").forward(req,resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if("add".equals(action)){
            String nameS = req.getParameter("name");
            Department department = new Department();

            department.setName(nameS);
            depDao.addDep(department);

            resp.sendRedirect("departments?action=list");
        } else if ("update".equals(action)) {
            String idS = req.getParameter("id");
            String name = req.getParameter("name");
            Department department =new Department();
            department.setId(Integer.parseInt(idS));
            department.setName(name);
            depDao.updateDep(department);
            resp.sendRedirect("departments?action=list");

        } else{
            listAll(req,resp);
        }
    }
}
