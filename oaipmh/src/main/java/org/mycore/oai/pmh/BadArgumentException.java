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

    public enum Type {
        INVALID, MISSING, REPEATED, ILLEGAL_SYNTAX
    }

    private Type type;

    private String[] arguments;

    private String message;

    @Override
    public ErrorCode getCode() {
        return ErrorCode.BAD_ARGUMENT;
    }

    public BadArgumentException(Type type, String... arguments) {
        this.type = type;
        this.arguments = arguments == null ? null : arguments.clone();
    }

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

