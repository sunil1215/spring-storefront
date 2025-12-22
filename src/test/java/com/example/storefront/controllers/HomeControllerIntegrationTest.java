package com.example.storefront.controllers;

import com.example.storefront.services.GreetingService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(HomeController.class)
public class HomeControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private GreetingService greetingService;

    @Test
    void getHome_returnsOkStatusAndShowsTitleAndTagLine() throws Exception {
        when(greetingService.getGreeting()).thenReturn("Greetings");
        mockMvc.perform(get("/"))
        .andExpect(status().isOk())
                    .andExpect(content().string(containsString("My Storefront")))
                    .andExpect(content().string(containsString("This is my Storefront")))
                    .andExpect(content().string(containsString("Greetings")));
    }
}
