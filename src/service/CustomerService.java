package service;

import config.DBconfig;
import entity.Customer;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class CustomerService {
    public void addCustomer(Customer customer) throws SQLException
    {
        try
        {
        Connection con= DBconfig.getConnection();
      PreparedStatement ps = con.prepareStatement("Insert into customer(name,phone) values(?,?)");
      ps.setString(1, customer.getName());
      ps.setString(2,customer.getPno());
      ps.executeUpdate();
      ps.close();
      con.close();


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public List<Customer> getCuustomers() throws SQLException{
        List<Customer>list=new ArrayList<>();
        Connection con=DBconfig.getConnection();
        Statement s=con.createStatement();
       ResultSet rs= s.executeQuery("Select * from customer");
       while(rs.next())
       {
           list.add(new Customer(rs.getInt("id"),
                   rs.getString("name"),
                   rs.getString("pno")));
       }

        return list;
    }
}
