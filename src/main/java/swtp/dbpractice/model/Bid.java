package swtp.dbpractice.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Objects;

@Entity
@Table(name = "bids")
public class Bid {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "bid_id")
    private int bidId;
    @Column(name = "bid_amount")
    private BigDecimal bidAmount;
    @Column(name = "bid_time")
    private Timestamp bidTime;

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Bid bid = (Bid) o;
        return getBidId() == bid.getBidId() && Objects.equals(getBidAmount(), bid.getBidAmount()) && Objects.equals(getBidTime(), bid.getBidTime());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getBidId(), getBidAmount(), getBidTime());
    }

    public int getBidId() {
        return bidId;
    }

    public void setBidId(int bidId) {
        this.bidId = bidId;
    }

    public BigDecimal getBidAmount() {
        return bidAmount;
    }

    public void setBidAmount(BigDecimal bidAmount) {
        this.bidAmount = bidAmount;
    }

    public Timestamp getBidTime() {
        return bidTime;
    }

    public void setBidTime(Timestamp bidTime) {
        this.bidTime = bidTime;
    }

    @ManyToOne
    @JoinColumn(name = "user_id")
    @SuppressWarnings("JpaAttributeTypeInspection")
    private User userBid;
    @ManyToOne
    @JoinColumn(name = "offer_id")
    private Offer offerBid;
}
