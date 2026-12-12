package in.ashokeit.controller;

import in.ashokeit.dto.DashboardResponseDto;
import in.ashokeit.entity.Counsellor;
import in.ashokeit.service.CounsellorService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class CounsellorController {

    @Autowired
    private CounsellorService counsellorService;

    @GetMapping("/")
    public String loginForm(Model model){
        model.addAttribute("counsellor", new Counsellor());
        return "login";
    }

    @PostMapping("/login")
    public String loginHandle(Counsellor counsellor, Model model, HttpServletRequest request){
         Counsellor loggedInCounsellor =  counsellorService.login(counsellor.getEmail(), counsellor.getPassword());
         if(loggedInCounsellor != null){
            HttpSession session =  request.getSession(true);
            session.setAttribute("cid", loggedInCounsellor.getCounsellorId());
            return "redirect:dashboard";
         }else {
             model.addAttribute("error", "Invalid Cred!!!");
             return "login";
         }
    }

    @GetMapping("/register")
    public String registerForm(Model model){
        model.addAttribute("counsellor", new Counsellor());
        return "register";
    }

    @PostMapping("/register")
    public String handleRegistration(Counsellor counsellor, Model model){
        boolean isSaved = counsellorService.saveCounsellor(counsellor);
        if(isSaved){
            model.addAttribute("success","Registration Successful");
        }else {
            model.addAttribute("error", "Registration Failed");
        }
        return "register";
    }

    @GetMapping("/dashboard")
    public String buildDashboard(Model model, HttpServletRequest request){
        HttpSession session = request.getSession(true);
        Integer counsellorId = (Integer) session.getAttribute("cid");
        DashboardResponseDto dashboardInfo =  counsellorService.getDashboardInfo(counsellorId);
        model.addAttribute("dashboardInfo", dashboardInfo);
        return "dashboard";
    }

    @GetMapping("/logout")
    public String logout(HttpServletRequest request){
       HttpSession session  = request.getSession(false);
       session.invalidate();
       return "redirect:/";
    }
}
