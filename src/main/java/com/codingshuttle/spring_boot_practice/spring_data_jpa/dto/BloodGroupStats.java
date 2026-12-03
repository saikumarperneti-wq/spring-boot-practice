package com.codingshuttle.spring_boot_practice.spring_data_jpa.dto;

import com.codingshuttle.spring_boot_practice.spring_data_jpa.enums.BloodGroupType;
import lombok.Data;

@Data
public class BloodGroupStats {
    private final BloodGroupType bloodGroupType;
    private final Long count;
}
