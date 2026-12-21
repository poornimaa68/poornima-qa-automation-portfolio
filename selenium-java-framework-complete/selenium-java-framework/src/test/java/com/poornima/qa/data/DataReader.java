package com.poornima.qa.data;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.HashMap;
import java.util.List;

/** Reads TestData.json into a list of maps for TestNG DataProviders. */
public class DataReader {
    public List<HashMap<String, String>> getJsonDataToMap(String filePath) throws IOException {
        String json = Files.readString(new File(filePath).toPath(), StandardCharsets.UTF_8);
        ObjectMapper mapper = new ObjectMapper();
        return mapper.readValue(json, new TypeReference<List<HashMap<String, String>>>() {});
    }
}
