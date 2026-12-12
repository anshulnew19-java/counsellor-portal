package in.ashokeit.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
public class DashboardResponseDto {

    private Integer totalEnqs;
    private Integer newEnqs;
    private Integer lostEnqs;
    private Integer enrolledEnqs;
}
