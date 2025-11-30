import java.sql.Timestamp;

public class MatchRecord {
    private int matchId;
    private int lostId;
    private int foundId;
    private Timestamp matchedOn;
    private String returnStatus;

    public MatchRecord() {}

    public MatchRecord(int matchId, int lostId, int foundId,
                       Timestamp matchedOn, String returnStatus) {
        this.matchId = matchId;
        this.lostId = lostId;
        this.foundId = foundId;
        this.matchedOn = matchedOn;
        this.returnStatus = returnStatus;
    }

    public MatchRecord(int lostId, int foundId, Timestamp matchedOn, String returnStatus) {
        this.lostId = lostId;
        this.foundId = foundId;
        this.matchedOn = matchedOn;
        this.returnStatus = returnStatus;
    }

    public int getMatchId() {
        return matchId;
    }
    public void setMatchId(int matchId) {
        this.matchId = matchId;
    }
    public int getLostId() {
        return lostId;
    }
    public void setLostId(int lostId) {
        this.lostId = lostId;
    }
    public int getFoundId() {
        return foundId;
    }
    public void setFoundId(int foundId) {
        this.foundId = foundId;
    }
    public Timestamp getMatchedOn() {
        return matchedOn;
    }
    public void setMatchedOn(Timestamp matchedOn) {
        this.matchedOn = matchedOn;
    }
    public String getReturnStatus() {
        return returnStatus;
    }
    public void setReturnStatus(String returnStatus) {
        this.returnStatus = returnStatus;
    }
}
