import java.sql.Date;

public class FoundItem {
    private int foundId;
    private String foundByName;
    private String contactNo;
    private String itemName;
    private String category;
    private String description;
    private String foundPlace;
    private Date foundDate;
    private String status;

    public FoundItem() {}

    public FoundItem(int foundId, String foundByName, String contactNo,
                     String itemName, String category, String description,
                     String foundPlace, Date foundDate, String status) {
        this.foundId = foundId;
        this.foundByName = foundByName;
        this.contactNo = contactNo;
        this.itemName = itemName;
        this.category = category;
        this.description = description;
        this.foundPlace = foundPlace;
        this.foundDate = foundDate;
        this.status = status;
    }

    public FoundItem(String foundByName, String contactNo,
                     String itemName, String category, String description,
                     String foundPlace, Date foundDate, String status) {
        this.foundByName = foundByName;
        this.contactNo = contactNo;
        this.itemName = itemName;
        this.category = category;
        this.description = description;
        this.foundPlace = foundPlace;
        this.foundDate = foundDate;
        this.status = status;
    }

    public int getFoundId() {
        return foundId;
    }
    public void setFoundId(int foundId) {
        this.foundId = foundId;
    }
    public String getFoundByName() {
        return foundByName;
    }
    public void setFoundByName(String foundByName) {
        this.foundByName = foundByName;
    }
    public String getContactNo() {
        return contactNo;
    }
    public void setContactNo(String contactNo) {
        this.contactNo = contactNo;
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
    public String getFoundPlace() {
        return foundPlace;
    }
    public void setFoundPlace(String foundPlace) {
        this.foundPlace = foundPlace;
    }
    public Date getFoundDate() {
        return foundDate;
    }
    public void setFoundDate(Date foundDate) {
        this.foundDate = foundDate;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
}
