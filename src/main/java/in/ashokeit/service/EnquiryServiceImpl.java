package in.ashokeit.service;

import in.ashokeit.dto.EnqFilterRequestDto;
import in.ashokeit.dto.EnquiryDto;
import in.ashokeit.entity.Counsellor;
import in.ashokeit.entity.Course;
import in.ashokeit.entity.Enquiry;
import in.ashokeit.repo.CounsellorRepo;
import in.ashokeit.repo.CourseRepo;
import in.ashokeit.repo.EnquiryRepo;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EnquiryServiceImpl implements EnquiryService{

    private final CounsellorRepo counsellorRepo;
    private EnquiryRepo enquiryRepo;
    private CourseRepo courseRepo;

    public EnquiryServiceImpl(EnquiryRepo enquiryRepo, CourseRepo courseRepo, CounsellorRepo counsellorRepo){
        this.enquiryRepo = enquiryRepo;
        this.courseRepo = courseRepo;
        this.counsellorRepo = counsellorRepo;
    }

    @Override
    public boolean addEnquiry(EnquiryDto enqDto, Integer counsellorId) {

        Enquiry enquiry = new Enquiry();
        BeanUtils.copyProperties(enqDto, enquiry);
        Course course = courseRepo.findById(enqDto.getCourseId()).orElseThrow();
        Counsellor counsellor =  counsellorRepo.findById(counsellorId).orElseThrow();

        enquiry.setCourse(course);
        enquiry.setCounsellor(counsellor);

        try{
            enquiryRepo.save(enquiry);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public List<Enquiry> getAllEnquiries(Integer counsellorId) {
        return enquiryRepo.findByCounsellorCounsellorId(counsellorId);
    }

    @Override
    public List<Enquiry> getEnquiriesWithFilters(EnqFilterRequestDto reqDto, Integer counsellorId) {
        Enquiry enqEntity = new Enquiry();

        if (reqDto.getClassMode() != null){
            enqEntity.setClassMode(reqDto.getClassMode());
        }

        if(reqDto.getEnqStatus() != null){
            enqEntity.setEnqStatus(reqDto.getEnqStatus());
        }

        if(reqDto.getCourseId() != null){
            Course course = courseRepo.findById(reqDto.getCourseId()).orElseThrow();
            enqEntity.setCourse(course);
        }

        Counsellor counsellor = counsellorRepo.findById(counsellorId).orElseThrow();
        enqEntity.setCounsellor(counsellor);

        return enquiryRepo.findAll(Example.of(enqEntity));
    }

    @Override
    public EnquiryDto editEnquiry(Integer enqId) {
        Enquiry enquiry = enquiryRepo.findById(enqId).orElseThrow();
        EnquiryDto enquiryDto = new EnquiryDto();
        BeanUtils.copyProperties(enquiry, enquiryDto);
        enquiryDto.setCourseId(enquiry.getCourse().getCourseId());
        return enquiryDto;
    }

    @Override
    public boolean updateEnquiry(EnquiryDto enquiryDto) {
        Enquiry enquiry = enquiryRepo.findById(enquiryDto.getEnqId()).orElseThrow();
        enquiry.setEnqStatus(enquiryDto.getEnqStatus());
        enquiry.setClassMode(enquiryDto.getClassMode());
        enquiry.setStuName(enquiryDto.getStuName());
        enquiry.setStuPhno(enquiryDto.getStuPhno());
        Course course = courseRepo.findById(enquiryDto.getCourseId()).orElseThrow();
        enquiry.setCourse(course);
        enquiryRepo.save(enquiry);
        return  true;
    }
}













