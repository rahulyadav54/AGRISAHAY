package com.agrisahay.util;

import com.agrisahay.exception.BadRequestException;

import java.math.BigDecimal;
import java.math.RoundingMode;

public final class AreaConverter {

    private static final BigDecimal HECTARE_TO_ACRE = new BigDecimal("2.47105381");
    private static final BigDecimal CENT_TO_ACRE = new BigDecimal("0.01");
    private static final BigDecimal SQ_METRE_TO_ACRE = new BigDecimal("0.000247105381");

    private AreaConverter() {}

    public static BigDecimal toAcres(BigDecimal value, String unit) {
        if (value == null || value.compareTo(BigDecimal.ZERO) <= 0) {
            throw new BadRequestException("Land area must be greater than zero");
        }
        if (unit == null) {
            return value.setScale(4, RoundingMode.HALF_UP);
        }
        return switch (unit.trim().toUpperCase()) {
            case "ACRE", "ACRES" -> value.setScale(4, RoundingMode.HALF_UP);
            case "HECTARE", "HECTARES" -> value.multiply(HECTARE_TO_ACRE).setScale(4, RoundingMode.HALF_UP);
            case "CENT", "CENTS" -> value.multiply(CENT_TO_ACRE).setScale(4, RoundingMode.HALF_UP);
            case "SQ_METRE", "SQ_METRES", "SQM" -> value.multiply(SQ_METRE_TO_ACRE).setScale(4, RoundingMode.HALF_UP);
            default -> throw new BadRequestException("Unsupported land measurement unit: " + unit);
        };
    }

    public static BigDecimal fromAcres(BigDecimal acres, String targetUnit) {
        if (acres == null) return BigDecimal.ZERO;
        if (targetUnit == null) return acres.setScale(2, RoundingMode.HALF_UP);
        return switch (targetUnit.trim().toUpperCase()) {
            case "ACRE", "ACRES" -> acres.setScale(2, RoundingMode.HALF_UP);
            case "HECTARE", "HECTARES" -> acres.divide(HECTARE_TO_ACRE, 2, RoundingMode.HALF_UP);
            case "CENT", "CENTS" -> acres.divide(CENT_TO_ACRE, 2, RoundingMode.HALF_UP);
            case "SQ_METRE", "SQ_METRES", "SQM" -> acres.divide(SQ_METRE_TO_ACRE, 2, RoundingMode.HALF_UP);
            default -> acres.setScale(2, RoundingMode.HALF_UP);
        };
    }
}
