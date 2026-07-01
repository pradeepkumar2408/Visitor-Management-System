package com.wipro.visitor.servlets;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import com.wipro.visitor.bean.VisitorBean;
import com.wipro.visitor.service.Administrator;
import com.wipro.visitor.util.InvalidInputException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/MainServlet")
public class MainServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	Administrator ad = new Administrator();

	public String addRecord(HttpServletRequest request){
		VisitorBean bean = new VisitorBean();
		bean.setVisitorName(request.getParameter("name"));
		bean.setPurpose(request.getParameter("purpose"));
		String dateStr = request.getParameter("date");
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		try {
			Date date = formatter.parse(dateStr);
			bean.setVisitDate(date);
		} catch (Exception e) {
			e.printStackTrace();
		}
		bean.setContactNo(request.getParameter("contactNo"));
		bean.setRemarks(request.getParameter("remarks"));
		String res=null;
		try {
			res=ad.addRecord(bean);
		} catch (InvalidInputException e) {
			e.printStackTrace();
		}
		return res;
	}

	public VisitorBean viewRecord(HttpServletRequest request) {
		String dateStr = request.getParameter("date");
		Date date = null;
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		try {
			date = formatter.parse(dateStr);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return ad.viewRecord(request.getParameter("name"), date);
	}

	public List<VisitorBean> viewAllRecords(HttpServletRequest request) {
		return ad.viewAllRecords();
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String action = request.getParameter("operation");
		if (action.equals("newRecord")) {
				String result = addRecord(request);
				System.out.println(result);
				if (result == null || result.equals("FAIL") || result.equals("Invalid Input")
						|| result.equals("INVALID VISITOR NAME")
						|| result.equals("INVALID PURPOSE")
						|| result.equals("INVALID CONTACT NUMBER")
						|| result.equals("ALREADY EXISTS")) {
					RequestDispatcher rd = request.getRequestDispatcher("/error.html");
					rd.forward(request, response);
				}else {
					RequestDispatcher rd = request.getRequestDispatcher("/success.html");
					rd.forward(request, response);
				}
		}
		if(action.equals("viewRecord")) {
				VisitorBean bean = viewRecord(request);
				request.setAttribute("bean", bean);
				RequestDispatcher rd = request.getRequestDispatcher("/displayVisitor.jsp");
				rd.forward(request, response);
		}
		if(action.equals("viewAllRecords")) {
			List<VisitorBean> bean = viewAllRecords(request);
			request.setAttribute("bean", bean);
			RequestDispatcher rd = request.getRequestDispatcher("/displayAllVisitors.jsp");
			rd.forward(request, response);
		}
		
	}

}
