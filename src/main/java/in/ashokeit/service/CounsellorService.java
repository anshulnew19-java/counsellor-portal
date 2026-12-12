package in.ashokeit.service;

import in.ashokeit.dto.DashboardResponseDto;
import in.ashokeit.entity.Counsellor;

public interface CounsellorService {

    public boolean saveCounsellor(Counsellor counsellor);

    public Counsellor login(String email, String pwd);

    public DashboardResponseDto getDashboardInfo(Integer counsellorId);
}
