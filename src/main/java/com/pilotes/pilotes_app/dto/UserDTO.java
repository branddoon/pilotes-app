package com.pilotes.pilotes_app.dto;

import java.io.Serializable;
import java.util.List;

/**
 * Data Transfer Object that represents a user in API responses.
 *
 * <p>Includes the user's basic information and the full list of their orders.
 * Implements {@link Serializable} to support potential caching scenarios.</p>
 *
 * @author Pilotes Team
 */
public class UserDTO implements Serializable {

    /** Serial version UID for serialization compatibility. */
    private static final long serialVersionUID = 1L;

    /** Unique identifier of the user. */
    private Long id;

    /** Full name of the user. */
    private String name;

    /** Contact phone number of the user. */
    private String phone;

    /** List of orders associated with this user. */
    private List<OrderDTO> orders;

    /**
     * Returns the user identifier.
     *
     * @return the user id
     */
    public Long getId() {
        return id;
    }

    /**
     * Sets the user identifier.
     *
     * @param id the user id to set
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Returns the full name of the user.
     *
     * @return the user name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the full name of the user.
     *
     * @param name the user name to set
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Returns the phone number of the user.
     *
     * @return the phone number
     */
    public String getPhone() {
        return phone;
    }

    /**
     * Sets the phone number of the user.
     *
     * @param phone the phone number to set
     */
    public void setPhone(String phone) {
        this.phone = phone;
    }

    /**
     * Returns the serial version UID used for serialization.
     *
     * @return the serialVersionUID constant
     */
    public static long getSerialversionuid() {
        return serialVersionUID;
    }

    /**
     * Returns the list of orders belonging to this user.
     *
     * @return list of {@link OrderDTO}
     */
    public List<OrderDTO> getOrders() {
        return orders;
    }

    /**
     * Sets the list of orders belonging to this user.
     *
     * @param orders the orders to set
     */
    public void setOrders(List<OrderDTO> orders) {
        this.orders = orders;
    }
}
