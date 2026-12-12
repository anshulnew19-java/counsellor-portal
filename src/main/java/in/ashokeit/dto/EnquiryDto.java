package in.ashokeit.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
public class EnquiryDto {

    private Integer enqId;
    private String stuName;
    private String stuPhno;
    private String classMode;
    private Integer courseId;
    private String enqStatus;
}
