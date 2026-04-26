package com.retail.core.common.exception;

import com.retail.core.common.model.AlertModel;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
public class ServiceException extends RuntimeException {
    private final AlertModel alert;

    public ServiceException(AlertModel alert, Throwable cause) {
        super(alert.getMessage(), cause);
        this.alert = alert;
    }
}
