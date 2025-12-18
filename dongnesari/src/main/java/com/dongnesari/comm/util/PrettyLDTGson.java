package com.dongnesari.comm.util;

import com.google.gson.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * LocalDateTime과 빈 문자열 숫자 타입들을 자동으로 처리하고,
 * pretty print가 적용된 Gson 유틸리티.
 */
public class PrettyLDTGson {

    private static final DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME;

    public static Gson create() {
        return new GsonBuilder()
            .setPrettyPrinting() // ✅ 프리티프린트 추가
            .registerTypeAdapter(LocalDateTime.class,
                (JsonSerializer<LocalDateTime>) (src, typeOfSrc, context) ->
                    new JsonPrimitive(src.format(formatter)))
            .registerTypeAdapter(LocalDateTime.class,
                (JsonDeserializer<LocalDateTime>) (json, typeOfT, context) -> {
                    String value = json.getAsString();
                    if (value.length() == 10) {
                        return LocalDateTime.parse(value + "T00:00:00", formatter);
                    } else {
                        return LocalDateTime.parse(value, formatter);
                    }
                })
            .registerTypeAdapter(Integer.class,
                (JsonDeserializer<Integer>) (json, typeOfT, context) -> {
                    String str = json.getAsString();
                    return (str == null || str.trim().isEmpty()) ? null : Integer.valueOf(str);
                })
            .registerTypeAdapter(Long.class,
                (JsonDeserializer<Long>) (json, typeOfT, context) -> {
                    String str = json.getAsString();
                    return (str == null || str.trim().isEmpty()) ? null : Long.valueOf(str);
                })
            .registerTypeAdapter(Double.class,
                (JsonDeserializer<Double>) (json, typeOfT, context) -> {
                    String str = json.getAsString();
                    return (str == null || str.trim().isEmpty()) ? null : Double.valueOf(str);
                })
            .create();
    }
}
