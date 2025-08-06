package kakaomap.entity;


import jakarta.persistence.*;

@Entity
public class Place extends BaseEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String placeName;

    @Embedded
    private Address address;

    protected Place() {
    }

    public Place(String placeName, Address address) {
        this.placeName = placeName;
        this.address = address;
    }

    public Long getId() {
        return id;
    }

    public String getPlaceName() {
        return placeName;
    }

    public Address getAddress() {
        return address;
    }
}
