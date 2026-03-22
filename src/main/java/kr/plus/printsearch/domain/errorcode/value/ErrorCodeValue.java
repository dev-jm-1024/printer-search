package kr.plus.printsearch.domain.errorcode.value;

public final class ErrorCodeValue {

    private static final int MIN_LENGTH = 1;
    private static final int MAX_LENGTH = 200;

    public static int getMinLength() {
        return MIN_LENGTH;
    }

    public static int getMaxLength() {
        return MAX_LENGTH;
    }
}
