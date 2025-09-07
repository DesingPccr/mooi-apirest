package com.mooi.service.promotions.util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.invoke.MethodHandles;
import java.text.SimpleDateFormat;

public class DateHelper {
    private static final Logger logger = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

    public static final SimpleDateFormat SDFyyyyMMdd = new SimpleDateFormat("yyyy-MM-dd");
    public static final SimpleDateFormat SDFddMMyyyy = new SimpleDateFormat("dd/MM/yyyy");
    public static final SimpleDateFormat SDFddMMyyyyHHmmss = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
    public static final SimpleDateFormat SDFddMMyyyyHHmmssSS = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss.SSS");
    private static final String FECHA_FORMATO_DEFAULT = "dd/MM/yyyy";
    public static SimpleDateFormat SDFLmina = new SimpleDateFormat("yyyy-MM-dd");

}
