package com.marketapp.demo.service;

import com.marketapp.demo.model.Category;
import com.marketapp.demo.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    public List<Category> listarCategorias() {
        return categoryRepository.findAll();
    }

    public void guardarCategoria(Category categoria) {
        categoryRepository.save(categoria);
    }

    public void eliminarCategoria(Long id) {
        categoryRepository.deleteById(id);
    }
}
