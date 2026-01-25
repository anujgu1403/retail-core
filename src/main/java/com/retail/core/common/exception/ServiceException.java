package com.retail.core.common.exception;

import com.retail.core.common.model.AlertModel;
import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class ServiceException extends RuntimeException {
    private final AlertModel alert;
}
