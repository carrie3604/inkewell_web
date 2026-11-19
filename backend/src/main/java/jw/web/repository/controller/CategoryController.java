package jw.web.repository.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jw.web.Category;
import jw.web.repository.CategoryRepository;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("api")
public class CategoryController
{
    @Autowired
    private CategoryRepository categoryRepository;

    @GetMapping("/category")
    public Category findCategoryById(@RequestParam("categoryId") final Long id)
    {
        log.info("Load Category id, {}", id);
        return categoryRepository.findById(id).orElseThrow();

    }

}
