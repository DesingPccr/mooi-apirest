package com.mooi.service.experiences.util;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import org.apache.coyote.BadRequestException;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DateDeserializer extends JsonDeserializer<Date> {
    /**
     * Custom deserializer for {@link Date} objects.
     * <p>
     * It tries to parse the given string with the {@link SimpleDateFormat} "dd/MM/yyyy".
     * If the given string is not in the correct format, it throws a {@link BadRequestException}.
     *
     * @param jsonParser the {@link JsonParser} to read the value from.
     * @param deserializationContext the {@link DeserializationContext} of the deserialization process.
     * @return the parsed {@link Date} object.
     * @throws IOException
     * @throws JsonProcessingException
     */
    @Override
    public Date deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException,
            JsonProcessingException {
        SimpleDateFormat format = DateHelper.SDFddMMyyyy;
        format.setLenient(false);
        String date = jsonParser.getText();
        try {
            return format.parse(date);
        } catch (ParseException e) {
            try {
                throw new BadRequestException("Los campos enviados en la solicitud no son correctos.");
            } catch (BadRequestException e1) {
                e1.printStackTrace();
            }
        }
        return null;
    }
}
