package repository;
import org.springframework.data.jpa.repository.JpaRepository;

import model.Request;

import java.util.List;

public interface RequestRepo extends JpaRepository<Request, Long> {
    List<Request> findByUserId(Long userId);
}
