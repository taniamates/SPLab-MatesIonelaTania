package ro.uvt.cafe.persistence;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ro.uvt.cafe.models.CompositeElement;
import ro.uvt.cafe.models.Element;

public interface ElementRepository extends JpaRepository<Element, Integer> {

    @Query("select parent from CompositeElement parent join parent.children child where child.id = :id")
    Optional<CompositeElement> findParentOf(@Param("id") Integer id);
}