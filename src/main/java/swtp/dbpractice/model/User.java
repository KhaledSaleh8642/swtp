package swtp.dbpractice.model;

import jakarta.persistence.*;

import java.sql.Timestamp;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "users")
@NamedQueries({
        @NamedQuery(name = "getAllUsers", query = "SELECT u FROM User u"),
        @NamedQuery(name =  "findUserByName",
                        query = "SELECT u FROM User u WHERE u.username= :username")
})
public class User {
    @Column(name = "user_id")
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int userid;
    private String username;
    private String email;
    @Column(name =  "password_hash")
    private byte[] passwordHash;
    @Column(name = "password_salt")
    private byte[] passwordSalt;
    @Column(name = "created_at")
    private Timestamp createdAt;

    public int getUserid() {
        return userid;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return getUserid() == user.getUserid() && Objects.equals(getUsername(), user.getUsername()) && Objects.equals(getEmail(), user.getEmail()) && Objects.deepEquals(getPasswordHash(), user.getPasswordHash()) && Objects.deepEquals(getPasswordSalt(), user.getPasswordSalt()) && Objects.equals(getCreatedAt(), user.getCreatedAt());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getUserid(), getUsername(), getEmail(), Arrays.hashCode(getPasswordHash()), Arrays.hashCode(getPasswordSalt()), getCreatedAt());
    }

    public void setUserid(int userid) {
        this.userid = userid;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public byte[] getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(byte[] passwordHash) {
        this.passwordHash = passwordHash;
    }

    public byte[] getPasswordSalt() {
        return passwordSalt;
    }

    public void setPasswordSalt(byte[] passwordSalt) {
        this.passwordSalt = passwordSalt;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }

    @OneToMany(mappedBy = "userOffer")
    private List<Offer> offers;
    @OneToMany(mappedBy = "userBid")
    private List<Bid> bid;
}
