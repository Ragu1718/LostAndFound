import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MatchDAO {

    // Auto-match OPEN lost & found items by item_name, category, and place
    public int autoMatchItems() {
        int matchesCreated = 0;

        String sqlPairs =
            "SELECT l.lost_id, f.found_id " +
            "FROM lost_items l " +
            "JOIN found_items f ON " +
            "    l.item_name = f.item_name " +
            "    AND IFNULL(l.category, '') = IFNULL(f.category, '') " +
            "    AND IFNULL(l.lost_place, '') = IFNULL(f.found_place, '') " +
            "WHERE l.status = 'OPEN' AND f.status = 'OPEN'";

        String sqlExists =
            "SELECT 1 FROM match_records WHERE lost_id = ? AND found_id = ?";

        String sqlInsert =
            "INSERT INTO match_records (lost_id, found_id, matched_on, return_status) " +
            "VALUES (?, ?, NOW(), 'PENDING')";

        String sqlUpdateLost = "UPDATE lost_items SET status = 'MATCHED' WHERE lost_id = ?";
        String sqlUpdateFound = "UPDATE found_items SET status = 'MATCHED' WHERE found_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement psPairs = conn.prepareStatement(sqlPairs);
             PreparedStatement psExists = conn.prepareStatement(sqlExists);
             PreparedStatement psInsert = conn.prepareStatement(sqlInsert);
             PreparedStatement psUpdLost = conn.prepareStatement(sqlUpdateLost);
             PreparedStatement psUpdFound = conn.prepareStatement(sqlUpdateFound);
             ResultSet rsPairs = psPairs.executeQuery()) {

            while (rsPairs.next()) {
                int lostId = rsPairs.getInt("lost_id");
                int foundId = rsPairs.getInt("found_id");

                // Check if already matched
                psExists.setInt(1, lostId);
                psExists.setInt(2, foundId);
                try (ResultSet rsEx = psExists.executeQuery()) {
                    if (rsEx.next()) {
                        continue; // already have a match record
                    }
                }

                // Insert match record
                psInsert.setInt(1, lostId);
                psInsert.setInt(2, foundId);
                int rows = psInsert.executeUpdate();
                if (rows > 0) {
                    matchesCreated++;

                    // Update statuses
                    psUpdLost.setInt(1, lostId);
                    psUpdLost.executeUpdate();

                    psUpdFound.setInt(1, foundId);
                    psUpdFound.executeUpdate();
                }
            }

        } catch (SQLException e) {
            System.out.println("Error during auto-matching items.");
            e.printStackTrace();
        }

        return matchesCreated;
    }

    public List<MatchRecord> getAllMatchRecords() {
        String sql = "SELECT * FROM match_records";
        List<MatchRecord> list = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                MatchRecord m = new MatchRecord();
                m.setMatchId(rs.getInt("match_id"));
                m.setLostId(rs.getInt("lost_id"));
                m.setFoundId(rs.getInt("found_id"));
                m.setMatchedOn(rs.getTimestamp("matched_on"));
                m.setReturnStatus(rs.getString("return_status"));
                list.add(m);
            }
        } catch (SQLException e) {
            System.out.println("Error fetching match records.");
            e.printStackTrace();
        }
        return list;
    }

    // Optional: mark match as returned (update statuses)
    public void markReturned(int matchId) {
        String sqlGet = "SELECT lost_id, found_id FROM match_records WHERE match_id = ?";
        String sqlUpdateMatch = "UPDATE match_records SET return_status = 'RETURNED' WHERE match_id = ?";
        String sqlUpdateLost = "UPDATE lost_items SET status = 'RETURNED' WHERE lost_id = ?";
        String sqlUpdateFound = "UPDATE found_items SET status = 'RETURNED' WHERE found_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement psGet = conn.prepareStatement(sqlGet);
             PreparedStatement psUpdMatch = conn.prepareStatement(sqlUpdateMatch);
             PreparedStatement psUpdLost = conn.prepareStatement(sqlUpdateLost);
             PreparedStatement psUpdFound = conn.prepareStatement(sqlUpdateFound)) {

            psGet.setInt(1, matchId);
            try (ResultSet rs = psGet.executeQuery()) {
                if (!rs.next()) {
                    System.out.println("No match found with ID: " + matchId);
                    return;
                }
                int lostId = rs.getInt("lost_id");
                int foundId = rs.getInt("found_id");

                psUpdMatch.setInt(1, matchId);
                psUpdMatch.executeUpdate();

                psUpdLost.setInt(1, lostId);
                psUpdLost.executeUpdate();

                psUpdFound.setInt(1, foundId);
                psUpdFound.executeUpdate();

                System.out.println("Match marked as RETURNED and item statuses updated.");
            }

        } catch (SQLException e) {
            System.out.println("Error marking match as returned.");
            e.printStackTrace();
        }
    }
}
