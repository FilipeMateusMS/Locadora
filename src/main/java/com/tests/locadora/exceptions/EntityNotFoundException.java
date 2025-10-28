package com.tests.locadora.exceptions;

public class EntityNotFoundException extends RuntimeException {

    public EntityNotFoundException( String message )
    {
        super( message );
    }

}
