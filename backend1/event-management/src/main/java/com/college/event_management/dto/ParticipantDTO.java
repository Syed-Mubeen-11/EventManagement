package com.college.event_management.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ParticipantDTO {
    private Long studentId;
    private String studentName;
    private String studentEmail;
    private String registeredAt;
}