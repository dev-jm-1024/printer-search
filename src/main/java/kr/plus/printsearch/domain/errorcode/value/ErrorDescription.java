package kr.plus.printsearch.domain.errorcode.value;

public final class ErrorDescription {

    private final String errorDescription;

    private ErrorDescription(String errorDescription) {
        this.errorDescription = errorDescription;
    }

    public static ErrorDescription of(String errorDescription) {
        return new ErrorDescription(errorDescription);
    }

    private static void validateDescription(String errorDescription) {
        if(errorDescription == null) throw new NullPointerException("errorDescription is null");
        if(errorDescription.isEmpty()) throw new IllegalArgumentException("errorDescription is empty");
        if(errorDescription.length() < ErrorCodeValue.getMinLength() || errorDescription.length() > ErrorCodeValue.getMaxLength()){
            throw new IllegalArgumentException(ErrorCodeValue.getMinLength() + " " + ErrorCodeValue.getMaxLength());
        }
    }
}
