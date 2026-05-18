package jp.co.developersb.repository.chapter7_repository;

import jp.co.developersb.entity.chapter7_entity.AppUser7;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppUserRepository7 extends JpaRepository<AppUser7, Long> {

    Optional<AppUser7> findByUsername(String username);
}
