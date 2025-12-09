package com.upc.apiemiliocapristan.security.repositories;
import com.upc.apiemiliocapristan.security.entities.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role, Long> {
}
