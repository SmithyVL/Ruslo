package tech.ruslo.core.exceptions;

import tech.ruslo.core.exceptions.base.CoreException;

public class NotFoundException extends CoreException {
    public NotFoundException(String message) {
        super(message);
    }
}
