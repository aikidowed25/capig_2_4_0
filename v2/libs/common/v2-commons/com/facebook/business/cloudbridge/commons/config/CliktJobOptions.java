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
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.PropertyReference1
 *  kotlin.jvm.internal.PropertyReference1Impl
 *  kotlin.jvm.internal.Reflection
 *  kotlin.properties.ReadOnlyProperty
 *  kotlin.reflect.KProperty
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.commons.config;

import com.facebook.business.cloudbridge.commons.config.CliktJobOptionsKt;
import com.github.ajalt.clikt.core.ParameterHolder;
import com.github.ajalt.clikt.parameters.groups.OptionGroup;
import com.github.ajalt.clikt.parameters.options.OptionWithValuesKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0010$\n\u0002\b\u0002\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0005\u00a2\u0006\u0002\u0010\u0002J\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u001cR\u001d\u0010\u0003\u001a\u0004\u0018\u00010\u00048BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001d\u0010\t\u001a\u0004\u0018\u00010\u00048BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\n\u0010\u0006R\u001d\u0010\f\u001a\u0004\u0018\u00010\u00048BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\b\u001a\u0004\b\r\u0010\u0006R\u001d\u0010\u000f\u001a\u0004\u0018\u00010\u00048BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0011\u0010\b\u001a\u0004\b\u0010\u0010\u0006R\u001d\u0010\u0012\u001a\u0004\u0018\u00010\u00048BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0014\u0010\b\u001a\u0004\b\u0013\u0010\u0006R\u001d\u0010\u0015\u001a\u0004\u0018\u00010\u00048BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0017\u0010\b\u001a\u0004\b\u0016\u0010\u0006R\u001d\u0010\u0018\u001a\u0004\u0018\u00010\u00048BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001a\u0010\b\u001a\u0004\b\u0019\u0010\u0006\u00a8\u0006\u001e"}, d2={"Lcom/facebook/business/cloudbridge/commons/config/CliktJobOptions;", "Lcom/github/ajalt/clikt/parameters/groups/OptionGroup;", "()V", "ecsClusterArn", "", "getEcsClusterArn", "()Ljava/lang/String;", "ecsClusterArn$delegate", "Lkotlin/properties/ReadOnlyProperty;", "jobLogLevel", "getJobLogLevel", "jobLogLevel$delegate", "jobMaxDurationMinutes", "getJobMaxDurationMinutes", "jobMaxDurationMinutes$delegate", "jobName", "getJobName", "jobName$delegate", "jobParamsJsonString", "getJobParamsJsonString", "jobParamsJsonString$delegate", "securityGroupId", "getSecurityGroupId", "securityGroupId$delegate", "subnetId", "getSubnetId", "subnetId$delegate", "toEnvMap", "", "Companion", "signals.cloudbridge.v2.libs.common.v2-commons.jar-java17"})
public final class CliktJobOptions
extends OptionGroup {
    @NotNull
    public static final Companion Companion;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private final ReadOnlyProperty ecsClusterArn$delegate = OptionWithValuesKt.option$default((ParameterHolder)((ParameterHolder)this), (String[])new String[0], (String)"ecs cluster arn", null, (boolean)false, (String)"ECS_CLUSTER_ARN", null, null, null, (int)236, null).provideDelegate((ParameterHolder)this, $$delegatedProperties[0]);
    @NotNull
    private final ReadOnlyProperty securityGroupId$delegate = OptionWithValuesKt.option$default((ParameterHolder)((ParameterHolder)this), (String[])new String[0], (String)"security group id", null, (boolean)false, (String)"SECURITY_GROUP_ID", null, null, null, (int)236, null).provideDelegate((ParameterHolder)this, $$delegatedProperties[1]);
    @NotNull
    private final ReadOnlyProperty subnetId$delegate = OptionWithValuesKt.option$default((ParameterHolder)((ParameterHolder)this), (String[])new String[0], (String)"subnet id", null, (boolean)false, (String)"SUBNET_ID", null, null, null, (int)236, null).provideDelegate((ParameterHolder)this, $$delegatedProperties[2]);
    @NotNull
    private final ReadOnlyProperty jobName$delegate = OptionWithValuesKt.option$default((ParameterHolder)((ParameterHolder)this), (String[])new String[0], (String)"job name", null, (boolean)false, (String)"JOB_NAME", null, null, null, (int)236, null).provideDelegate((ParameterHolder)this, $$delegatedProperties[3]);
    @NotNull
    private final ReadOnlyProperty jobLogLevel$delegate = OptionWithValuesKt.option$default((ParameterHolder)((ParameterHolder)this), (String[])new String[0], (String)"job log level", null, (boolean)false, (String)"JOB_LOG_LEVEL", null, null, null, (int)236, null).provideDelegate((ParameterHolder)this, $$delegatedProperties[4]);
    @NotNull
    private final ReadOnlyProperty jobMaxDurationMinutes$delegate = OptionWithValuesKt.option$default((ParameterHolder)((ParameterHolder)this), (String[])new String[0], (String)"job max duration minutes", null, (boolean)false, (String)"JOB_DURATION_MAX_MINUTES", null, null, null, (int)236, null).provideDelegate((ParameterHolder)this, $$delegatedProperties[5]);
    @NotNull
    private final ReadOnlyProperty jobParamsJsonString$delegate = OptionWithValuesKt.option$default((ParameterHolder)((ParameterHolder)this), (String[])new String[0], (String)"job params json string", null, (boolean)false, (String)"JOB_PARAMS_JSON_STRING", null, null, null, (int)236, null).provideDelegate((ParameterHolder)this, $$delegatedProperties[6]);
    @NotNull
    public static final String UNINITIALIZED = "UNINITIALIZED";

    public CliktJobOptions() {
        super(null, null, 3, null);
    }

    private final String getEcsClusterArn() {
        return (String)this.ecsClusterArn$delegate.getValue((Object)this, $$delegatedProperties[0]);
    }

    private final String getSecurityGroupId() {
        return (String)this.securityGroupId$delegate.getValue((Object)this, $$delegatedProperties[1]);
    }

    private final String getSubnetId() {
        return (String)this.subnetId$delegate.getValue((Object)this, $$delegatedProperties[2]);
    }

    private final String getJobName() {
        return (String)this.jobName$delegate.getValue((Object)this, $$delegatedProperties[3]);
    }

    private final String getJobLogLevel() {
        return (String)this.jobLogLevel$delegate.getValue((Object)this, $$delegatedProperties[4]);
    }

    private final String getJobMaxDurationMinutes() {
        return (String)this.jobMaxDurationMinutes$delegate.getValue((Object)this, $$delegatedProperties[5]);
    }

    private final String getJobParamsJsonString() {
        return (String)this.jobParamsJsonString$delegate.getValue((Object)this, $$delegatedProperties[6]);
    }

    @NotNull
    public final Map<String, String> toEnvMap() {
        Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"ECS_CLUSTER_ARN", (Object)this.getEcsClusterArn()), TuplesKt.to((Object)"SECURITY_GROUP_ID", (Object)this.getSecurityGroupId()), TuplesKt.to((Object)"SUBNET_ID", (Object)this.getSubnetId()), TuplesKt.to((Object)"JOB_NAME", (Object)this.getJobName()), TuplesKt.to((Object)"JOB_LOG_LEVEL", (Object)this.getJobLogLevel()), TuplesKt.to((Object)"JOB_DURATION_MAX_MINUTES", (Object)this.getJobMaxDurationMinutes()), TuplesKt.to((Object)"JOB_PARAMS_JSON_STRING", (Object)this.getJobParamsJsonString())};
        return CliktJobOptionsKt.access$filterNotNullValues(MapsKt.mapOf((Pair[])pairArray));
    }

    static {
        KProperty[] kPropertyArray = new KProperty[]{Reflection.property1((PropertyReference1)((PropertyReference1)new PropertyReference1Impl(CliktJobOptions.class, "ecsClusterArn", "getEcsClusterArn()Ljava/lang/String;", 0))), Reflection.property1((PropertyReference1)((PropertyReference1)new PropertyReference1Impl(CliktJobOptions.class, "securityGroupId", "getSecurityGroupId()Ljava/lang/String;", 0))), Reflection.property1((PropertyReference1)((PropertyReference1)new PropertyReference1Impl(CliktJobOptions.class, "subnetId", "getSubnetId()Ljava/lang/String;", 0))), Reflection.property1((PropertyReference1)((PropertyReference1)new PropertyReference1Impl(CliktJobOptions.class, "jobName", "getJobName()Ljava/lang/String;", 0))), Reflection.property1((PropertyReference1)((PropertyReference1)new PropertyReference1Impl(CliktJobOptions.class, "jobLogLevel", "getJobLogLevel()Ljava/lang/String;", 0))), Reflection.property1((PropertyReference1)((PropertyReference1)new PropertyReference1Impl(CliktJobOptions.class, "jobMaxDurationMinutes", "getJobMaxDurationMinutes()Ljava/lang/String;", 0))), Reflection.property1((PropertyReference1)((PropertyReference1)new PropertyReference1Impl(CliktJobOptions.class, "jobParamsJsonString", "getJobParamsJsonString()Ljava/lang/String;", 0)))};
        $$delegatedProperties = kPropertyArray;
        Companion = new Companion(null);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/commons/config/CliktJobOptions$Companion;", "", "()V", "UNINITIALIZED", "", "signals.cloudbridge.v2.libs.common.v2-commons.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

