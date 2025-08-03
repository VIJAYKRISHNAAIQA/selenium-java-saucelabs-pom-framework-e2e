package utils;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;

public class JsonUtil {
    private static final ObjectMapper mapper = new ObjectMapper();

    public static <T> T fromJson(String path, Class<T> clazz) throws Exception {
        return mapper.readValue(new File(path), clazz);
    }
}
