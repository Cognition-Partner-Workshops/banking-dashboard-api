package com.banking.dashboard.bo;

public record SchemaColumnBo(String tableName, String tableType, String columnName,
                             String dataType, String isNullable, Integer ordinalPosition) {}
