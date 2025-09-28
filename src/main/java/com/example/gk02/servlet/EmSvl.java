package com.example.gk02.servlet;

import com.example.gk02.HelloServlet;
import com.example.gk02.dao.DepDao;
import com.example.gk02.dao.EmDao;
import com.example.gk02.model.Department;
import com.example.gk02.model.Employee;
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

@WebServlet("/employees")
public class EmSvl extends HttpServlet {
    @Resource(name = "jdbc/bai05")
    private DataSource dataSource;

    private EmDao emDao;
    private DepDao depDao;

    @Override
    public void init() throws ServletException {
        super.init();
        DBUtil dbUtil = new DBUtil(dataSource);
        emDao = new EmDao(dbUtil);
        depDao = new DepDao(dbUtil);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");

        if(action == null){
            action = "list";
        }

        switch (action){
            case "list":
                listEm(req,resp);
                break;
            case "add":
                List<Department> departments = depDao.getAll();
                req.setAttribute("departments", departments);
                req.getRequestDispatcher("/add-emp.jsp").forward(req,resp);
                break;
            case "update":
                String idS = req.getParameter("id");
                Employee  employee = emDao.empById(Integer.parseInt(idS));
                req.setAttribute("employee", employee);
                req.getRequestDispatcher("/update-emp.jsp").forward(req,resp);
                break;
            case "delete":
                String idSd = req.getParameter("id");
                emDao.deleteEmp(Integer.parseInt(idSd));
                resp.sendRedirect("employees?action=list");
                break;
//            case "timkiem":
//                String minStr = req.getParameter("min");
//                String maxStr = req.getParameter("max");
//                Double min = Double.parseDouble(minStr);
//                Double max = Double.parseDouble(maxStr);
//                List<Employee> employees = emDao.timKiem(min, max);
//                req.setAttribute("employees", employees);
//                req.getRequestDispatcher("/list-em.jsp").forward(req,resp);
//                break;
            case "timkiemLike":
                String keyword = req.getParameter("keyword");
                List<Employee> employees = emDao.searchByName(keyword);
                req.setAttribute("employees", employees);
                req.getRequestDispatcher("/list-em.jsp").forward(req,resp);
                break;
            default:
                listEm(req,resp);
                break;
        }
    }

    private void listEm (HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String idS = req.getParameter("id");
        if (idS == null){
            List<Employee> employees = emDao.getAll();
            req.setAttribute("employees", employees);
            req.getRequestDispatcher("/list-em.jsp").forward(req, resp);
        } else {
            List<Employee> employees =emDao.listByDep(Integer.parseInt(idS));
            req.setAttribute("employees", employees);
            req.getRequestDispatcher("/list-em.jsp").forward(req, resp);
        }

    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");

        if("add".equals(action)){
            String name = req.getParameter("name");
            String departmentIdS = req.getParameter("departmentId");
            String salaryS = req.getParameter("salary");

            Employee employee = new Employee();
            employee.setName(name);
            employee.setDepartmentId(Integer.parseInt(departmentIdS));
            employee.setSalary(Double.parseDouble(salaryS));

            emDao.addEmp(employee);

            resp.sendRedirect("employees?action=list");
        } else if ("update".equals(action)) {

            String idS = req.getParameter("id");
            String nameS = req.getParameter("name");
            String departmentIdS = req.getParameter("departmentId");
            String salaryS = req.getParameter("salary");

            Employee employee =new Employee();
            employee.setId(Integer.parseInt(idS));
            employee.setName(nameS);
            employee.setDepartmentId(Integer.parseInt(departmentIdS));
            employee.setSalary(Double.parseDouble(salaryS));

            emDao.updateEmp(employee);
            resp.sendRedirect("employees?action=list");
        } else {
            listEm(req,resp);
        }
    }
}
