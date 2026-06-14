package javaexpress.validator;

import javaexpress.exception.DataPenumpangTidakValidException;

public class NikValidatorImpl implements NikValidator {
    @Override
    public void validate(String nik) {
        if (nik == null || nik.length() != 16 || !nik.matches("\\d+")) {
            throw new DataPenumpangTidakValidException(
                "NIK harus 16 digit angka. Input: " + nik
            );
        }
    }
}