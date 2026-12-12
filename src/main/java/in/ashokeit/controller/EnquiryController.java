package in.ashokeit.controller;

import in.ashokeit.constant.Constant;
import in.ashokeit.dto.EnqFilterRequestDto;
import in.ashokeit.dto.EnquiryDto;
import in.ashokeit.entity.Enquiry;
import in.ashokeit.service.CounsellorService;
import in.ashokeit.service.CourseService;
import in.ashokeit.service.EnquiryService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class EnquiryController {

    @Autowired
    private EnquiryService enquiryService;

    @Autowired
    private CourseService courseService;
    @Autowired
    private CounsellorService counsellorService;

    @GetMapping("/enquiry")
    public String returnEnqForm(Model model){
        model.addAttribute(Constant.ENQ_DTO, new EnquiryDto());
        model.addAttribute(Constant.COURSES, courseService.getCourses());
        return "add-enq";
    }

    @PostMapping("/enquiry")
    public String addEnquries(EnquiryDto enqDto, Model model, HttpServletRequest request){
        HttpSession session =  request.getSession(false);
        Integer counsellorId = (Integer) session.getAttribute("cid");
        boolean isSaved = enquiryService.addEnquiry(enqDto, counsellorId);
        if(isSaved){
            model.addAttribute("success", "Enquiry Added");
        }else{
            model.addAttribute("Error", "Failed to add Enquiry");
        }
        model.addAttribute(Constant.ENQ_DTO, new EnquiryDto());
        model.addAttribute(Constant.COURSES, courseService.getCourses());
        return "add-enq";
    }

    @GetMapping("/view-enquiries")
    public String viewEnquries(Model model, HttpServletRequest request){
        HttpSession session =  request.getSession(false);
        Integer counsellorId = (Integer) session.getAttribute("cid");
        List<Enquiry> allEnquries = enquiryService.getAllEnquiries(counsellorId);
        model.addAttribute("enqs", allEnquries);
        model.addAttribute("filter", new EnqFilterRequestDto());
        model.addAttribute(Constant.COURSES, courseService.getCourses());
        return "view-enqs";
    }

    @PostMapping("/filter-enqs")
    public String filterEnquiries(EnqFilterRequestDto filter, Model model, HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        Integer counsellorId = (Integer) session.getAttribute("cid");

        List<Enquiry> allEnquiries = enquiryService.getEnquiriesWithFilters(filter,counsellorId);
        model.addAttribute("enqs", allEnquiries);
        model.addAttribute("filter", new EnqFilterRequestDto());
        model.addAttribute(Constant.COURSES, courseService.getCourses());

        return "view-enqs";
    }

    @GetMapping("/edit-enq")
    public String editEnqery(@RequestParam Integer enqId, Model model){
        EnquiryDto enquiryDto  = enquiryService.editEnquiry(enqId);
        model.addAttribute(Constant.ENQ_DTO, enquiryDto);
        model.addAttribute(Constant.COURSES,courseService.getCourses());
        return "edit-enq";
    }
}








