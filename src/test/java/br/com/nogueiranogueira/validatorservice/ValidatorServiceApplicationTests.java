package br.com.nogueiranogueira.validatorservice;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class ValidatorServiceApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void contextLoads() {
    }

    @Test
    void testValidarCpfValid() throws Exception {
        String payload = "{\"tipo\": \"CPF\", \"numero\": \"12345678901\"}";
        
        mockMvc.perform(post("/api/v1/validacao/documento")
                .contentType(MediaType.APPLICATION_JSON)
                .content(payload))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.valido").value(true))
            .andExpect(jsonPath("$.tipo").value("CPF"));
    }

    @Test
    void testValidarCpfInvalid() throws Exception {
        String payload = "{\"tipo\": \"CPF\", \"numero\": \"123\"}";
        
        mockMvc.perform(post("/api/v1/validacao/documento")
                .contentType(MediaType.APPLICATION_JSON)
                .content(payload))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.valido").value(false));
    }

    @Test
    void testValidarDocumentoComQueryParams() throws Exception {
        mockMvc.perform(get("/api/v1/validacao/documento")
                .param("tipo", "CNPJ")
                .param("numero", "12345678000199"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.valido").value(true))
            .andExpect(jsonPath("$.tipo").value("CNPJ"));
    }

    @Test
    void testObterStatus() throws Exception {
        mockMvc.perform(get("/api/v1/validacao/status"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.nome").value("Validator Service"))
            .andExpect(jsonPath("$.versao").value("1.0.0"))
            .andExpect(jsonPath("$.tiposDocumentoSuportados[0]").value("CPF"));
    }

    @Test
    void testValidarComTipoInvalido() throws Exception {
        String payload = "{\"tipo\": \"RG\", \"numero\": \"12345678901\"}";
        
        mockMvc.perform(post("/api/v1/validacao/documento")
                .contentType(MediaType.APPLICATION_JSON)
                .content(payload))
            .andExpect(status().isBadRequest());
    }

}
