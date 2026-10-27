package tech.ruslo.server.database.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tech.ruslo.server.database.entity.Server;

@Repository
public interface ServerRepository extends JpaRepository<Server, Long> {
}