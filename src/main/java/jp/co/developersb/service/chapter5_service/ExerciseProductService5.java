package jp.co.developersb.service.chapter5_service;

import jp.co.developersb.dto.chapter5_dto.ProductRequest5;
import jp.co.developersb.dto.chapter5_dto.ProductResponse5;
import jp.co.developersb.repository.chapter5_repository.ProductRepository5;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExerciseProductService5 {

    private final ProductRepository5 productRepository;

    public ExerciseProductService5(ProductRepository5 productRepository) {
        this.productRepository = productRepository;
    }

    public ProductResponse5 createProduct(ProductRequest5 request) {
        // TODO: 1.同じ商品名が存在するかを確認し、存在する場合はProductAlreadyExistsExceptionを投げてください

        // TODO: 2.ProductEntity5クラスをEntityとして定義してください

        // TODO: 3.新しく作成した商品をDBに保存してください

        // TODO: 4.新しく作成した商品をProductResponse5に変換してreturnしてください
        return null;
    }

    public List<ProductResponse5> findAllProducts() {
        // TODO: 6.DBから商品一覧を取得し、画面に返すProductResponse5のリストに変換してください
        return null;
    }
}
