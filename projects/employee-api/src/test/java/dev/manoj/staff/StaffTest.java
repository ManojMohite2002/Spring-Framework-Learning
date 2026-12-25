package dev.manoj.staff;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(properties={"STAFF_PASSWORD=${random.uuid}","spring.datasource.url=jdbc:h2:mem:lab","spring.jpa.hibernate.ddl-auto=create-drop"})
@AutoConfigureMockMvc
class StaffTest {
    @Autowired MockMvc mvc;
    @Autowired Directory db;
    String body = "{\"name\":\"Asha\",\"department\":\"IT\"}";

    @Test void anonymous() throws Exception {
        mvc.perform(get("/employees")).andExpect(status().isUnauthorized());
    }

    @Test @WithMockUser(roles="READER")
    void readOnly() throws Exception {
        mvc.perform(get("/employees")).andExpect(status().isOk());
        mvc.perform(post("/employees").with(csrf()).contentType("application/json").content(body))
           .andExpect(status().isForbidden());
    }

    @Test @WithMockUser(roles="MANAGER")
    void lifecycle() throws Exception {
        mvc.perform(post("/employees").with(csrf()).contentType("application/json").content(body))
           .andExpect(status().isCreated());
        String path = "/employees/" + db.findAll().get(0).id;
        mvc.perform(get("/employees?name=ash&size=1")).andExpect(jsonPath("$[0].name").value("Asha"));
        mvc.perform(put(path).with(csrf()).contentType("application/json").content(body.replace("IT","Ops")))
           .andExpect(jsonPath("$.department").value("Ops"));
        mvc.perform(get("/departments")).andExpect(jsonPath("$[0]").value("Ops"));
        mvc.perform(delete(path).with(csrf())).andExpect(status().isNoContent());
        assertEquals(0,db.count());
        mvc.perform(get(path)).andExpect(status().isNotFound());
    }

    @Test @WithMockUser(roles="MANAGER")
    void rejectsInvalid() throws Exception {
        mvc.perform(post("/employees").with(csrf()).contentType("application/json").content("{}"))
           .andExpect(status().isBadRequest());
        mvc.perform(post("/employees").contentType("application/json").content(body))
           .andExpect(status().isForbidden());
        mvc.perform(get("/v3/api-docs")).andExpect(status().isOk());
    }
}
