package com.pilotes.pilotes_app.resquest;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * Request body for the {@code POST /api/pilotes/saveOrder} endpoint.
 *
 * <p>All fields are mandatory and are validated before the request reaches the service layer.</p>
 *
 * @author Pilotes Team
 */
public class SaveOrderRequest {

    /** Identifier of the user placing the order. Must not be {@code null}. */
    @NotNull(message = "userId is required.")
    private Long userId;

    /** Street address where the order will be delivered. Must not be blank or {@code null}. */
    @NotBlank(message = "deliveryAddress is required.")
    @NotNull(message = "deliveryAddress is required.")
    private String deliveryAddress;

    /** Number of pilotes to include in the order. Must not be {@code null}. */
    @NotNull(message = "numberOfPilotes is required.")
    private Long numberOfPilotes;

    /**
     * Returns the user identifier.
     *
     * @return the userId
     */
    public Long getUserId() {
        return userId;
    }

    /**
     * Sets the user identifier.
     *
     * @param userId the userId to set
     */
    public void setUserId(Long userId) {
        this.userId = userId;
    }

    /**
     * Returns the delivery address.
     *
     * @return the delivery address
     */
    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    /**
     * Sets the delivery address.
     *
     * @param deliveryAddress the delivery address to set
     */
    public void setDeliveryAddress(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }

    /**
     * Returns the number of pilotes in the order.
     *
     * @return the number of pilotes
     */
    public Long getNumberOfPilotes() {
        return numberOfPilotes;
    }

    /**
     * Sets the number of pilotes in the order.
     *
     * @param numberOfPilotes the number of pilotes to set
     */
    public void setNumberOfPilotes(Long numberOfPilotes) {
        this.numberOfPilotes = numberOfPilotes;
    }
}
