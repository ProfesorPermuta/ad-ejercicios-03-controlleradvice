package com.repaso.controlleradvice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

/** Base común de los tests. NO MODIFICAR. */
@SpringBootTest
@AutoConfigureMockMvc
abstract class BaseWebTest {

    @Autowired
    protected MockMvc mvc;
}
