package com.FSD.Config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.core.io.ClassPathResource;
import org.springframework.jdbc.datasource.init.ScriptUtils;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.ResultSet;

/**
 * Automatically creates schema and seeds initial data from db_schema.sql
 * when the database has not yet been initialized, strictly before JPA starts.
 */
@Component
public class DatabaseSchemaInitializer implements BeanPostProcessor {

    private static final Logger logger = LoggerFactory.getLogger(DatabaseSchemaInitializer.class);
    private boolean initialized = false;

    @Override
    public Object postProcessAfterInitialization(Object bean, String beanName) throws BeansException {
        if (!initialized && bean instanceof DataSource dataSource) {
            initialized = true;
            initializeIfEmpty(dataSource);
        }
        return bean;
    }

    private void initializeIfEmpty(DataSource dataSource) {
        try (Connection connection = dataSource.getConnection()) {
            if (tableExists(connection, "employee") && tableExists(connection, "login_details")) {
                logger.info("Database schema already exists; skipping db_schema.sql initialization.");
                return;
            }
            logger.info("Empty database detected; executing db_schema.sql...");
            ScriptUtils.executeSqlScript(connection, new ClassPathResource("db_schema.sql"));
            logger.info("Database schema and seed data initialized successfully.");
        } catch (Exception ex) {
            throw new IllegalStateException("Failed to initialize database from db_schema.sql", ex);
        }
    }

    private boolean tableExists(Connection connection, String tableName) throws Exception {
        DatabaseMetaData meta = connection.getMetaData();
        try (ResultSet rs = meta.getTables(null, null, tableName, new String[]{"TABLE"})) {
            if (rs.next()) {
                return true;
            }
        }
        try (ResultSet rsUpper = meta.getTables(null, null, tableName.toUpperCase(), new String[]{"TABLE"})) {
            return rsUpper.next();
        }
    }
}
