package com.pilotes.pilotes_app.model;

import java.io.Serializable;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * JPA entity representing a registered user stored in the {@code users} table.
 *
 * <p>A user can have multiple {@link Order} entities associated with them.
 * All cascade operations (persist, merge, remove, etc.) are propagated to the orders.</p>
 *
 * @author Pilotes Team
 */
@Entity
@Table(name = "users")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class User implements Serializable {

    /** Serial version UID for serialization compatibility. */
    private static final long serialVersionUID = 1L;

    /** Auto-generated primary key. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    /** Full name of the user. */
    @Column(name = "name")
    private String name;

    /** Contact phone number of the user. */
    @Column(name = "phone")
    private String phone;

    /**
     * List of orders placed by this user.
     * Loaded lazily; all operations cascade to child orders.
     */
    @OneToMany(fetch = FetchType.LAZY, mappedBy = "user", cascade = CascadeType.ALL)
    private List<Order> orders;
}
