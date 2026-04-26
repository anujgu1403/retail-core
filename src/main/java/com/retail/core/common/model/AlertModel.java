package com.retail.core.common.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AlertModel {
    private AlertType alertType;   // ERROR / WARNING / INFO
    private String message;         // Customer-friendly message
    private String messageCode;            // Unique error code (AUTH_001 etc.)
    private Integer status;
}
