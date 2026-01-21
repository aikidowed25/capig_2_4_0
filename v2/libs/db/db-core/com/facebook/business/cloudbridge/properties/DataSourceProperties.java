/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.JdbcMetadata
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.properties;

import com.facebook.business.cloudbridge.infra.core.JdbcMetadata;
import java.util.Properties;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"}, d2={"Lcom/facebook/business/cloudbridge/properties/DataSourceProperties;", "", "()V", "HIBERNATE_CACHE_REGION_FACTORY_CLASS_KEY", "", "HIBERNATE_CACHE_REGION_FACTORY_CLASS_VALUE", "HIBERNATE_CACHE_USE_SECOND_LEVEL_CACHE_KEY", "HIBERNATE_CACHE_USE_SECOND_LEVEL_CACHE_VALUE", "HIBERNATE_DIALECT_KEY", "HIBERNATE_ENABLE_LAZY_LOAD_NO_TRANS_KEY", "HIBERNATE_ENABLE_LAZY_LOAD_NO_TRANS_VALUE", "HIBERNATE_HBM2DDL_KEY", "HIBERNATE_JAVAX_CACHE_PROVIDER_KEY", "HIBERNATE_JAVAX_CACHE_PROVIDER_VALUE", "HIBERNATE_JAVAX_CACHE_URI_KEY", "HIBERNATE_JAVAX_CACHE_URI_VALUE", "HIBERNATE_JDBC_BATCH_SIZE_KEY", "HIBERNATE_JDBC_BATCH_SIZE_VALUE", "getProperties", "Ljava/util/Properties;", "jdbcMetadata", "Lcom/facebook/business/cloudbridge/infra/core/JdbcMetadata;", "signals.cloudbridge.v2.libs.db.db-core.jar-java17"})
public final class DataSourceProperties {
    @NotNull
    public static final DataSourceProperties INSTANCE = new DataSourceProperties();
    @NotNull
    private static final String HIBERNATE_DIALECT_KEY = "hibernate.dialect";
    @NotNull
    private static final String HIBERNATE_HBM2DDL_KEY = "hibernate.hbm2ddl.auto";
    @NotNull
    private static final String HIBERNATE_JDBC_BATCH_SIZE_KEY = "hibernate.jdbc.batch_size";
    @NotNull
    private static final String HIBERNATE_JDBC_BATCH_SIZE_VALUE = "20";
    @NotNull
    private static final String HIBERNATE_ENABLE_LAZY_LOAD_NO_TRANS_KEY = "hibernate.enable_lazy_load_no_trans";
    @NotNull
    private static final String HIBERNATE_ENABLE_LAZY_LOAD_NO_TRANS_VALUE = "true";
    @NotNull
    private static final String HIBERNATE_CACHE_USE_SECOND_LEVEL_CACHE_KEY = "hibernate.cache.use_second_level_cache";
    @NotNull
    private static final String HIBERNATE_CACHE_USE_SECOND_LEVEL_CACHE_VALUE = "true";
    @NotNull
    private static final String HIBERNATE_CACHE_REGION_FACTORY_CLASS_KEY = "hibernate.cache.region.factory_class";
    @NotNull
    private static final String HIBERNATE_CACHE_REGION_FACTORY_CLASS_VALUE = "jcache";
    @NotNull
    private static final String HIBERNATE_JAVAX_CACHE_PROVIDER_KEY = "hibernate.javax.cache.provider";
    @NotNull
    private static final String HIBERNATE_JAVAX_CACHE_PROVIDER_VALUE = "org.ehcache.jsr107.EhcacheCachingProvider";
    @NotNull
    private static final String HIBERNATE_JAVAX_CACHE_URI_KEY = "hibernate.javax.cache.uri";
    @NotNull
    private static final String HIBERNATE_JAVAX_CACHE_URI_VALUE = "ehcache3.xml";

    private DataSourceProperties() {
    }

    @NotNull
    public final Properties getProperties(@NotNull JdbcMetadata jdbcMetadata) {
        Intrinsics.checkNotNullParameter((Object)jdbcMetadata, (String)"jdbcMetadata");
        Properties properties = new Properties();
        properties.setProperty(HIBERNATE_DIALECT_KEY, jdbcMetadata.getDialect());
        properties.setProperty(HIBERNATE_HBM2DDL_KEY, jdbcMetadata.getHbm2ddl());
        properties.setProperty(HIBERNATE_JDBC_BATCH_SIZE_KEY, HIBERNATE_JDBC_BATCH_SIZE_VALUE);
        properties.setProperty(HIBERNATE_ENABLE_LAZY_LOAD_NO_TRANS_KEY, "true");
        properties.setProperty(HIBERNATE_CACHE_USE_SECOND_LEVEL_CACHE_KEY, "true");
        properties.setProperty(HIBERNATE_CACHE_REGION_FACTORY_CLASS_KEY, HIBERNATE_CACHE_REGION_FACTORY_CLASS_VALUE);
        properties.setProperty(HIBERNATE_JAVAX_CACHE_PROVIDER_KEY, HIBERNATE_JAVAX_CACHE_PROVIDER_VALUE);
        properties.setProperty(HIBERNATE_JAVAX_CACHE_URI_KEY, HIBERNATE_JAVAX_CACHE_URI_VALUE);
        return properties;
    }
}

