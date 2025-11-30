import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LostItemDAO {

    public int addLostItem(LostItem item) {
        String sql = "INSERT INTO lost_items " +
                     "(user_id, item_name, category, description, lost_place, lost_date, status) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            if (item.getUserId() > 0) {
                ps.setInt(1, item.getUserId());
            } else {
                ps.setNull(1, Types.INTEGER);
            }
            ps.setString(2, item.getItemName());
            ps.setString(3, item.getCategory());
            ps.setString(4, item.getDescription());
            ps.setString(5, item.getLostPlace());
            ps.setDate(6, item.getLostDate());
            ps.setString(7, item.getStatus());

            int rows = ps.executeUpdate();
            if (rows > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        int id = rs.getInt(1);
                        item.setLostId(id);
                        return id;
                    }
                }
            }
        } catch (SQLException e) {
            System.out.println("Error adding lost item.");
            e.printStackTrace();
        }
        return -1;
    }

    public List<LostItem> getAllLostItems() {
        String sql = "SELECT * FROM lost_items";
        List<LostItem> list = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                LostItem item = new LostItem();
                item.setLostId(rs.getInt("lost_id"));
                item.setUserId(rs.getInt("user_id"));
                item.setItemName(rs.getString("item_name"));
                item.setCategory(rs.getString("category"));
                item.setDescription(rs.getString("description"));
                item.setLostPlace(rs.getString("lost_place"));
                item.setLostDate(rs.getDate("lost_date"));
                item.setStatus(rs.getString("status"));
                list.add(item);
            }
        } catch (SQLException e) {
            System.out.println("Error fetching lost items.");
            e.printStackTrace();
        }
        return list;
    }

    public List<LostItem> getOpenLostItems() {
        String sql = "SELECT * FROM lost_items WHERE status = 'OPEN'";
        List<LostItem> list = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                LostItem item = new LostItem();
                item.setLostId(rs.getInt("lost_id"));
                item.setUserId(rs.getInt("user_id"));
                item.setItemName(rs.getString("item_name"));
                item.setCategory(rs.getString("category"));
                item.setDescription(rs.getString("description"));
                item.setLostPlace(rs.getString("lost_place"));
                item.setLostDate(rs.getDate("lost_date"));
                item.setStatus(rs.getString("status"));
                list.add(item);
            }
        } catch (SQLException e) {
            System.out.println("Error fetching open lost items.");
            e.printStackTrace();
        }
        return list;
    }

    public void updateStatus(int lostId, String status) {
        String sql = "UPDATE lost_items SET status = ? WHERE lost_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, lostId);
            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Error updating lost item status.");
            e.printStackTrace();
        }
    }
}
