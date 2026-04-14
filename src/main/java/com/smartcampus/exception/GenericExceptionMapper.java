package com.smartcampus.exception;

import com.smartcampus.model.ErrorMessage;
import javax.ws.rs.WebApplicationException;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;
import java.util.logging.Level;
import java.util.logging.Logger;

@Provider
public class GenericExceptionMapper implements ExceptionMapper<Throwable> {

    private static final Logger LOGGER = Logger.getLogger(GenericExceptionMapper.class.getName());

    @Override
    public Response toResponse(Throwable exception) {
        // Pass through WebApplicationExceptions (e.g. NotFoundException → 404) unchanged
        if (exception instanceof WebApplicationException) {
            return ((WebApplicationException) exception).getResponse();
        }

        // Log the real stack trace SERVER-SIDE only — never expose to client
        LOGGER.log(Level.SEVERE, "Unexpected server error: " + exception.getMessage(), exception);

        // Return a GENERIC, SAFE error message to the external consumer
        ErrorMessage error = new ErrorMessage(
            "An unexpected internal server error occurred. Please contact the administrator.",
            500,
            "https://smartcampus.edu/api/docs/errors#internal-error"
        );
        return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity(error)
                .type(MediaType.APPLICATION_JSON)
                .build();
    }
}
