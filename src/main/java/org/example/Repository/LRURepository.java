package org.example.Repository;

import org.example.Entity.LRUEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface LRURepository extends JpaRepository<LRUEntity,Long> {

   Optional<LRUEntity> findByOrder(int order);

   Optional<LRUEntity> findByKey(String key);
}
