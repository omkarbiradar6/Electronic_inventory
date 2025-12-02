package Servlet;

import java.io.IOException;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import Bean.UserBean;
import DAO.UserLoginDAO;

@WebServlet("/login")
public class UserLoginServlet extends HttpServlet{

	protected void doPost(HttpServletRequest req,HttpServletResponse res) throws ServletException, IOException
	{
		UserLoginDAO DAOobj= new UserLoginDAO();
		
		UserBean ub = DAOobj.checkLogin(req.getParameter("uname"), req.getParameter("pswd"));
		
		if(ub==null)
		{
			req.setAttribute("msg", "Invalid login credientials");
		
			req.getRequestDispatcher("Register.jsp").forward(req, res);	
		}
		else
		{

			ServletContext context = req.getServletContext();
			context.setAttribute("UserBean", ub);
			Cookie c= new Cookie("ck1",ub.getUser_name());
			
			res.addCookie(c);
			req.getRequestDispatcher("Home.jsp").forward(req, res);
			
		}
	}
}
