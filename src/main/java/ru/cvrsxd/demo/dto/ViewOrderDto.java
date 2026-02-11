package ru.cvrsxd.demo.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDate;

@Data
public class ViewOrderDto {
    private Integer id;
    private String name;
    private String comment;
    private Integer peopleAmount;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy")
    private LocalDate dateFrom;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy")
    private LocalDate dateTo;
    private Integer eventsTotalPrice;
    private Integer mealsTotalPrice;
}
