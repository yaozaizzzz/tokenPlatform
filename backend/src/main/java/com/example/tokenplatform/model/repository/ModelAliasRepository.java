package com.example.tokenplatform.model.repository;
import com.example.tokenplatform.model.entity.ModelAlias;import java.util.Optional;import org.springframework.data.jpa.repository.JpaRepository;
public interface ModelAliasRepository extends JpaRepository<ModelAlias,Long>{Optional<ModelAlias> findFirstByAliasCodeAndProjectIdAndEnabledTrue(String alias,Long projectId);Optional<ModelAlias> findFirstByAliasCodeAndProjectIdIsNullAndEnabledTrue(String alias);}

