package com.esdevelopment.hubcore.util;

import lombok.experimental.UtilityClass;

@UtilityClass
public class StringUtil {

    public String left(String str, int len) {
        if (str == null) {
            return null;
        } else if (len < 0) {
            return "";
        } else {
            return str.length() <= len ? str : str.substring(0, len);
        }
    }
}
