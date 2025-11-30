import java.sql.Date;

public class LostItem {
    private int lostId;
    private int userId;
    private String itemName;
    private String category;
    private String description;
    private String lostPlace;
    private Date lostDate;
    private String status;

    public LostItem() {}

    public LostItem(int lostId, int userId, String itemName, String category,
                    String description, String lostPlace, Date lostDate, String status) {
        this.lostId = lostId;
        this.userId = userId;
        this.itemName = itemName;
        this.category = category;
        this.description = description;
        this.lostPlace = lostPlace;
        this.lostDate = lostDate;
        this.status = status;
    }

    public LostItem(int userId, String itemName, String category,
                    String description, String lostPlace, Date lostDate, String status) {
        this.userId = userId;
        this.itemName = itemName;
        this.category = category;
        this.description = description;
        this.lostPlace = lostPlace;
        this.lostDate = lostDate;
        this.status = status;
    }

    public int getLostId() {
        return lostId;
    }
    public void setLostId(int lostId) {
        this.lostId = lostId;
    }
    public int getUserId() {
        return userId;
    }
    public void setUserId(int userId) {
        this.userId = userId;
    }
    public String getItemName() {
        return itemName;
    }
    public void setItemName(String itemName) {
        this.itemName = itemName;
    }
    public String getCategory() {
        return category;
    }
    public void setCategory(String category) {
        this.category = category;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public String getLostPlace() {
        return lostPlace;
    }
    public void setLostPlace(String lostPlace) {
        this.lostPlace = lostPlace;
    }
    public Date getLostDate() {
        return lostDate;
    }
    public void setLostDate(Date lostDate) {
        this.lostDate = lostDate;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
}
