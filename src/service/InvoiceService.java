package service;

import config.DBconfig;
import entity.Invoice;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class InvoiceService {
    public void assInvoice(Invoice invoice) throws SQLException{
        Connection con= DBconfig.getConnection();
        PreparedStatement ps=con.prepareStatement("INSERT INTO INVOICE (CUST_ID,VID,SID) VALUES(?,?,?)");
        ps.setString();

    }
}
