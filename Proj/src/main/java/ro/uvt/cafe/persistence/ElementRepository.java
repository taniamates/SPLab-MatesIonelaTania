package ro.uvt.cafe.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import ro.uvt.cafe.models.Element;

public interface ElementRepository extends JpaRepository<Element, Integer> {
}