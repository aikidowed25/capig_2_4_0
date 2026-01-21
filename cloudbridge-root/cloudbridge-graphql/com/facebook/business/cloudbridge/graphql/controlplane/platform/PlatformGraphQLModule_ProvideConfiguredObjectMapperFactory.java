/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.databind.ObjectMapper
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 */
package com.facebook.business.cloudbridge.graphql.controlplane.platform;

import com.facebook.business.cloudbridge.graphql.controlplane.platform.PlatformGraphQLModule;
import com.fasterxml.jackson.databind.ObjectMapper;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class PlatformGraphQLModule_ProvideConfiguredObjectMapperFactory
implements Factory<ObjectMapper> {
    public ObjectMapper get() {
        return PlatformGraphQLModule_ProvideConfiguredObjectMapperFactory.provideConfiguredObjectMapper();
    }

    public static PlatformGraphQLModule_ProvideConfiguredObjectMapperFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ObjectMapper provideConfiguredObjectMapper() {
        return (ObjectMapper)Preconditions.checkNotNullFromProvides((Object)PlatformGraphQLModule.INSTANCE.provideConfiguredObjectMapper());
    }

    private static final class InstanceHolder {
        private static final PlatformGraphQLModule_ProvideConfiguredObjectMapperFactory INSTANCE = new PlatformGraphQLModule_ProvideConfiguredObjectMapperFactory();

        private InstanceHolder() {
        }
    }
}

