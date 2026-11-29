package com.example.taskmanager.repositories;

import com.example.taskmanager.entities.User;
import com.example.taskmanager.projections.UserDetailsProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    @Query(nativeQuery = true, value = "SELECT u.email AS username, u.password, r.id AS roleId, r.authority " +
            "FROM tb_user u " +
            "INNER JOIN tb_user_role ur ON u.id = ur.user_id " +
            "INNER JOIN tb_role r ON r.id = ur.role_id " +
            "WHERE u.email = :email")
    List<UserDetailsProjection> searchUserAndRolesByUsername(String email);

    Optional<User> findByEmail(String email);
}
