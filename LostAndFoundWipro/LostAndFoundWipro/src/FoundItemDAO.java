import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FoundItemDAO {

    public int addFoundItem(FoundItem item) {
        String sql = "INSERT INTO found_items " +
                     "(found_by_name, contact_no, item_name, category, description, " +
                     "found_place, found_date, status) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, item.getFoundByName());
            ps.setString(2, item.getContactNo());
            ps.setString(3, item.getItemName());
            ps.setString(4, item.getCategory());
            ps.setString(5, item.getDescription());
            ps.setString(6, item.getFoundPlace());
            ps.setDate(7, item.getFoundDate());
            ps.setString(8, item.getStatus());

            int rows = ps.executeUpdate();
            if (rows > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        int id = rs.getInt(1);
                        item.setFoundId(id);
                        return id;
                    }
                }
            }
        } catch (SQLException e) {
            System.out.println("Error adding found item.");
            e.printStackTrace();
        }
        return -1;
    }

    public List<FoundItem> getAllFoundItems() {
        String sql = "SELECT * FROM found_items";
        List<FoundItem> list = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                FoundItem item = new FoundItem();
                item.setFoundId(rs.getInt("found_id"));
                item.setFoundByName(rs.getString("found_by_name"));
                item.setContactNo(rs.getString("contact_no"));
                item.setItemName(rs.getString("item_name"));
                item.setCategory(rs.getString("category"));
                item.setDescription(rs.getString("description"));
                item.setFoundPlace(rs.getString("found_place"));
                item.setFoundDate(rs.getDate("found_date"));
                item.setStatus(rs.getString("status"));
                list.add(item);
            }
        } catch (SQLException e) {
            System.out.println("Error fetching found items.");
            e.printStackTrace();
        }
        return list;
    }

    public List<FoundItem> getOpenFoundItems() {
        String sql = "SELECT * FROM found_items WHERE status = 'OPEN'";
        List<FoundItem> list = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                FoundItem item = new FoundItem();
                item.setFoundId(rs.getInt("found_id"));
                item.setFoundByName(rs.getString("found_by_name"));
                item.setContactNo(rs.getString("contact_no"));
                item.setItemName(rs.getString("item_name"));
                item.setCategory(rs.getString("category"));
                item.setDescription(rs.getString("description"));
                item.setFoundPlace(rs.getString("found_place"));
                item.setFoundDate(rs.getDate("found_date"));
                item.setStatus(rs.getString("status"));
                list.add(item);
            }
        } catch (SQLException e) {
            System.out.println("Error fetching open found items.");
            e.printStackTrace();
        }
        return list;
    }

    public void updateStatus(int foundId, String status) {
        String sql = "UPDATE found_items SET status = ? WHERE found_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, foundId);
            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Error updating found item status.");
            e.printStackTrace();
        }
    }
}
