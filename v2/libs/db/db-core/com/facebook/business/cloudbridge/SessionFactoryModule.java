/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.datamodels.config.ConfigEntry
 *  com.facebook.business.cloudbridge.datamodels.config.ConfigEntryUpdate
 *  com.facebook.business.cloudbridge.datamodels.configrepository.ChangelogEntity
 *  com.facebook.business.cloudbridge.datamodels.configrepository.ConfigEntity
 *  com.facebook.business.cloudbridge.datamodels.dataset.DataSet
 *  com.facebook.business.cloudbridge.datamodels.tenant.Tenant
 *  com.facebook.business.cloudbridge.datamodels.tenant.TenantIngressDomain
 *  com.facebook.business.cloudbridge.infra.core.JdbcMetadata
 *  com.zaxxer.hikari.HikariConfig
 *  com.zaxxer.hikari.HikariDataSource
 *  dagger.Module
 *  dagger.Provides
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.time.Duration
 *  kotlin.time.DurationKt
 *  kotlin.time.DurationUnit
 *  org.hibernate.SessionFactory
 *  org.hibernate.boot.MetadataSources
 *  org.hibernate.boot.registry.StandardServiceRegistry
 *  org.hibernate.boot.registry.StandardServiceRegistryBuilder
 *  org.hibernate.service.ServiceRegistry
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge;

import com.facebook.business.cloudbridge.datamodels.config.ConfigEntry;
import com.facebook.business.cloudbridge.datamodels.config.ConfigEntryUpdate;
import com.facebook.business.cloudbridge.datamodels.configrepository.ChangelogEntity;
import com.facebook.business.cloudbridge.datamodels.configrepository.ConfigEntity;
import com.facebook.business.cloudbridge.datamodels.dataset.DataSet;
import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import com.facebook.business.cloudbridge.datamodels.tenant.TenantIngressDomain;
import com.facebook.business.cloudbridge.infra.core.JdbcMetadata;
import com.facebook.business.cloudbridge.properties.DataSourceProperties;
import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import dagger.Module;
import dagger.Provides;
import javax.inject.Singleton;
import javax.sql.DataSource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import org.hibernate.SessionFactory;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.service.ServiceRegistry;
import org.jetbrains.annotations.NotNull;

@Module
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0006H\u0007J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007\u00a8\u0006\r"}, d2={"Lcom/facebook/business/cloudbridge/SessionFactoryModule;", "", "()V", "getMetadataSources", "Lorg/hibernate/boot/MetadataSources;", "jdbcMetadata", "Lcom/facebook/business/cloudbridge/infra/core/JdbcMetadata;", "dataSource", "Ljavax/sql/DataSource;", "provideDataSource", "jdbcConfig", "provideSessionFactory", "Lorg/hibernate/SessionFactory;", "signals.cloudbridge.v2.libs.db.db-core.jar-java17"})
public final class SessionFactoryModule {
    @Provides
    @Singleton
    @NotNull
    public final DataSource provideDataSource(@NotNull JdbcMetadata jdbcConfig) {
        HikariConfig hikariConfig;
        Intrinsics.checkNotNullParameter((Object)jdbcConfig, (String)"jdbcConfig");
        if (!jdbcConfig.isPresent()) {
            throw new IllegalStateException("rmdbs not configured. config=" + jdbcConfig);
        }
        HikariConfig $this$provideDataSource_u24lambda_u240 = hikariConfig = new HikariConfig();
        boolean bl = false;
        $this$provideDataSource_u24lambda_u240.setDriverClassName(jdbcConfig.getDriver());
        $this$provideDataSource_u24lambda_u240.setJdbcUrl(jdbcConfig.getUrl());
        $this$provideDataSource_u24lambda_u240.setUsername(jdbcConfig.getUsername());
        $this$provideDataSource_u24lambda_u240.setPassword(jdbcConfig.getPassword());
        $this$provideDataSource_u24lambda_u240.setMinimumIdle(Math.min(jdbcConfig.getMinPoolSize(), jdbcConfig.getMaxPoolSize()));
        $this$provideDataSource_u24lambda_u240.setMaximumPoolSize(jdbcConfig.getMaxPoolSize());
        $this$provideDataSource_u24lambda_u240.setIdleTimeout(Duration.getInWholeMilliseconds-impl((long)DurationKt.toDuration((int)jdbcConfig.getMaxIdleTime(), (DurationUnit)DurationUnit.SECONDS)));
        $this$provideDataSource_u24lambda_u240.setAutoCommit(false);
        HikariConfig hikariConfig2 = hikariConfig;
        return (DataSource)new HikariDataSource(hikariConfig2);
    }

    @Provides
    @Singleton
    @NotNull
    public final SessionFactory provideSessionFactory(@NotNull JdbcMetadata jdbcConfig, @NotNull DataSource dataSource) {
        Intrinsics.checkNotNullParameter((Object)jdbcConfig, (String)"jdbcConfig");
        Intrinsics.checkNotNullParameter((Object)dataSource, (String)"dataSource");
        MetadataSources metadataSources = this.getMetadataSources(jdbcConfig, dataSource);
        metadataSources.addAnnotatedClass(Tenant.class);
        metadataSources.addAnnotatedClass(TenantIngressDomain.class);
        metadataSources.addAnnotatedClass(DataSet.class);
        metadataSources.addAnnotatedClass(ConfigEntry.class);
        metadataSources.addAnnotatedClass(ConfigEntryUpdate.class);
        metadataSources.addAnnotatedClass(ConfigEntity.class);
        metadataSources.addAnnotatedClass(ChangelogEntity.class);
        SessionFactory sessionFactory = metadataSources.buildMetadata().buildSessionFactory();
        Intrinsics.checkNotNullExpressionValue((Object)sessionFactory, (String)"buildSessionFactory(...)");
        return sessionFactory;
    }

    private final MetadataSources getMetadataSources(JdbcMetadata jdbcMetadata, DataSource dataSource) {
        StandardServiceRegistry standardServiceRegistry = new StandardServiceRegistryBuilder().applySettings(DataSourceProperties.INSTANCE.getProperties(jdbcMetadata)).applySetting("jakarta.persistence.jtaDataSource", (Object)dataSource).applySetting("hibernate.connection.provider_disables_autocommit", (Object)true).build();
        return new MetadataSources((ServiceRegistry)standardServiceRegistry);
    }
}

