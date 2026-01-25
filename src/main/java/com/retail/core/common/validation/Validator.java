package com.retail.core.common.validation;


import com.retail.core.common.model.AlertModel;

import java.util.List;
import java.util.function.Function;

public interface Validator<R> extends Function<R, List<AlertModel>> {
}
