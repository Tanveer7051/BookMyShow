package com.cfs.bms.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name="users")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; //table

    @Column(nullable = false)
    private String name;

    @Column(unique = true, nullable = false,length = 50)
    private String email;

    @Column(nullable = false)
    private String password;

    private String role;

    private String address;

    private String phoneNumber;

    @OneToMany(mappedBy = "user",cascade = CascadeType.ALL)
    private List<Booking> bookings;

    private String activationCode;

    private Boolean isActive;

    // relation with Show
    @ManyToMany(fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(name = "user_shows",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "show_id"))
    private List<Show> shows;

    @PrePersist
    public void prePersist() {
        if (isActive == null) {
            isActive = false;
        }
        if(address == null || address.isEmpty()) {
            address = "Unknown";
        }
    }
}
