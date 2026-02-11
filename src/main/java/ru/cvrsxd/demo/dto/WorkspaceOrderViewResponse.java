package ru.cvrsxd.demo.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalTime;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
public class WorkspaceOrderViewResponse {

    private Integer ordersCount;

    private List<WorkspaceOrderViewDto> orders;

    @AllArgsConstructor
    @NoArgsConstructor
    @Builder
    @Getter
    public static class WorkspaceOrderViewDto {
        private Integer id;
        private String name;

        private List<WorkspaceObjectViewDto> objects;
    }


    @AllArgsConstructor
    @NoArgsConstructor
    @Builder
    @Getter
    public static class WorkspaceObjectViewDto {
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "H:mm")
        private LocalTime timeFrom;
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "H:mm")
        private LocalTime timeTo;
        private String name;
        private Boolean isAllDay;
    }
}
