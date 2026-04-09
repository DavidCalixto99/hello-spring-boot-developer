package com.acme.hello.platform.generic.interfaces.rest.resources;

import java.util.UUID;

/**
 * REST resource representing Greet Developer response data.
 * @param id the unique identifier of the greeting message.
 * @param fullName the full name of the developer being greeted.
 * @param message the greeting message to be sent to the developer.
 */
public record GreetDeveloperResponse(UUID id, String fullName, String message) {

    /**
     * Coonstructs a new GreetDeveloperResponse instance with the specific message, leaving id and fullName as null.
     * @param message the greeting message to be sent to the developer.
     */

    public GreetDeveloperResponse(String message){
        this(null, null, message);
    }
}
