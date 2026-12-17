package com.banking.dashboard.mapper;

import com.banking.dashboard.bo.SchemaColumnBo;
import com.banking.dashboard.dto.SchemaTableInfo;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SchemaTableMapper {

    SchemaTableInfo toDto(SchemaColumnBo bo);
}
