package in.ashokeit.service;

import in.ashokeit.entity.Course;
import in.ashokeit.repo.CourseRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseServiceImpl implements CourseService{

    private CourseRepo courseRepo;

    public CourseServiceImpl(CourseRepo courseRepo){
        this.courseRepo = courseRepo;
    }

    @Override
    public List<Course> getCourses() {
        return courseRepo.findAll();
    }
}








