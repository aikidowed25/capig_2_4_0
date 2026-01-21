/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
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
package com.facebook.business.cloudbridge.commons.config;

import com.facebook.business.cloudbridge.commons.config.CliktMeterConfigKt;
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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0010$\n\u0000\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u001fR\u001d\u0010\u0003\u001a\u0004\u0018\u00010\u00048BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001d\u0010\t\u001a\u0004\u0018\u00010\u00048BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\n\u0010\u0006R\u001d\u0010\f\u001a\u0004\u0018\u00010\u00048BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\b\u001a\u0004\b\r\u0010\u0006R\u001d\u0010\u000f\u001a\u0004\u0018\u00010\u00048BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0011\u0010\b\u001a\u0004\b\u0010\u0010\u0006R\u001d\u0010\u0012\u001a\u0004\u0018\u00010\u00048BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0014\u0010\b\u001a\u0004\b\u0013\u0010\u0006R\u001d\u0010\u0015\u001a\u0004\u0018\u00010\u00048BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0017\u0010\b\u001a\u0004\b\u0016\u0010\u0006R\u001d\u0010\u0018\u001a\u0004\u0018\u00010\u00048BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001a\u0010\b\u001a\u0004\b\u0019\u0010\u0006R\u001d\u0010\u001b\u001a\u0004\u0018\u00010\u00048BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001d\u0010\b\u001a\u0004\b\u001c\u0010\u0006\u00a8\u0006 "}, d2={"Lcom/facebook/business/cloudbridge/commons/config/CliktMeterConfig;", "Lcom/github/ajalt/clikt/parameters/groups/OptionGroup;", "()V", "ampEnabled", "", "getAmpEnabled", "()Ljava/lang/String;", "ampEnabled$delegate", "Lkotlin/properties/ReadOnlyProperty;", "ampQueryEndpoint", "getAmpQueryEndpoint", "ampQueryEndpoint$delegate", "metricsIngesterLambdaArn", "getMetricsIngesterLambdaArn", "metricsIngesterLambdaArn$delegate", "otlpMetricsBucketName", "getOtlpMetricsBucketName", "otlpMetricsBucketName$delegate", "promHost", "getPromHost", "promHost$delegate", "promPort", "getPromPort", "promPort$delegate", "tsEnabled", "getTsEnabled", "tsEnabled$delegate", "tsRegion", "getTsRegion", "tsRegion$delegate", "toEnvMap", "", "signals.cloudbridge.v2.libs.common.v2-commons.jar-java17"})
public final class CliktMeterConfig
extends OptionGroup {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private final ReadOnlyProperty promHost$delegate = OptionWithValuesKt.option$default((ParameterHolder)((ParameterHolder)this), (String[])new String[0], (String)"Http hostname for prometheus, also enables prometheus if set", null, (boolean)false, (String)"PROM_HOST", null, null, null, (int)236, null).provideDelegate((ParameterHolder)this, $$delegatedProperties[0]);
    @NotNull
    private final ReadOnlyProperty promPort$delegate = OptionWithValuesKt.option$default((ParameterHolder)((ParameterHolder)this), (String[])new String[0], (String)"prom http port", null, (boolean)false, (String)"PROM_PORT", null, null, null, (int)236, null).provideDelegate((ParameterHolder)this, $$delegatedProperties[1]);
    @NotNull
    private final ReadOnlyProperty tsRegion$delegate = OptionWithValuesKt.option$default((ParameterHolder)((ParameterHolder)this), (String[])new String[0], (String)"region of AWS Timestream table", null, (boolean)false, (String)"TIMESTREAM_REGION", null, null, null, (int)236, null).provideDelegate((ParameterHolder)this, $$delegatedProperties[2]);
    @NotNull
    private final ReadOnlyProperty tsEnabled$delegate = OptionWithValuesKt.option$default((ParameterHolder)((ParameterHolder)this), (String[])new String[0], (String)"is AWS Timestream enabled", null, (boolean)false, (String)"TIMESTREAM_ENABLED", null, null, null, (int)236, null).provideDelegate((ParameterHolder)this, $$delegatedProperties[3]);
    @NotNull
    private final ReadOnlyProperty otlpMetricsBucketName$delegate = OptionWithValuesKt.option$default((ParameterHolder)((ParameterHolder)this), (String[])new String[0], (String)"S3 bucket name", null, (boolean)false, (String)"OTLP_METRICS_BUCKET_NAME", null, null, null, (int)236, null).provideDelegate((ParameterHolder)this, $$delegatedProperties[4]);
    @NotNull
    private final ReadOnlyProperty ampQueryEndpoint$delegate = OptionWithValuesKt.option$default((ParameterHolder)((ParameterHolder)this), (String[])new String[0], (String)"AWS Managed Prometheus query endpoint", null, (boolean)false, (String)"AMP_QUERY_ENDPOINT", null, null, null, (int)236, null).provideDelegate((ParameterHolder)this, $$delegatedProperties[5]);
    @NotNull
    private final ReadOnlyProperty ampEnabled$delegate = OptionWithValuesKt.option$default((ParameterHolder)((ParameterHolder)this), (String[])new String[0], (String)"is AWS Managed Prometheus enabled", null, (boolean)false, (String)"AMP_ENABLED", null, null, null, (int)236, null).provideDelegate((ParameterHolder)this, $$delegatedProperties[6]);
    @NotNull
    private final ReadOnlyProperty metricsIngesterLambdaArn$delegate = OptionWithValuesKt.option$default((ParameterHolder)((ParameterHolder)this), (String[])new String[0], (String)"AWS Lambda for ingesting metrics from s3 and exporting to AWS Managed Prometheus", null, (boolean)false, (String)"METRICS_INGRESTER_LAMBDA_ARN", null, null, null, (int)236, null).provideDelegate((ParameterHolder)this, $$delegatedProperties[7]);

    public CliktMeterConfig() {
        super(null, null, 3, null);
    }

    private final String getPromHost() {
        return (String)this.promHost$delegate.getValue((Object)this, $$delegatedProperties[0]);
    }

    private final String getPromPort() {
        return (String)this.promPort$delegate.getValue((Object)this, $$delegatedProperties[1]);
    }

    private final String getTsRegion() {
        return (String)this.tsRegion$delegate.getValue((Object)this, $$delegatedProperties[2]);
    }

    private final String getTsEnabled() {
        return (String)this.tsEnabled$delegate.getValue((Object)this, $$delegatedProperties[3]);
    }

    private final String getOtlpMetricsBucketName() {
        return (String)this.otlpMetricsBucketName$delegate.getValue((Object)this, $$delegatedProperties[4]);
    }

    private final String getAmpQueryEndpoint() {
        return (String)this.ampQueryEndpoint$delegate.getValue((Object)this, $$delegatedProperties[5]);
    }

    private final String getAmpEnabled() {
        return (String)this.ampEnabled$delegate.getValue((Object)this, $$delegatedProperties[6]);
    }

    private final String getMetricsIngesterLambdaArn() {
        return (String)this.metricsIngesterLambdaArn$delegate.getValue((Object)this, $$delegatedProperties[7]);
    }

    @NotNull
    public final Map<String, String> toEnvMap() {
        Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"PROM_HOST", (Object)this.getPromHost()), TuplesKt.to((Object)"PROM_PORT", (Object)this.getPromPort()), TuplesKt.to((Object)"TIMESTREAM_REGION", (Object)this.getTsRegion()), TuplesKt.to((Object)"TIMESTREAM_ENABLED", (Object)this.getTsEnabled()), TuplesKt.to((Object)"OTLP_METRICS_BUCKET_NAME", (Object)this.getOtlpMetricsBucketName()), TuplesKt.to((Object)"AMP_QUERY_ENDPOINT", (Object)this.getAmpQueryEndpoint()), TuplesKt.to((Object)"AMP_ENABLED", (Object)this.getAmpEnabled()), TuplesKt.to((Object)"METRICS_INGRESTER_LAMBDA_ARN", (Object)this.getMetricsIngesterLambdaArn())};
        return CliktMeterConfigKt.access$filterNotNullValues(MapsKt.mapOf((Pair[])pairArray));
    }

    static {
        KProperty[] kPropertyArray = new KProperty[]{Reflection.property1((PropertyReference1)((PropertyReference1)new PropertyReference1Impl(CliktMeterConfig.class, "promHost", "getPromHost()Ljava/lang/String;", 0))), Reflection.property1((PropertyReference1)((PropertyReference1)new PropertyReference1Impl(CliktMeterConfig.class, "promPort", "getPromPort()Ljava/lang/String;", 0))), Reflection.property1((PropertyReference1)((PropertyReference1)new PropertyReference1Impl(CliktMeterConfig.class, "tsRegion", "getTsRegion()Ljava/lang/String;", 0))), Reflection.property1((PropertyReference1)((PropertyReference1)new PropertyReference1Impl(CliktMeterConfig.class, "tsEnabled", "getTsEnabled()Ljava/lang/String;", 0))), Reflection.property1((PropertyReference1)((PropertyReference1)new PropertyReference1Impl(CliktMeterConfig.class, "otlpMetricsBucketName", "getOtlpMetricsBucketName()Ljava/lang/String;", 0))), Reflection.property1((PropertyReference1)((PropertyReference1)new PropertyReference1Impl(CliktMeterConfig.class, "ampQueryEndpoint", "getAmpQueryEndpoint()Ljava/lang/String;", 0))), Reflection.property1((PropertyReference1)((PropertyReference1)new PropertyReference1Impl(CliktMeterConfig.class, "ampEnabled", "getAmpEnabled()Ljava/lang/String;", 0))), Reflection.property1((PropertyReference1)((PropertyReference1)new PropertyReference1Impl(CliktMeterConfig.class, "metricsIngesterLambdaArn", "getMetricsIngesterLambdaArn()Ljava/lang/String;", 0)))};
        $$delegatedProperties = kPropertyArray;
    }
}

