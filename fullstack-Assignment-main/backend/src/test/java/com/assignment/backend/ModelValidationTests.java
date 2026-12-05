package com.assignment.backend;

import com.assignment.backend.model.Contact;
import com.assignment.backend.model.Subscriber;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.Set;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ModelValidationTests {
    private static ValidatorFactory validatorFactory;
    private static Validator validator;

    @BeforeAll
    static void setUpValidator() {
        validatorFactory = Validation.buildDefaultValidatorFactory();
        validator = validatorFactory.getValidator();
    }

    @AfterAll
    static void closeValidatorFactory() {
        validatorFactory.close();
    }

    @Test
    void validContactHasNoValidationErrors() {
        Contact contact = new Contact();
        contact.setFullName("Jamie Example");
        contact.setEmail("jamie@example.com");
        contact.setMobile("1234567890");
        contact.setCity("London");

        assertTrue(validator.validate(contact).isEmpty());
    }

    @Test
    void contactRequiresNameEmailMobileAndCity() {
        Contact contact = new Contact();

        Set<String> invalidFields = validator.validate(contact).stream()
                .map(violation -> violation.getPropertyPath().toString())
                .collect(Collectors.toSet());

        assertEquals(Set.of("fullName", "email", "mobile", "city"), invalidFields);
    }

    @Test
    void subscriberRequiresAValidEmailAddress() {
        Subscriber subscriber = new Subscriber();
        subscriber.setEmail("not-an-email");

        assertTrue(validator.validate(subscriber).stream()
                .anyMatch(violation -> violation.getPropertyPath().toString().equals("email")));
    }
}
