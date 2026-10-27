package tech.ruslo.core.exceptions;

import tech.ruslo.core.exceptions.base.CoreException;

public class DuplicateException extends CoreException {
    public DuplicateException(String message) {
        super(message);
    }
}
