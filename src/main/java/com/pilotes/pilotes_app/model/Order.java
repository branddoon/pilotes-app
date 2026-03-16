package com.pilotes.pilotes_app.model;

import java.io.Serializable;
import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * JPA entity representing a pilotes order stored in the {@code orders} table.
 *
 * <p>Each order belongs to exactly one {@link User} and holds information about
 * the delivery address, number of pilotes, computed total and its current status.</p>
 *
 * @author Pilotes Team
 */
@Entity
@Table(name = "orders")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Order implements Serializable {

    /** Serial version UID for serialization compatibility. */
    private static final long serialVersionUID = 1L;

    /** Auto-generated primary key. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    /** Street address where the order should be delivered. */
    @Column(name = "address")
    private String deliveryAddress;

    /** Number of pilotes included in this order. */
    @Column(name = "pilotes")
    private Long numberOfPilotes;

    /** Computed total price of the order (numberOfPilotes × 1.33). */
    @Column(name = "total")
    private BigDecimal orderTotal;

    /**
     * Current status of the order.
     * {@code true} means the order is active; it switches to {@code false} after 15 seconds.
     */
    @Column(name = "status")
    private boolean status;

    /**
     * The user who placed this order.
     * Loaded lazily to avoid unnecessary joins when only order data is needed.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;
}
