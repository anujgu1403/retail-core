package com.retail.core.common.exception;

import com.retail.core.common.model.AlertModel;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

@Getter
@AllArgsConstructor
public class ValidationException extends RuntimeException {
    private final List<AlertModel> alerts;
}
