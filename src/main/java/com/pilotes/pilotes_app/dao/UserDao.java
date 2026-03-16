package com.pilotes.pilotes_app.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pilotes.pilotes_app.model.User;

/**
 * Data-access repository for {@link User} entities.
 *
 * <p>Provides CRUD operations inherited from {@link JpaRepository} plus
 * custom derived queries for name-based searches.</p>
 *
 * @author Pilotes Team
 */
@Repository
public interface UserDao extends JpaRepository<User, Long> {

    /**
     * Finds all users whose name contains the given substring.
     *
     * @param name the substring to search for (case-sensitive)
     * @return a list of matching users, or an empty list if none found
     */
    List<User> findByNameContaining(String name);

    /**
     * Finds all users whose name starts with the given prefix.
     *
     * @param name the prefix to match at the start of the name (case-sensitive)
     * @return a list of matching users, or an empty list if none found
     */
    List<User> findByNameStartsWith(String name);
}
