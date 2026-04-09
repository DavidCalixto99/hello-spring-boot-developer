package com.acme.hello.platform.generic.domain.model.entity;


import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import org.apache.commons.lang3.StringUtils;

import java.util.UUID;

/**
 * Represent a developer entity in the 'Generic' bounded context.
 *
 * @version 1.0.0
 */
@Getter
@Builder
public class Developer {
    private final UUID id= UUID.randomUUID();
    @Setter
    private  String firstName;
    @Setter
    private  String lastName;

    /**
     *Private constructor to enforce trimming of name fields
     * @param firstName the developer's first name.
     * @param lastName the developer's last name.
     */


    private Developer(String firstName, String lastName) {
        this.firstName = StringUtils.trimToEmpty(firstName);
        this.lastName = StringUtils.trimToEmpty(lastName);
    }

    /**
     * Return full name concatenating first and last name with space.
     * @return the full name as a String.
     */

    public String getFullName() {
        return firstName + " " + lastName;
    }

    /**
     * Check if either first name or last name is blank.
     * @return true if any name blank.
     */
    public boolean isAnyNameBlank(){
        return StringUtils.isAnyEmpty(firstName, lastName);
    }

    /**
     * Check if either first name or last name is empty.
     * @return true if any name empty.
     */

    public boolean isAnyNameEmpty(){
        return StringUtils.isAnyEmpty(firstName, lastName);
    }
}
