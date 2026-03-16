package com.pilotes.pilotes_app.service;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pilotes.pilotes_app.dao.OrderDao;
import com.pilotes.pilotes_app.dao.UserDao;
import com.pilotes.pilotes_app.dto.OrderDTO;
import com.pilotes.pilotes_app.dto.UserDTO;
import com.pilotes.pilotes_app.model.Order;
import com.pilotes.pilotes_app.model.User;
import com.pilotes.pilotes_app.resquest.SaveOrderRequest;

import jakarta.transaction.Transactional;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

/**
 * Service implementation containing the core business logic for the Pilotes application.
 *
 * <p>Handles user retrieval, order creation (including automatic status expiration),
 * and name-based user search operations.</p>
 *
 * @author Pilotes Team
 */
@Service
@Transactional
public class PilotesServiceImpl {

    /** Unit price of a single pilote used to compute the order total. */
    private static final BigDecimal PILOTE_UNIT_PRICE = new BigDecimal("1.33");

    /** Delay in seconds before an order status is automatically set to inactive. */
    private static final long ORDER_EXPIRY_SECONDS = 15L;

    /** Repository for {@link User} entities. */
    @Autowired
    private UserDao userDao;

    /** Repository for {@link Order} entities. */
    @Autowired
    private OrderDao orderDao;

    /**
     * Retrieves all users from the database together with their orders.
     *
     * @return a list of {@link UserDTO} representing all registered users
     */
    public List<UserDTO> getAllUsers() {
        return mapUsersToDto(userDao.findAll());
    }

    /**
     * Creates and persists a new order for the specified user.
     *
     * <p>The order total is calculated as {@code numberOfPilotes × 1.33}.
     * The order is initially set to active ({@code status = true}) and
     * automatically expires ({@code status = false}) after {@value #ORDER_EXPIRY_SECONDS} seconds.</p>
     *
     * @param saveOrderRequest validated request containing userId, deliveryAddress and numberOfPilotes
     */
    public void saveOrder(SaveOrderRequest saveOrderRequest) {
        Order order = new Order();
        order.setNumberOfPilotes(saveOrderRequest.getNumberOfPilotes());
        order.setOrderTotal(PILOTE_UNIT_PRICE.multiply(BigDecimal.valueOf(saveOrderRequest.getNumberOfPilotes())));
        order.setDeliveryAddress(saveOrderRequest.getDeliveryAddress());
        order.setStatus(true);

        User user = userDao.findById(saveOrderRequest.getUserId()).get();
        order.setUser(user);
        orderDao.save(order);

        Mono.delay(Duration.ofSeconds(ORDER_EXPIRY_SECONDS))
                .subscribeOn(Schedulers.boundedElastic())
                .subscribe(e -> {
                    order.setStatus(false);
                    orderDao.save(order);
                });
    }

    /**
     * Finds all users whose name contains the given substring.
     *
     * @param name the substring to search for (case-sensitive)
     * @return a list of matching {@link UserDTO}, empty if none found
     */
    public List<UserDTO> findByNameContains(String name) {
        return mapUsersToDto(userDao.findByNameContaining(name));
    }

    /**
     * Finds all users whose name starts with the given prefix.
     *
     * @param name the prefix to match at the beginning of the name (case-sensitive)
     * @return a list of matching {@link UserDTO}, empty if none found
     */
    public List<UserDTO> findByNameStarsWith(String name) {
        return mapUsersToDto(userDao.findByNameStartsWith(name));
    }

    /**
     * Converts a list of {@link User} entities to a list of {@link UserDTO} objects.
     *
     * <p>Each user's orders are individually mapped to {@link OrderDTO}.</p>
     *
     * @param users the list of entities to convert
     * @return a list of DTOs ready to be returned in API responses
     */
    public List<UserDTO> mapUsersToDto(List<User> users) {
        return users.stream().map(user -> {
            UserDTO userDto = new UserDTO();
            userDto.setId(user.getId());
            userDto.setName(user.getName());
            userDto.setPhone(user.getPhone());

            List<OrderDTO> orders = new ArrayList<>();
            for (Order order : user.getOrders()) {
                OrderDTO orderDto = new OrderDTO();
                orderDto.setDeliveryAddress(order.getDeliveryAddress());
                orderDto.setId(order.getId());
                orderDto.setNumberOfPilotes(order.getNumberOfPilotes());
                orderDto.setOrderTotal(order.getOrderTotal());
                orderDto.setStatus(order.isStatus());
                orders.add(orderDto);
            }

            userDto.setOrders(orders);
            return userDto;
        }).collect(Collectors.toList());
    }
}
