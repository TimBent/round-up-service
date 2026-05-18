package org.example.domain.helpers;

import java.util.List;

public class RoundUpCalculator {

    /**
     *
     * Get the remainder of the transaction amount to nearest pound
     *
     * @param minorUnits
     * @return
     */
    public Long getRemainder(Long minorUnits) {
        Long remainder = minorUnits % 100;
        if( remainder == 0 ) {
            return 0L;
        }
        return 100 - remainder;
    }

    public Long getRoundedUpValue(List<Long> transactions) {
        return transactions.stream()
                .mapToLong( this::getRemainder)
                .sum();
    }

}
