package com.arquitecsoft.ws.businesssuiteapp.configurations.readings.domain.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Critic {
    private int criticId;         // Code
    private int serviceId;          // Service type
    private int conceptId;          // Concept type
    private int usageId;            // Usage type
    private int stratumId;          // Stratum type
    private int downDeviation;     // Lower deviation percentage
    private int upDeviation;     // Upper deviation percentage
    private long initialRange;      // Initial consumption range
    private long finalRange;        // Final consumption range
}
