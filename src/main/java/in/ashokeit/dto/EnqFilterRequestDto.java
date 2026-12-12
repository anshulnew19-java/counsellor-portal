package in.ashokeit.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
public class EnqFilterRequestDto {
    private String classMode;
    private Integer courseId;
    private String enqStatus;
}
