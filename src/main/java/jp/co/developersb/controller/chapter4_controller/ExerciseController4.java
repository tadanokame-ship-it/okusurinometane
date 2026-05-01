package jp.co.developersb.controller.chapter4_controller;

import jp.co.developersb.dto.chapter4_dto.ProductRequest4;
import jp.co.developersb.dto.chapter4_dto.ProductResponse4;
import jp.co.developersb.service.chapter4_service.ExerciseProductService4;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/chapter4-exercise")
public class ExerciseController4 {

    private final ExerciseProductService4 exerciseProductService;

    public ExerciseController4(ExerciseProductService4 exerciseProductService) {
        this.exerciseProductService = exerciseProductService;
    }

    @PostMapping("/product")
    public ProductResponse4 createProduct(@Valid @RequestBody ProductRequest4 request) {
        // TODO: 7.exerciseProductServiceのcreateProductメソッドを呼び出してください
        return null;
    }

    @GetMapping("/product")
    public List<ProductResponse4> findAllProducts() {
        // TODO: 9.exerciseProductServiceのfindAllProductsメソッドを呼び出してください
        return null;
    }
}