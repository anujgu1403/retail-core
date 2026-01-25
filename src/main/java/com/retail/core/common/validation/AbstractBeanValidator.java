package com.retail.core.common.validation;

import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;

public abstract class AbstractBeanValidator<R> implements Validator<R>, MessageReadable{
    @Autowired
    @Getter
    private MessageSource messageSource;
}
