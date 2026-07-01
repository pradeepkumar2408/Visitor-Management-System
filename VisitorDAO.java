package com.wipro.visitor.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.wipro.visitor.bean.VisitorBean;
import com.wipro.visitor.util.DBUtil;

public class VisitorDAO {
	Connection con = DBUtil.getDBConnection();
	public String createRecord(VisitorBean bean) {
		int res = 0;
		try {
			PreparedStatement pst = con.prepareStatement("INSERT INTO VISITOR_TB VALUES (?,?,?,?,?,?)");
			pst.setString(1,bean.getVisitorId());
			pst.setString(2, bean.getVisitorName());
			pst.setString(3, bean.getPurpose());
			pst.setDate(4,new java.sql.Date(bean.getVisitDate().getTime()));
			pst.setString(5, bean.getContactNo());
			pst.setString(6, bean.getRemarks());
			res = pst.executeUpdate();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return res == 0 ? "FAIL" : bean.getVisitorId();
	}
	
	public VisitorBean fetchRecord(String visitorName, Date visitDate) {
		VisitorBean bean = null;
		try {
			PreparedStatement pst = con.prepareStatement("SELECT * FROM VISITOR_TB WHERE VISITORNAME = ? AND VISITDATE = ?");
			pst.setString(1, visitorName);
			pst.setDate(2, new java.sql.Date(visitDate.getTime()));
			ResultSet rs = pst.executeQuery();
			if(rs.next()) {
				bean = new VisitorBean();
				bean.setVisitorId(rs.getString(1));
				bean.setVisitorName(rs.getString(2));
				bean.setPurpose(rs.getString(3));
				bean.setVisitDate(rs.getDate(4));
				bean.setContactNo(rs.getString(5));
				bean.setRemarks(rs.getString(6));
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return bean;
	}
	
	public String generateVisitorID(String visitorName, Date visitDate) {
		String seq_no = "", date = "", name = visitorName.substring(0,2).toUpperCase();
		try {
			PreparedStatement pst = con.prepareStatement("SELECT VISITOR_SEQ.NEXTVAL FROM DUAL");
			ResultSet rs = pst.executeQuery();
			if(rs.next()) {
				seq_no = rs.getString(1);
			}
			DateFormat f = new SimpleDateFormat("yyyyMMdd");
			date = f.format(visitDate);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return date + name + seq_no;
	}
	
	public boolean recordExists(String visitorName, Date visitDate) {
		int res = 0;
		try {
			PreparedStatement pst = con.prepareStatement("SELECT * FROM VISITOR_TB WHERE VISITORNAME = ? AND VISITDATE = ?");
			pst.setString(1, visitorName);
			pst.setDate(2,new java.sql.Date(visitDate.getTime()));
			ResultSet rs = pst.executeQuery();
			if(rs.next()) {
				res = 1;
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return res == 1 ? true : false;
	}
	
	public List<VisitorBean> fetchAllRecords(){
		ArrayList<VisitorBean> res = new ArrayList<>();
		try {
			PreparedStatement pst = con.prepareStatement("SELECT * FROM VISITOR_TB");
			ResultSet rs = pst.executeQuery();
			while(rs.next()) {
				VisitorBean bean = new VisitorBean();
				bean.setVisitorId(rs.getString(1));
				bean.setVisitorName(rs.getString(2));
				bean.setPurpose(rs.getString(3));
				bean.setVisitDate(rs.getDate(4));
				bean.setContactNo(rs.getString(5));
				bean.setRemarks(rs.getString(6));
				res.add(bean);
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return res;
	}
}
