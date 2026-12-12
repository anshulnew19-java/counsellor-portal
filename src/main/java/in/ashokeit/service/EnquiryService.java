package in.ashokeit.service;

import in.ashokeit.dto.EnqFilterRequestDto;
import in.ashokeit.dto.EnquiryDto;
import in.ashokeit.entity.Enquiry;

import java.util.List;

public interface EnquiryService {

    public boolean addEnquiry(EnquiryDto enqDto, Integer counsellorId);

    public List<Enquiry> getAllEnquiries(Integer counsellorId);

    public List<Enquiry> getEnquiriesWithFilters(EnqFilterRequestDto reqDto, Integer counsellorId);

    public EnquiryDto editEnquiry(Integer enqId);

    public boolean updateEnquiry(EnquiryDto enquiry);
}
