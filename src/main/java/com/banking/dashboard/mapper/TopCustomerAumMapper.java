package com.banking.dashboard.mapper;

import com.banking.dashboard.bo.TopCustomerAumBo;
import com.banking.dashboard.dto.TopCustomerAumDto;
import com.banking.dashboard.entity.TopCustomerAum;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TopCustomerAumMapper {

    TopCustomerAumBo toBo(TopCustomerAum entity);

    TopCustomerAumDto toDto(TopCustomerAumBo bo);
}
