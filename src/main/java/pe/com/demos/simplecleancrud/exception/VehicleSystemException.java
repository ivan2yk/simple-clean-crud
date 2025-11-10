package pe.com.demos.simplecleancrud.exception;

public class VehicleSystemException extends RuntimeException {

    private String code;

    public VehicleSystemException(String code, String message) {
        super(message);
        this.code = code;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }
}
