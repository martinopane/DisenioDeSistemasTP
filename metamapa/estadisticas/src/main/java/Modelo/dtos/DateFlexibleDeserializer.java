package Modelo.dtos;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonNode;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;

public class DateFlexibleDeserializer extends JsonDeserializer<Date> {

    private static final SimpleDateFormat ISO = new SimpleDateFormat("yyyy-MM-dd");

    @Override
    public Date deserialize(JsonParser p, DeserializationContext ctxt)
            throws IOException {

        JsonNode node = p.getCodec().readTree(p);

        // Caso: "2010-05-15"
        if (node.isTextual()) {
            try {
                return ISO.parse(node.asText());
            } catch (Exception e) {
                throw new RuntimeException("Formato de fecha inválido: " + node.asText(), e);
            }
        }

        // Caso: [2010, 5, 15]
        if (node.isArray() && node.size() >= 3) {
            int year = node.get(0).asInt();
            int month = node.get(1).asInt();
            int day = node.get(2).asInt();

            LocalDate localDate = LocalDate.of(year, month, day);
            return Date.from(localDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
        }

        return null;
    }
}
