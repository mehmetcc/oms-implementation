package org.mehmetcc.account.dto;

import java.math.BigDecimal;

public record TotalAssetsResponse(
        String customerId,
        BigDecimal totalAssetsValue
) {
}
