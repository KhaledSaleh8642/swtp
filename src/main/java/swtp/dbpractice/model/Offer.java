package swtp.dbpractice.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.security.PrivateKey;
import java.sql.Timestamp;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "offers")
public class Offer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int offerId;
    private String title;
    private String description;
    @Column(name = "starting_price")
    private BigDecimal startingPrice;
    @Column(name = "current_price")
    private BigDecimal currentPrice;
    @Column(name = "end_time")
    private Timestamp endTime;
    @Column(name = "created_at")
    private Timestamp createdAt;
    private String status;

    public int getOfferId() {
        return offerId;
    }

    public void setOfferId(int offerId) {
        this.offerId = offerId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getStartingPrice() {
        return startingPrice;
    }

    public void setStartingPrice(BigDecimal startingPrice) {
        this.startingPrice = startingPrice;
    }

    public BigDecimal getCurrentPrice() {
        return currentPrice;
    }

    public void setCurrentPrice(BigDecimal currentPrice) {
        this.currentPrice = currentPrice;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }

    public Timestamp getEndTime() {
        return endTime;
    }

    public void setEndTime(Timestamp endTime) {
        this.endTime = endTime;
    }

    public String getStatus() {
        return status;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Offer offer = (Offer) o;
        return getOfferId() == offer.getOfferId() && Objects.equals(getTitle(), offer.getTitle()) && Objects.equals(getDescription(), offer.getDescription()) && Objects.equals(getStartingPrice(), offer.getStartingPrice()) && Objects.equals(getCurrentPrice(), offer.getCurrentPrice()) && Objects.equals(getEndTime(), offer.getEndTime()) && Objects.equals(getCreatedAt(), offer.getCreatedAt()) && Objects.equals(getStatus(), offer.getStatus());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getOfferId(), getTitle(), getDescription(), getStartingPrice(), getCurrentPrice(), getEndTime(), getCreatedAt(), getStatus());
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @ManyToOne
    @SuppressWarnings("JpaAttributeTypeInspection")
    @JoinColumn(name = "user_id")
    private User userOffer;
    @OneToMany(mappedBy = "offerBid")
    private List<Bid> bids;
}
