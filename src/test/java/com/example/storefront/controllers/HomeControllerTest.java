package com.example.storefront.controllers;

import org.junit.jupiter.api.Test;
import org.springframework.ui.ConcurrentModel;
import org.springframework.ui.Model;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class HomeControllerTest {

    @Test
    void home_returnsHomeViewName() {
        HomeController controller = new HomeController();
        Model model = new ConcurrentModel();

        String viewName = controller.home(model);

        assertEquals("home", viewName);
    }

    @Test
    void home_addsStoreNameToModel() {
        HomeController controller = new HomeController();
        Model model = new ConcurrentModel();

        controller.home(model);

        assertEquals("My Storefront", model.getAttribute("storeName"));
    }

    @Test
    void home_addsTagLineToModel() {
        HomeController controller = new HomeController();
        Model model = new ConcurrentModel();

        controller.home(model);

        assertEquals("This is my Storefront", model.getAttribute("tagLine"));
    }
}