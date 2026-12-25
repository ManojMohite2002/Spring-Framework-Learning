package dev.manoj.students;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@AutoConfigureMockMvc
class StudentApiTest {
    @Autowired MockMvc mvc;

    @Test void createReadDelete() throws Exception {
        var response = mvc.perform(post("/students").contentType("application/json")
                .content("{\"name\":\"  Asha  \"}"))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.name").value("Asha"))
            .andReturn().getResponse();
        String path = response.getHeader("Location");
        assertNotNull(path);
        assertTrue(path.matches("/students/[0-9]+"));
        mvc.perform(get(path)).andExpect(status().isOk()).andExpect(jsonPath("$.name").value("Asha"));
        mvc.perform(delete(path)).andExpect(status().isNoContent());
        mvc.perform(get(path)).andExpect(status().isNotFound());
        mvc.perform(delete(path)).andExpect(status().isNotFound());
    }

    @ParameterizedTest
    @ValueSource(strings = {"{}", "{\"name\":\"   \"}", "{", "{\"name\":null}"})
    void rejectsInvalidBodies(String body) throws Exception {
        mvc.perform(post("/students").contentType("application/json").content(body))
            .andExpect(status().isBadRequest());
    }

    @Test void rejectsLongName() throws Exception {
        mvc.perform(post("/students").contentType("application/json")
            .content("{\"name\":\"" + "a".repeat(81) + "\"}")).andExpect(status().isBadRequest());
    }

    @Test void listStartsEmpty() throws Exception {
        mvc.perform(get("/students")).andExpect(status().isOk()).andExpect(content().json("[]"));
    }

    @Test void malformedId() throws Exception {
        mvc.perform(get("/students/abc")).andExpect(status().isBadRequest());
    }

    @Test void directoryPreservesInsertionOrderAndSnapshots() {
        var directory = new StudentDirectory();
        var first = directory.add("Asha");
        var snapshot = directory.all();
        var second = directory.add("Dev");
        assertEquals(java.util.List.of(first, second), directory.all());
        assertEquals(1, snapshot.size());
        assertThrows(IllegalArgumentException.class, () -> directory.add(" "));
    }
}
