/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.service.eventbridge.data.util.CloudbridgeMapFilterKt
 *  com.github.ajalt.clikt.core.ParameterHolder
 *  com.github.ajalt.clikt.parameters.groups.OptionGroup
 *  com.github.ajalt.clikt.parameters.options.OptionWithValuesKt
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.internal.PropertyReference1
 *  kotlin.jvm.internal.PropertyReference1Impl
 *  kotlin.jvm.internal.Reflection
 *  kotlin.properties.ReadOnlyProperty
 *  kotlin.reflect.KProperty
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.capig.main;

import com.facebook.business.cloudbridge.service.eventbridge.data.util.CloudbridgeMapFilterKt;
import com.github.ajalt.clikt.core.ParameterHolder;
import com.github.ajalt.clikt.parameters.groups.OptionGroup;
import com.github.ajalt.clikt.parameters.options.OptionWithValuesKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010$\n\u0000\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0013R\u001d\u0010\u0003\u001a\u0004\u0018\u00010\u00048BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001d\u0010\t\u001a\u0004\u0018\u00010\u00048BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\n\u0010\u0006R\u001d\u0010\f\u001a\u0004\u0018\u00010\u00048BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\b\u001a\u0004\b\r\u0010\u0006R\u001d\u0010\u000f\u001a\u0004\u0018\u00010\u00048BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0011\u0010\b\u001a\u0004\b\u0010\u0010\u0006\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/capig/main/CliktCapigOptions;", "Lcom/github/ajalt/clikt/parameters/groups/OptionGroup;", "()V", "appSecret", "", "getAppSecret", "()Ljava/lang/String;", "appSecret$delegate", "Lkotlin/properties/ReadOnlyProperty;", "host", "getHost", "host$delegate", "pipelineWorkerPoolSize", "getPipelineWorkerPoolSize", "pipelineWorkerPoolSize$delegate", "port", "getPort", "port$delegate", "toEnvMap", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-app.jar-java17"})
public final class CliktCapigOptions
extends OptionGroup {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private final ReadOnlyProperty host$delegate = OptionWithValuesKt.option$default((ParameterHolder)((ParameterHolder)this), (String[])new String[0], (String)"http host", null, (boolean)false, (String)"CAPIG_HOST_OVERRIDE", null, null, null, (int)236, null).provideDelegate((ParameterHolder)this, $$delegatedProperties[0]);
    @NotNull
    private final ReadOnlyProperty port$delegate = OptionWithValuesKt.option$default((ParameterHolder)((ParameterHolder)this), (String[])new String[0], (String)"http port", null, (boolean)false, (String)"CAPIG_PORT_OVERRIDE", null, null, null, (int)236, null).provideDelegate((ParameterHolder)this, $$delegatedProperties[1]);
    @NotNull
    private final ReadOnlyProperty appSecret$delegate = OptionWithValuesKt.option$default((ParameterHolder)((ParameterHolder)this), (String[])new String[0], (String)"app secret", null, (boolean)false, (String)"APP_SECRET", null, null, null, (int)236, null).provideDelegate((ParameterHolder)this, $$delegatedProperties[2]);
    @NotNull
    private final ReadOnlyProperty pipelineWorkerPoolSize$delegate;

    public CliktCapigOptions() {
        super(null, null, 3, null);
        String[] stringArray = new String[]{"--conversions-api-gateway-pipeline-worker-pool-size"};
        this.pipelineWorkerPoolSize$delegate = OptionWithValuesKt.option$default((ParameterHolder)((ParameterHolder)this), (String[])stringArray, (String)"The number of worker threads to dedicate to the Conversions API Gateway data pipeline", null, (boolean)false, (String)"CONVERSIONS_API_GATEWAY_PIPELINE_WORKER_POOL_SIZE", null, null, null, (int)236, null).provideDelegate((ParameterHolder)this, $$delegatedProperties[3]);
    }

    private final String getHost() {
        return (String)this.host$delegate.getValue((Object)this, $$delegatedProperties[0]);
    }

    private final String getPort() {
        return (String)this.port$delegate.getValue((Object)this, $$delegatedProperties[1]);
    }

    private final String getAppSecret() {
        return (String)this.appSecret$delegate.getValue((Object)this, $$delegatedProperties[2]);
    }

    private final String getPipelineWorkerPoolSize() {
        return (String)this.pipelineWorkerPoolSize$delegate.getValue((Object)this, $$delegatedProperties[3]);
    }

    @NotNull
    public final Map<String, String> toEnvMap() {
        Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"CAPIG_HOST_OVERRIDE", (Object)this.getHost()), TuplesKt.to((Object)"CAPIG_PORT_OVERRIDE", (Object)this.getPort()), TuplesKt.to((Object)"APP_SECRET", (Object)this.getAppSecret()), TuplesKt.to((Object)"CONVERSIONS_API_GATEWAY_PIPELINE_WORKER_POOL_SIZE", (Object)this.getPipelineWorkerPoolSize())};
        return CloudbridgeMapFilterKt.filterNotNullValues((Map)MapsKt.mapOf((Pair[])pairArray));
    }

    static {
        KProperty[] kPropertyArray = new KProperty[]{Reflection.property1((PropertyReference1)((PropertyReference1)new PropertyReference1Impl(CliktCapigOptions.class, "host", "getHost()Ljava/lang/String;", 0))), Reflection.property1((PropertyReference1)((PropertyReference1)new PropertyReference1Impl(CliktCapigOptions.class, "port", "getPort()Ljava/lang/String;", 0))), Reflection.property1((PropertyReference1)((PropertyReference1)new PropertyReference1Impl(CliktCapigOptions.class, "appSecret", "getAppSecret()Ljava/lang/String;", 0))), Reflection.property1((PropertyReference1)((PropertyReference1)new PropertyReference1Impl(CliktCapigOptions.class, "pipelineWorkerPoolSize", "getPipelineWorkerPoolSize()Ljava/lang/String;", 0)))};
        $$delegatedProperties = kPropertyArray;
    }
}

