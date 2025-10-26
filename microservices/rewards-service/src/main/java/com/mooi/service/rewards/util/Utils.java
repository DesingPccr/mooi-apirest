package com.mooi.service.rewards.util;

import java.util.Collection;
import java.util.Map;

public class Utils {
    /**
     * Check if an object is empty.
     *
     * @param obj the object to be checked
     * @return true if the object is empty, false otherwise
     */
    public static boolean isEmpty(Object obj) {
        if (obj == null) {
            return true;
        }

        if (obj instanceof String str) {
            return str.trim().isEmpty();
        }

        if (obj instanceof Collection<?> col) {
            return col.isEmpty();
        }

        if (obj instanceof Map<?, ?> map) {
            return map.isEmpty();
        }

        if (obj.getClass().isArray()) {
            return java.lang.reflect.Array.getLength(obj) == 0;
        }
        return false;
    }
}
