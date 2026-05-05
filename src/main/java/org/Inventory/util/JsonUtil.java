package org.Inventory.util;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;

public class JsonUtil {

    private static final ObjectMapper mapper = new ObjectMapper();

    public static void save(Object data, String fileName) {
        try {
            mapper.writeValue(new File(fileName), data);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static <T> T load(String fileName, Class<T> clazz) {
        try {
            return mapper.readValue(new File(fileName), clazz);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}