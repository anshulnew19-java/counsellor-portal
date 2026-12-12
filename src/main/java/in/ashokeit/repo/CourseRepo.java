package in.ashokeit.repo;

import in.ashokeit.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepo extends JpaRepository<Course, Integer> {


}
