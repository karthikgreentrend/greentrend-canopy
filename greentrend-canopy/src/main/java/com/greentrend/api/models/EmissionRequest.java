package com.greentrend.api.models;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EmissionRequest {
    private String facilityId;
    private String activityType;
    private double usageAmount;
    private String unit;
}
