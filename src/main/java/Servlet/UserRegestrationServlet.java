package Servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import Bean.UserBean;
import DAO.UserRegisterDAO;

@WebServlet("/reg")
public class UserRegestrationServlet extends HttpServlet
{

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException 
	{
		PrintWriter out = res.getWriter();
		
		UserBean bean = new UserBean();
		
		String userName = req.getParameter("uname");
        String email = req.getParameter("umail");
        String password = req.getParameter("upwd");
        String confirmPassword = req.getParameter("ucpswd");
        
        
        if(userName.equals(null))
        {
        		req.setAttribute("msg", "Invalid Username or Password!");
            req.getRequestDispatcher("Register.jsp").forward(req, res);

        }
		
	    if (!password.equals(confirmPassword) && password.length()>8) {
            req.setAttribute("error", "Passwords do not match!");
            req.getRequestDispatcher("Register.jsp").forward(req, res);
            return;
        }
		
		bean.setUser_name(req.getParameter("uname"));
		bean.setPassword(req.getParameter("upwd"));
		bean.setEmail_id(req.getParameter("umail"));
		
		 
		UserRegisterDAO dao_obj = new UserRegisterDAO();
		
		int rowCount = dao_obj.insertData(bean);
		

		if (rowCount == 0) {
            req.setAttribute("msg", "Data Not Inserted");
            req.getRequestDispatcher("Register.jsp").forward(req, res);
        } else {
            req.setAttribute("msg", " Registered Successfully!");
            req.getRequestDispatcher("Register.jsp").forward(req, res);
        }
	}
}

