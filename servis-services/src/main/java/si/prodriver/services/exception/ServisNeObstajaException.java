package si.prodriver.services.exception;

public class ServisNeObstajaException extends RuntimeException {

    public ServisNeObstajaException(String sporocilo) {
        super(sporocilo);
    }
}
