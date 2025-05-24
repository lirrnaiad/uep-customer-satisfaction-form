package edu.uep.customersatisfactionform.repository;

import edu.uep.customersatisfactionform.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}