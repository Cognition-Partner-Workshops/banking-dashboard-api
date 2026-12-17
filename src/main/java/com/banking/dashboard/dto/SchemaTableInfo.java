package com.banking.dashboard.dto;

public record SchemaTableInfo(String tableName, String tableType, String columnName,
                              String dataType, String isNullable, Integer ordinalPosition) {}
