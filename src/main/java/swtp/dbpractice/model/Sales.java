package swtp.dbpractice.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Objects;

@Entity
@Table(name = "sales")
public class Sales {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "sale_id")
    private int saleId;
    @Column(name = "offer_title")
    private String offerTitle;
    @Column(name = "buyer_name")
    private String buyerName;
    @Column(name = "seller_name")
    private String sellerName;
    @Column(name = "final_price")
    private BigDecimal finalPrice;
    @Column(name = "sale_time")
    private Timestamp saleTime;

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Sales sales = (Sales) o;
        return getSaleId() == sales.getSaleId() && Objects.equals(getOfferTitle(), sales.getOfferTitle()) && Objects.equals(getBuyerName(), sales.getBuyerName()) && Objects.equals(getSellerName(), sales.getSellerName()) && Objects.equals(getFinalPrice(), sales.getFinalPrice()) && Objects.equals(getSaleTime(), sales.getSaleTime());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getSaleId(), getOfferTitle(), getBuyerName(), getSellerName(), getFinalPrice(), getSaleTime());
    }

    public Timestamp getSaleTime() {
        return saleTime;
    }

    public void setSaleTime(Timestamp saleTime) {
        this.saleTime = saleTime;
    }

    public int getSaleId() {
        return saleId;
    }

    public void setSaleId(int saleId) {
        this.saleId = saleId;
    }

    public String getOfferTitle() {
        return offerTitle;
    }

    public void setOfferTitle(String offerTitle) {
        this.offerTitle = offerTitle;
    }

    public String getBuyerName() {
        return buyerName;
    }

    public void setBuyerName(String buyerName) {
        this.buyerName = buyerName;
    }

    public String getSellerName() {
        return sellerName;
    }

    public void setSellerName(String sellerName) {
        this.sellerName = sellerName;
    }

    public BigDecimal getFinalPrice() {
        return finalPrice;
    }

    public void setFinalPrice(BigDecimal finalPrice) {
        this.finalPrice = finalPrice;
    }
}
