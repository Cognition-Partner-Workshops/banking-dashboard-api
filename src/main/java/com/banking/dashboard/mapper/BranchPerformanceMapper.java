package com.banking.dashboard.mapper;

import com.banking.dashboard.bo.BranchPerformanceBo;
import com.banking.dashboard.dto.BranchPerformanceDto;
import com.banking.dashboard.entity.BranchPerformance;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BranchPerformanceMapper {

    BranchPerformanceBo toBo(BranchPerformance entity);

    BranchPerformanceDto toDto(BranchPerformanceBo bo);
}
