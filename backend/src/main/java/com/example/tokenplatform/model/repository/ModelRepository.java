package com.example.tokenplatform.model.repository;
import com.example.tokenplatform.model.entity.Model;import java.util.Optional;import org.springframework.data.jpa.repository.JpaRepository;
public interface ModelRepository extends JpaRepository<Model,Long>{Optional<Model> findByModelCodeAndEnabledTrue(String code);}

