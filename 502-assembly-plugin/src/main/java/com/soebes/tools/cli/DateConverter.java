package com.soebes.tools.cli;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import com.beust.jcommander.IStringConverter;
import com.beust.jcommander.ParameterException;

/**
 * @author Karl Heinz Marbaise
 */
public class DateConverter implements IStringConverter<Date> {

    public static final SimpleDateFormat DEFAULT_FORMAT = new SimpleDateFormat("dd.MM.yyyy HH:mm:ss");

    @Override
    public Date convert(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
