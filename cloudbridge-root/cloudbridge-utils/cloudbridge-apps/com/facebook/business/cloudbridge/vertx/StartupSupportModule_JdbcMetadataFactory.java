/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.JdbcMetadata
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 */
package com.facebook.business.cloudbridge.vertx;

import com.facebook.business.cloudbridge.infra.core.JdbcMetadata;
import com.facebook.business.cloudbridge.vertx.StartupSupportModule;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class StartupSupportModule_JdbcMetadataFactory
implements Factory<JdbcMetadata> {
    private final StartupSupportModule module;

    public StartupSupportModule_JdbcMetadataFactory(StartupSupportModule module) {
        this.module = module;
    }

    public JdbcMetadata get() {
        return StartupSupportModule_JdbcMetadataFactory.jdbcMetadata(this.module);
    }

    public static StartupSupportModule_JdbcMetadataFactory create(StartupSupportModule module) {
        return new StartupSupportModule_JdbcMetadataFactory(module);
    }

    public static JdbcMetadata jdbcMetadata(StartupSupportModule instance) {
        return (JdbcMetadata)Preconditions.checkNotNullFromProvides((Object)instance.jdbcMetadata());
    }
}

