package com.banking.dashboard.mapper;

import com.banking.dashboard.bo.LoanRiskSummaryBo;
import com.banking.dashboard.dto.LoanRiskSummaryDto;
import com.banking.dashboard.entity.LoanRiskSummary;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface LoanRiskSummaryMapper {

    LoanRiskSummaryBo toBo(LoanRiskSummary entity);

    LoanRiskSummaryDto toDto(LoanRiskSummaryBo bo);
}
