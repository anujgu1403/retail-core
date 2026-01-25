package com.retail.core.common.util;

import java.text.MessageFormat;

public class CommonUtil {
    public static String format(String message, Object... arguments){
        return MessageFormat.format(message,arguments);
    }
}
