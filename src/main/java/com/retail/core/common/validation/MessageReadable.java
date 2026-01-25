package com.retail.core.common.validation;

import com.retail.core.common.model.AlertModel;
import com.retail.core.common.model.AlertType;
import com.retail.core.common.util.CommonUtil;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;

public interface MessageReadable {

    MessageSource getMessageSource();

    default AlertModel createAlert(String messageCode, AlertType alertType, Object... arguments) {

        return AlertModel.builder()
                .alertType(alertType)
                .message(getMessageSource().getMessage(messageCode,arguments,LocaleContextHolder.getLocale()))
                .messageCode(messageCode)
                .build();
    }
}
