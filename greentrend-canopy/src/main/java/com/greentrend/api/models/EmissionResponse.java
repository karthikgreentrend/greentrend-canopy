package com.greentrend.api.models;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EmissionResponse {
    private String id;
    private String facilityId;
    private double calculatedCarbonEmission;
    private String status;
}
