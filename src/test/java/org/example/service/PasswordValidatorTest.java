package org.example.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PasswordValidatorTest {

    @Test
    void testValidPassword() {

        PasswordValidator validator = new PasswordValidator();

        assertTrue(validator.isValid("Password1!"));
    }

    @Test
    void testInvalidPassword() {

        PasswordValidator validator = new PasswordValidator();

        assertFalse(validator.isValid("pass"));
    }
}