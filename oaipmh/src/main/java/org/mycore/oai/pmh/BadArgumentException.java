package org.mycore.oai.pmh;

import java.io.Serial;

/**
 * Thrown if the request includes illegal arguments, is missing required arguments, includes a repeated argument,
 * or values for arguments have an illegal syntax.
 * 
 * @author Matthias Eichner
 */
public class BadArgumentException extends OAIException {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * The reason why the arguments are bad.
     */
    public enum Type {
        /** The request includes illegal arguments. */
        INVALID,

        /** The request is missing required arguments. */
        MISSING,

        /** The request includes a repeated argument. */
        REPEATED,

        /** Values of arguments have an illegal syntax. */
        ILLEGAL_SYNTAX
    }

    /** The reason why the arguments are bad, <code>null</code> if a custom message is used. */
    private Type type;

    /** Names of the affected arguments. */
    private String[] arguments;

    /** Custom error message, overrides the generated one if set. */
    private String message;

    @Override
    public ErrorCode getCode() {
        return ErrorCode.BAD_ARGUMENT;
    }

    /**
     * Creates a new exception for the given arguments.
     *
     * @param type the reason why the arguments are bad
     * @param arguments names of the affected arguments
     */
    public BadArgumentException(Type type, String... arguments) {
        this.type = type;
        this.arguments = arguments == null ? null : arguments.clone();
    }

    /**
     * Creates a new exception with a custom error message.
     *
     * @param message the error message
     */
    public BadArgumentException(String message) {
        this.message = message;
    }

    @Override
    public String getMessage() {
        StringBuilder ba = new StringBuilder("Bad argument: ");
        if (this.message != null) {
            return this.message;
        } else {
            if (Type.INVALID.equals(type)) {
                return ba.append("following argument(s) are invalid ").append(idsAsString()).toString();
            } else if (Type.MISSING.equals(type)) {
                return ba.append("following argument(s) are missing ").append(idsAsString()).toString();
            } else if (Type.REPEATED.equals(type)) {
                return ba.append("following argument(s) are repeated ").append(idsAsString()).toString();
            } else if (Type.ILLEGAL_SYNTAX.equals(type)) {
                return ba.append("following argument(s) have an illegal syntax ").append(idsAsString()).toString();
            }
            return ba.append("reason unknown").toString();
        }
    }

    private String idsAsString() {
        StringBuilder idBuf = new StringBuilder();
        for (int i = 0; i < arguments.length; i++) {
            idBuf.append('\'').append(arguments[i]).append('\'');
            if (i != arguments.length - 1) {
                idBuf.append(", ");
            }
        }
        return idBuf.toString();
    }
}

