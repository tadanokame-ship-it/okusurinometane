package jp.co.developersb.service.chapter4_service;

import jp.co.developersb.dto.chapter4_dto.ProductRequest4;
import jp.co.developersb.dto.chapter4_dto.ProductResponse4;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ExerciseProductService4 {

    private final List<ProductResponse4> products = new ArrayList<>();
    private Long nextId = 1L;

    public ProductResponse4 createProduct(ProductRequest4 request) {
        // TODO: 1.同じ商品名がすでに登録されているか確認してください

        // TODO: 2.同じ商品名が存在する場合はProductAlreadyExistsExceptionを投げてください

        // TODO: 3.新しく作成する商品のインスタンスを生成してください

        // TODO: 4.productsに新しく作成した商品を追加してください

        // TODO: 5.nextIdを1増やしてください

        // TODO: 6.新しく作成した商品をreturnしてください
        return null;
    }

    public List<ProductResponse4> findAllProducts() {
        // TODO: 8.productsをreturnしてください
        return null;
    }
}