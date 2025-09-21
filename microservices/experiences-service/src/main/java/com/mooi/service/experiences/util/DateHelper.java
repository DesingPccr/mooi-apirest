package com.mooi.service.experiences.util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.invoke.MethodHandles;
import java.sql.Time;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.TimeZone;

public class DateHelper {
    private static final Logger logger = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

    public static final SimpleDateFormat SDFyyyyMMdd = new SimpleDateFormat("yyyy-MM-dd");
    public static final SimpleDateFormat SDFddMMyyyy = new SimpleDateFormat("dd/MM/yyyy");
    public static final SimpleDateFormat SDFddMMyyyyHHmmss = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
    public static final SimpleDateFormat SDFddMMyyyyHHmmssSS = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss.SSS");
    private static final String FECHA_FORMATO_DEFAULT = "dd/MM/yyyy";
    public static SimpleDateFormat SDFLmina = new SimpleDateFormat("yyyy-MM-dd");

    /**
     * Crea un objeto Date con la fecha actual, considerando la zona horario definida.
     *
     * @return: Date
     */
    public static Date crearDate() {
        SimpleDateFormat simpleDateFormat = SDFddMMyyyyHHmmssSS;
        String fecha = simpleDateFormat.format(new Date());
        simpleDateFormat.setTimeZone(TimeZone.getDefault());
        try {
            return simpleDateFormat.parse(fecha);
        }catch (ParseException exception) {
            return null;
        }
    }

    // Helper method to convert Time to Date
    public static Date convertToDate(Time time) {
        return time != null ? new Date(time.getTime()) : null;
    }

    public static Date convertLocalTimeToDate(LocalTime localTime) {
        if (localTime == null) {
            return null;
        }
        return Date.from(localTime.atDate(LocalDate.now()).atZone(ZoneId.systemDefault()).toInstant());
    }

    public static Date convertLocalDateToDate(LocalDate localDate) {
        if (localDate == null) {
            return null;
        }
        return Date.from(localDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
    }

    public static boolean isNullOrEmpty(byte[] array) {
        return array == null || array.length == 0;
    }

    public static boolean isAllZeros(byte[] array) {
        if (array == null || array.length == 0) return true;

        for (byte b : array) {
            if (b != 0) {
                return false;
            }
        }
        return true;
    }

}
