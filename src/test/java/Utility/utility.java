package Utility;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;

public class utility {

    public static String readFromJson(String key) throws IOException {
        ObjectMapper mapper = new ObjectMapper();

        InputStream is = utility.class
                .getClassLoader()
                .getResourceAsStream("Data.json");

        if (is == null) {
            throw new RuntimeException("Data.json not found in resources folder!");
        }

        Map<String, String> data = mapper.readValue(is, Map.class);

        return data.get(key);
    }
}
