package com.wipro.visitor.service;

import java.util.Date;
import java.util.List;

import com.wipro.visitor.bean.VisitorBean;
import com.wipro.visitor.dao.VisitorDAO;
import com.wipro.visitor.util.InvalidInputException;

public class Administrator {
	VisitorDAO dao = new VisitorDAO();
	public String addRecord(VisitorBean bean) throws InvalidInputException{
		if(bean.getVisitorName() == null || bean.getPurpose() == null || bean.getContactNo() == null || bean.getVisitDate() == null) {
			throw new InvalidInputException();
		}
		if(bean.getVisitorName().length() < 2) {
			return "INVALID VISITOR NAME";
		}
		if(bean.getPurpose().length() < 2) {
			return "INVALID PURPOSE";
		}
		if(bean.getContactNo().length() < 10) {
			return "INVALID CONTACT NUMBER";
		}
		if(dao.recordExists(bean.getVisitorName(), bean.getVisitDate())) {
			return "ALREADY EXISTS";
		}else {
			String seq_no = dao.generateVisitorID(bean.getVisitorName(), bean.getVisitDate());
			bean.setVisitorId(seq_no);
			return dao.createRecord(bean);
		}
	}
		public VisitorBean viewRecord(String visitorName, Date visitDate) {
			return dao.fetchRecord(visitorName, visitDate);
		}
	    
		public List<VisitorBean> viewAllRecords(){
			return dao.fetchAllRecords();
		}
}
