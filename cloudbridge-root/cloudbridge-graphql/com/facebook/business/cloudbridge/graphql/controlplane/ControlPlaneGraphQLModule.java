/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.databind.DeserializationFeature
 *  com.fasterxml.jackson.databind.ObjectMapper
 *  dagger.Module
 *  dagger.Provides
 *  javax.inject.Named
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  okhttp3.OkHttpClient
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.graphql.controlplane;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import dagger.Module;
import dagger.Provides;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;

@Module
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007J\b\u0010\u0005\u001a\u00020\u0006H\u0007\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/graphql/controlplane/ControlPlaneGraphQLModule;", "", "()V", "provideConfiguredObjectMapper", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "provideOkHttpClient", "Lokhttp3/OkHttpClient;", "signals.cloudbridge.cloudbridge-root.cloudbridge-graphql.jar-java17"})
public final class ControlPlaneGraphQLModule {
    @NotNull
    public static final ControlPlaneGraphQLModule INSTANCE = new ControlPlaneGraphQLModule();

    private ControlPlaneGraphQLModule() {
    }

    @Provides
    @Singleton
    @Named(value="OkHttpClient")
    @NotNull
    public final OkHttpClient provideOkHttpClient() {
        return new OkHttpClient();
    }

    @Provides
    @Singleton
    @Named(value="ObjectMapperWithoutFailOnUnknownProperties")
    @NotNull
    public final ObjectMapper provideConfiguredObjectMapper() {
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        return objectMapper;
    }
}

