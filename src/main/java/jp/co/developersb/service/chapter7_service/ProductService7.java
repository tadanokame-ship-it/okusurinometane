package jp.co.developersb.service.chapter7_service;

import jp.co.developersb.dto.chapter7_dto.ProductForm7;
import jp.co.developersb.entity.chapter7_entity.ProductInfo7;
import jp.co.developersb.repository.chapter7_repository.ProductRepository7;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ProductService7 {

    private final ProductRepository7 productRepository;

    public ProductService7(ProductRepository7 productRepository) {
        this.productRepository = productRepository;
    }

    public List<ProductInfo7> findPublishedProducts() {
        return productRepository.findAllByOrderByIdDesc();
    }

    public List<ProductInfo7> findAllProducts() {
        return productRepository.findAll();
    }

    public ProductInfo7 create(ProductForm7 form) {
        var product = new ProductInfo7(
                form.getRecordDate(),
                form.getMorningTaken(),
                form.getNoonTaken(),
                form.isNightTaken()
        );
        product.setMemo(form.getMemo());

        return productRepository.save(product);
    }

    public ProductInfo7 publish(Long id) {
        var product = productRepository.findById(id).orElseThrow();
        product.setNightTaken(true);
        return productRepository.save(product);
    }

    public ProductInfo7 hide(Long id) {
        var product = productRepository.findById(id).orElseThrow();
        product.setNightTaken(false);
        return productRepository.save(product);
    }
    public void delete(Long id) {
        productRepository.deleteById(id);
    }
}
