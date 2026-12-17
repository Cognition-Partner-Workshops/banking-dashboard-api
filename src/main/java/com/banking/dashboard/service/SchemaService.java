package com.banking.dashboard.service;

import com.banking.dashboard.bo.SchemaColumnBo;
import com.banking.dashboard.dto.SchemaTableInfo;
import com.banking.dashboard.mapper.SchemaTableMapper;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SchemaService {

    @PersistenceContext
    private EntityManager entityManager;

    private final SchemaTableMapper schemaTableMapper;

    public SchemaService(SchemaTableMapper schemaTableMapper) {
        this.schemaTableMapper = schemaTableMapper;
    }

    @SuppressWarnings("unchecked")
    public List<SchemaTableInfo> getSchemaTablesAndColumns() {
        String sql = """
                SELECT t.table_name, t.table_type, c.column_name, c.data_type, c.is_nullable, c.ordinal_position
                FROM information_schema.tables t
                JOIN information_schema.columns c ON t.table_name = c.table_name AND t.table_schema = c.table_schema
                WHERE t.table_schema = 'banking'
                ORDER BY t.table_name, c.ordinal_position
                """;

        Query query = entityManager.createNativeQuery(sql);
        List<Object[]> results = query.getResultList();

        return results.stream()
                .map(this::toBo)
                .map(schemaTableMapper::toDto)
                .toList();
    }

    // information_schema rows are positional Object[] values, which MapStruct cannot map declaratively.
    private SchemaColumnBo toBo(Object[] row) {
        return new SchemaColumnBo(
                (String) row[0],
                (String) row[1],
                (String) row[2],
                (String) row[3],
                (String) row[4],
                ((Number) row[5]).intValue());
    }
}
