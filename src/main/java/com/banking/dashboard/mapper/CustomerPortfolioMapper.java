package com.banking.dashboard.mapper;

import com.banking.dashboard.bo.CustomerPortfolioBo;
import com.banking.dashboard.dto.CustomerPortfolioDto;
import com.banking.dashboard.entity.CustomerPortfolio;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CustomerPortfolioMapper {

    CustomerPortfolioBo toBo(CustomerPortfolio entity);

    CustomerPortfolioDto toDto(CustomerPortfolioBo bo);
}
