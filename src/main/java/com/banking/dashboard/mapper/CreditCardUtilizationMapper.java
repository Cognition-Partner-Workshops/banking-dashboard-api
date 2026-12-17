package com.banking.dashboard.mapper;

import com.banking.dashboard.bo.CreditCardUtilizationBo;
import com.banking.dashboard.dto.CreditCardUtilizationDto;
import com.banking.dashboard.entity.CreditCardUtilization;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CreditCardUtilizationMapper {

    CreditCardUtilizationBo toBo(CreditCardUtilization entity);

    CreditCardUtilizationDto toDto(CreditCardUtilizationBo bo);
}
