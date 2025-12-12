package music.data;

import music.business.Product;
import music.data.util.ConnectionPool;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import music.data.util.DBUtil;
/**
 *
 * @author hassanzmn
 */
public class ProductDB {
    public static Product selectProduct(String productCode){
        ConnectionPool pool = ConnectionPool.getInstance();
        Connection connect = pool.getConnection();
        PreparedStatement preState = null;
        ResultSet result = null;
        
        String query = "select * from Product where ProductCode = ?";
        
        try{
            preState = connect.prepareStatement(query);
            preState.setString(1, productCode);
            result = preState.executeQuery();
            if (result.next()) {
                Product p = new Product();
                p.setId(result.getLong("ProductID"));
                p.setCode(result.getString("ProductCode"));
                p.setDescription(result.getString("ProductDescription"));
                p.setPrice(result.getDouble("ProductPrice"));
                return p;
            } else {
                return null;
            }
        }catch(SQLException ex){
            System.err.println(ex);
            return null;
        }finally{
            DBUtil.closeResultSet(result);
            DBUtil.closePreparedStatement(preState);
            pool.freeConnection(connect);
        }
    }
    
    public static Product selectProduct(long productID){
        ConnectionPool pool = ConnectionPool.getInstance();
        Connection connect = pool.getConnection();
        PreparedStatement preState = null;
        ResultSet result = null;
        
        String query = "select * from Product where ProductID = ?";
        
        try{
            preState = connect.prepareStatement(query);
            preState.setLong(1, productID);
            result = preState.executeQuery();
            if (result.next()) {
                Product p = new Product();
                p.setId(result.getLong("ProductID"));
                p.setCode(result.getString("ProductCode"));
                p.setDescription(result.getString("ProductDescription"));
                p.setPrice(result.getDouble("ProductPrice"));
                return p;
            } else {
                return null;
            }
        }catch(SQLException ex){
            System.err.println(ex);
            return null;
        }finally{
            DBUtil.closeResultSet(result);
            DBUtil.closePreparedStatement(preState);
            pool.freeConnection(connect);
        }
    }
    
    public static List<Product> selectProducts(){
        ConnectionPool pool = ConnectionPool.getInstance();
        Connection connect = pool.getConnection();
        PreparedStatement preState = null;
        ResultSet result = null;
        
        String query = "select * from Product";
        
        try{
            preState = connect.prepareStatement(query);
            result = preState.executeQuery();
            ArrayList<Product> products = new ArrayList<>();
            while (result.next()) {
                Product p = new Product();
                p.setId(result.getLong("ProductID"));
                p.setCode(result.getString("ProductCode"));
                p.setDescription(result.getString("ProductDescription"));
                p.setPrice(result.getDouble("ProductPrice"));
                products.add(p);
            }
            return products;
        }catch(SQLException ex){
            System.err.println(ex);
            return null;
        }finally{
            DBUtil.closeResultSet(result);
            DBUtil.closePreparedStatement(preState);
            pool.freeConnection(connect);
        }
    }
}
