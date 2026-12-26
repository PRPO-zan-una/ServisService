package si.prodriver.services.exception;

public class NeveljavenServisException extends RuntimeException {

    public NeveljavenServisException(String sporocilo) {
        super(sporocilo);
    }
}