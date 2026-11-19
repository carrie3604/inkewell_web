package jw.web.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import jw.web.Category;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long>
{

}
