package com.project.moneyTracker.common.infrastructure.persistence.config;

import liquibase.integration.spring.SpringLiquibase;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;

@Configuration
public class LiquibaseConfig {

    @Value("${spring.liquibase.change-log}")
    private String changeLogPath;

    @Value("${spring.liquibase.enabled:true}")
    private boolean enabled;

    @Value("${spring.liquibase.default-schema:public}")
    private String defaultSchema;

    @Bean
    public SpringLiquibase liquibase(DataSource dataSource) {
        SpringLiquibase liquibase = new SpringLiquibase();
        liquibase.setDataSource(dataSource);
        liquibase.setChangeLog(changeLogPath);
        liquibase.setShouldRun(enabled);
        liquibase.setDefaultSchema(defaultSchema);

        // Esto ayuda a que no haya conflictos en entornos concurrentes
        liquibase.setDropFirst(false);

        return liquibase;
    }
}
