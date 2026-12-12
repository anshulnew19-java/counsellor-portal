package in.ashokeit.repo;

import in.ashokeit.entity.Counsellor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CounsellorRepo extends JpaRepository<Counsellor, Integer> {

    public Optional<Counsellor> findByEmailAndPassword(String email, String pwd);

}
