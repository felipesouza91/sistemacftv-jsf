package com.felipe.util;

import jakarta.annotation.Resource;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Produces;
import liquibase.integration.jakarta.cdi.CDILiquibaseConfig;
import liquibase.integration.jakarta.cdi.annotations.LiquibaseType; // <-- ATENÇÃO AQUI (.jakarta.)
import liquibase.resource.ClassLoaderResourceAccessor;
import liquibase.resource.ResourceAccessor;

import javax.sql.DataSource;

@ApplicationScoped
public class LiquibaseProducer {

    // Match this JNDI name to your application server's DataSource
    @Resource(name = "sistema")
    private DataSource sistema;

    @Produces
    @LiquibaseType
    public CDILiquibaseConfig createConfig() {
        CDILiquibaseConfig config = new CDILiquibaseConfig();
        config.setChangeLog("db/db.changelog-master.yaml");
        return config;
    }

    @Produces
    @LiquibaseType
    public DataSource createDataSource() {
        return sistema;
    }

    //     @Produces
    // @LiquibaseType
    // public DataSource createDataSource() throws NamingException {
    // 	InitialContext ctx = new InitialContext();
    //     return (DataSource) ctx.lookup("java:comp/env/sistema");
    // }

    @Produces
    @LiquibaseType
    public ResourceAccessor create() {
        return new ClassLoaderResourceAccessor(Thread.currentThread().getContextClassLoader());
    }
}
