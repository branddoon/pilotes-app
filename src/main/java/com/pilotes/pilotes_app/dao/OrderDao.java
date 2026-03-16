package com.pilotes.pilotes_app.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pilotes.pilotes_app.model.Order;

/**
 * Data-access repository for {@link Order} entities.
 *
 * <p>Extends {@link JpaRepository} to provide standard CRUD operations
 * and pagination support out of the box.</p>
 *
 * @author Pilotes Team
 */
@Repository
public interface OrderDao extends JpaRepository<Order, Long> {
}
