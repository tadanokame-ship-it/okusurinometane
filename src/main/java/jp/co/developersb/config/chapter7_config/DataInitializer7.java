package jp.co.developersb.config.chapter7_config;

import jp.co.developersb.entity.chapter7_entity.AppUser7;
import jp.co.developersb.entity.chapter7_entity.ProductInfo7;
import jp.co.developersb.entity.chapter7_entity.Role7;
import jp.co.developersb.repository.chapter7_repository.AppUserRepository7;
import jp.co.developersb.repository.chapter7_repository.ProductRepository7;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer7 {

    @Bean
    CommandLineRunner initChapter7Data(
            AppUserRepository7 appUserRepository,
            ProductRepository7 productRepository,
            PasswordEncoder passwordEncoder
    ) {
        return args -> {
            if (appUserRepository.count() == 0) {
                appUserRepository.save(new AppUser7("user", passwordEncoder.encode("password"), Role7.ROLE_USER));
                appUserRepository.save(new AppUser7("admin", passwordEncoder.encode("password"), Role7.ROLE_ADMIN));
            }

            if (productRepository.count() == 0) {
                productRepository.save(new ProductInfo7("2026-12-11", 1, 1, true));
                productRepository.save(new ProductInfo7("2026-12-12", 1, 0, true));
                productRepository.save(new ProductInfo7("2026-12-13", 1, 1, false));
                productRepository.save(new ProductInfo7("2026-12-14", 1, 0, false));
            }
        };
    }
}
