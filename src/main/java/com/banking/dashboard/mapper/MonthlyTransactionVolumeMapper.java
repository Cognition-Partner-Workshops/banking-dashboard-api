package com.banking.dashboard.mapper;

import com.banking.dashboard.bo.MonthlyTransactionVolumeBo;
import com.banking.dashboard.dto.MonthlyTransactionVolumeDto;
import com.banking.dashboard.entity.MonthlyTransactionVolume;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface MonthlyTransactionVolumeMapper {

    MonthlyTransactionVolumeBo toBo(MonthlyTransactionVolume entity);

    MonthlyTransactionVolumeDto toDto(MonthlyTransactionVolumeBo bo);
}
