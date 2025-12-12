package music.data;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import music.business.Download;
import music.data.util.ConnectionPool;
import music.data.util.DBUtil;

/**
 *
 * @author hassanzmn
 */
public class DownloadDB {
    public static void insert(Download download){
        ConnectionPool pool = ConnectionPool.getInstance();
        Connection connection = pool.getConnection();
        PreparedStatement ps = null;
        ResultSet rs = null;

        String query = "INSERT INTO Download "
                + "(UserID, DownloadDate, ProductCode) "
                + "VALUES "
                + "(?, NOW(), ?)";
        try {
            ps = connection.prepareStatement(query);
            ps.setLong(1, download.getUser().getId());
            ps.setString(2, download.getProductCode());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println(e);
        } finally {
            DBUtil.closeResultSet(rs);
            DBUtil.closePreparedStatement(ps);
            pool.freeConnection(connection);
        }
    }
}
