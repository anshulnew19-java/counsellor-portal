package in.ashokeit.service;

import in.ashokeit.dto.DashboardResponseDto;
import in.ashokeit.entity.Counsellor;
import in.ashokeit.entity.Enquiry;
import in.ashokeit.repo.CounsellorRepo;
import in.ashokeit.repo.EnquiryRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CounsellorServiceImpl implements CounsellorService{

    private CounsellorRepo counsellorRepo;
    private EnquiryRepo enquiryRepo;

    public CounsellorServiceImpl(CounsellorRepo counsellorRepo, EnquiryRepo enquiryRepo){
        this.counsellorRepo = counsellorRepo;
        this.enquiryRepo = enquiryRepo;
    }

    @Override
    public boolean saveCounsellor(Counsellor counsellor) {
        try {
            counsellorRepo.save(counsellor);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public Counsellor login(String email, String pwd) {
        Optional<Counsellor> opt = counsellorRepo.findByEmailAndPassword(email,pwd);
        return opt.orElse(null);
    }

    @Override
    public DashboardResponseDto getDashboardInfo(Integer counsellorId) {
        List<Enquiry> enquiryList =  enquiryRepo.findByCounsellorCounsellorId(counsellorId);

        int totalEnqsCount =  enquiryList.size();

        Map<String, Long> statusWiseCountMap = enquiryList.stream()
                .collect(Collectors.groupingBy(Enquiry::getEnqStatus,Collectors.counting()));

        int newEnqsCount = statusWiseCountMap.getOrDefault("NEW",0L).intValue();
        int lostEnqsCount = statusWiseCountMap.getOrDefault("LOST",0L).intValue();
        int enrolledEnqsCount = statusWiseCountMap.getOrDefault("ENROLLED",0L).intValue();

        DashboardResponseDto dto = new DashboardResponseDto();
        dto.setTotalEnqs(totalEnqsCount);
        dto.setEnrolledEnqs(enrolledEnqsCount);
        dto.setNewEnqs(newEnqsCount);
        dto.setLostEnqs(lostEnqsCount);

        return dto;
    }
}
