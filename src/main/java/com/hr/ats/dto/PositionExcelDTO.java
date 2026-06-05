package com.hr.ats.dto;

import com.alibaba.excel.annotation.ExcelProperty;

public class PositionExcelDTO {

    @ExcelProperty("岗位名称")
    private String title;

    @ExcelProperty("岗位描述")
    private String description;

    @ExcelProperty("状态")
    private String status;

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
