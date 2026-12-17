package com.banking.dashboard.service;

import com.banking.dashboard.exception.InvalidRequestException;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CustomerTierTest {

    @Test
    void fromParameter_isCaseAndWhitespaceInsensitive() {
        assertThat(CustomerTier.fromParameter(" silver ")).isEqualTo(CustomerTier.SILVER);
    }

    @Test
    void fromParameter_rejectsUnknownValueWithoutEchoingIt() {
        assertThatThrownBy(() -> CustomerTier.fromParameter("<b>DIAMOND</b>"))
                .isInstanceOf(InvalidRequestException.class)
                .hasMessage("Invalid tier; expected one of PLATINUM, GOLD, SILVER, BRONZE");
    }

    @Test
    void includesDepositBalance_usesInclusiveThreshold() {
        assertThat(CustomerTier.GOLD.includesDepositBalance(new BigDecimal("250000"))).isTrue();
        assertThat(CustomerTier.GOLD.includesDepositBalance(new BigDecimal("249999.99"))).isFalse();
        assertThat(CustomerTier.GOLD.includesDepositBalance(null)).isFalse();
    }
}
