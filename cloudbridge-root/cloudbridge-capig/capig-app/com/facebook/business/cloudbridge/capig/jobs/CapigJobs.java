/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  ch.qos.logback.classic.Level
 *  ch.qos.logback.classic.LoggerContext
 *  com.facebook.business.cloudbridge.commons.config.CliktClusterMetadataKt
 *  com.facebook.business.cloudbridge.commons.config.CliktJdbcOptions
 *  com.facebook.business.cloudbridge.commons.config.CliktJobOptions
 *  com.facebook.business.cloudbridge.commons.config.CliktJobOptionsKt
 *  com.facebook.business.cloudbridge.commons.config.CliktMeterConfigKt
 *  com.facebook.business.cloudbridge.commons.config.CliktStartupOptions
 *  com.facebook.business.cloudbridge.commons.kover.CoverageIgnore
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.StartupMetadata
 *  com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregatorsModule
 *  com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule
 *  com.facebook.business.cloudbridge.vertx.DaggerStartupComponent
 *  com.facebook.business.cloudbridge.vertx.StartupComponent
 *  com.facebook.business.cloudbridge.vertx.StartupSupportModule
 *  com.github.ajalt.clikt.core.CliktCommand
 *  com.github.ajalt.clikt.parameters.groups.OptionGroup
 *  com.github.ajalt.clikt.parameters.groups.ParameterGroupKt
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.PropertyReference1
 *  kotlin.jvm.internal.PropertyReference1Impl
 *  kotlin.jvm.internal.Reflection
 *  kotlin.properties.ReadOnlyProperty
 *  kotlin.reflect.KProperty
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.slf4j.ILoggerFactory
 *  org.slf4j.LoggerFactory
 */
package com.facebook.business.cloudbridge.capig.jobs;

import ch.qos.logback.classic.Level;
import ch.qos.logback.classic.LoggerContext;
import com.facebook.business.cloudbridge.capig.jobs.CapigJobs;
import com.facebook.business.cloudbridge.capig.jobs.CapigJobsComponent;
import com.facebook.business.cloudbridge.capig.jobs.DaggerCapigJobsComponent;
import com.facebook.business.cloudbridge.commons.config.CliktClusterMetadataKt;
import com.facebook.business.cloudbridge.commons.config.CliktJdbcOptions;
import com.facebook.business.cloudbridge.commons.config.CliktJobOptions;
import com.facebook.business.cloudbridge.commons.config.CliktJobOptionsKt;
import com.facebook.business.cloudbridge.commons.config.CliktMeterConfigKt;
import com.facebook.business.cloudbridge.commons.config.CliktStartupOptions;
import com.facebook.business.cloudbridge.commons.kover.CoverageIgnore;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.StartupMetadata;
import com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregatorsModule;
import com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule;
import com.facebook.business.cloudbridge.vertx.DaggerStartupComponent;
import com.facebook.business.cloudbridge.vertx.StartupComponent;
import com.facebook.business.cloudbridge.vertx.StartupSupportModule;
import com.github.ajalt.clikt.core.CliktCommand;
import com.github.ajalt.clikt.parameters.groups.OptionGroup;
import com.github.ajalt.clikt.parameters.groups.ParameterGroupKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.slf4j.ILoggerFactory;
import org.slf4j.LoggerFactory;

@CoverageIgnore(reason="This class is entry point to app and can be tested with integration tests")
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0001\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0014\u0010\n\u001a\u0004\b\u0012\u0010\u0013\u00a8\u0006\u0018"}, d2={"Lcom/facebook/business/cloudbridge/capig/jobs/CapigJobs;", "Lcom/github/ajalt/clikt/core/CliktCommand;", "()V", "factory", "Lch/qos/logback/classic/LoggerContext;", "jdbcOptions", "Lcom/facebook/business/cloudbridge/commons/config/CliktJdbcOptions;", "getJdbcOptions", "()Lcom/facebook/business/cloudbridge/commons/config/CliktJdbcOptions;", "jdbcOptions$delegate", "Lkotlin/properties/ReadOnlyProperty;", "jobOptions", "Lcom/facebook/business/cloudbridge/commons/config/CliktJobOptions;", "getJobOptions", "()Lcom/facebook/business/cloudbridge/commons/config/CliktJobOptions;", "jobOptions$delegate", "startupOptions", "Lcom/facebook/business/cloudbridge/commons/config/CliktStartupOptions;", "getStartupOptions", "()Lcom/facebook/business/cloudbridge/commons/config/CliktStartupOptions;", "startupOptions$delegate", "run", "", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-app.jar-java17"})
public final class CapigJobs
extends CliktCommand {
    @NotNull
    public static final Companion Companion;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private final LoggerContext factory;
    @NotNull
    private final ReadOnlyProperty startupOptions$delegate;
    @NotNull
    private final ReadOnlyProperty jdbcOptions$delegate;
    @NotNull
    private final ReadOnlyProperty jobOptions$delegate;
    @NotNull
    private static final String CLUSTER_DATA_KEY = "capig_env";
    @NotNull
    private static final String JOB_DEFAULT_DURATION_MAX_MINUTES = "60";
    @NotNull
    private static final KLogger logger;

    public CapigJobs() {
        super(null, null, null, false, false, null, null, false, false, 511, null);
        ILoggerFactory iLoggerFactory = LoggerFactory.getILoggerFactory();
        Intrinsics.checkNotNull((Object)iLoggerFactory, (String)"null cannot be cast to non-null type ch.qos.logback.classic.LoggerContext");
        this.factory = (LoggerContext)iLoggerFactory;
        this.startupOptions$delegate = ParameterGroupKt.provideDelegate((OptionGroup)((OptionGroup)new CliktStartupOptions()), (CliktCommand)this, $$delegatedProperties[0]);
        this.jdbcOptions$delegate = ParameterGroupKt.provideDelegate((OptionGroup)((OptionGroup)new CliktJdbcOptions()), (CliktCommand)this, $$delegatedProperties[1]);
        this.jobOptions$delegate = ParameterGroupKt.provideDelegate((OptionGroup)((OptionGroup)new CliktJobOptions()), (CliktCommand)this, $$delegatedProperties[2]);
    }

    private final CliktStartupOptions getStartupOptions() {
        return (CliktStartupOptions)this.startupOptions$delegate.getValue((Object)this, $$delegatedProperties[0]);
    }

    private final CliktJdbcOptions getJdbcOptions() {
        return (CliktJdbcOptions)this.jdbcOptions$delegate.getValue((Object)this, $$delegatedProperties[1]);
    }

    private final CliktJobOptions getJobOptions() {
        return (CliktJobOptions)this.jobOptions$delegate.getValue((Object)this, $$delegatedProperties[2]);
    }

    @NotNull
    public Void run() {
        return (Void)BuildersKt.runBlocking$default(null, (Function2)new Function2<CoroutineScope, Continuation<?>, Object>(this, null){
            Object L$0;
            Object L$1;
            Object L$2;
            int label;
            final /* synthetic */ CapigJobs this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var15_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        jobOptionsMap = CapigJobs.access$getJobOptions(this.this$0).toEnvMap();
                        CapigJobs.access$getFactory$p(this.this$0).getLogger("ROOT").setLevel(Level.toLevel((String)((String)jobOptionsMap.get("JOB_LOG_LEVEL")), (Level)Level.INFO));
                        startupMetadata = CapigJobs.access$getStartupOptions(this.this$0).toStartupMetadata();
                        jdbcMetadata = CapigJobs.access$getJdbcOptions(this.this$0).toJdbcMetadata();
                        startupModule = new StartupSupportModule(startupMetadata, jdbcMetadata, null, 4, null);
                        startupComponent = DaggerStartupComponent.builder().supportModule(startupModule).build();
                        this.L$0 = jobOptionsMap;
                        this.L$1 = startupMetadata;
                        this.L$2 = startupComponent;
                        this.label = 1;
                        v0 = startupComponent.startupEnvironment().mergeEnv("capig_env", MapsKt.emptyMap(), (Continuation)this);
                        if (v0 == var15_2) {
                            return var15_2;
                        }
                        ** GOTO lbl25
                    }
                    case 1: {
                        startupComponent = (StartupComponent)this.L$2;
                        startupMetadata = (StartupMetadata)this.L$1;
                        jobOptionsMap = (Map)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl25:
                        // 2 sources

                        mergedEnv = (Map)v0;
                        clusterMetadata = CliktClusterMetadataKt.toClusterMetadata((Map)mergedEnv, (StartupMetadata)startupMetadata, (String)"2.4.0", (String)"D89945490");
                        meterConfig = CliktMeterConfigKt.toMeterMetadata((Map)mergedEnv, (StartupMetadata)startupMetadata, (String)"capig");
                        jobMetadata = CliktJobOptionsKt.toJobMetadata((Map)jobOptionsMap);
                        CapigJobs.access$getLogger$cp().info((Function0)new Function0<Object>(clusterMetadata){
                            final /* synthetic */ ClusterMetadata $clusterMetadata;
                            {
                                this.$clusterMetadata = $clusterMetadata;
                                super(0);
                            }

                            public final Object invoke() {
                                return "Cluster config is " + this.$clusterMetadata;
                            }
                        });
                        cloudbridgeAppSupportModule = new CloudbridgeAppSupportModule(startupComponent, clusterMetadata, jobMetadata, meterConfig);
                        component = DaggerCapigJobsComponent.builder().cloudbridgeAppSupportModule(cloudbridgeAppSupportModule).metricsAggregatorsModule(new MetricsAggregatorsModule(meterConfig)).build();
                        CapigJobs.access$getLogger$cp().info((Function0)new Function0<Object>(component){
                            final /* synthetic */ CapigJobsComponent $component;
                            {
                                this.$component = $component;
                                super(0);
                            }

                            public final Object invoke() {
                                return "Component created " + this.$component;
                            }
                        });
                        jobDurationMaxMinutes = Long.parseLong(jobOptionsMap.getOrDefault("JOB_DURATION_MAX_MINUTES", "60"));
                        component.jobExecutionService().executeJob((String)jobOptionsMap.get("JOB_NAME"), jobDurationMaxMinutes, jobOptionsMap.getOrDefault("JOB_PARAMS_JSON_STRING", ""));
                        CapigJobs.access$getLogger$cp().info((Function0)run.3.INSTANCE);
                        System.exit(0);
                        throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(CoroutineScope p1, Continuation<?> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }, (int)1, null);
    }

    public static final /* synthetic */ CliktJobOptions access$getJobOptions(CapigJobs $this) {
        return $this.getJobOptions();
    }

    public static final /* synthetic */ LoggerContext access$getFactory$p(CapigJobs $this) {
        return $this.factory;
    }

    public static final /* synthetic */ CliktStartupOptions access$getStartupOptions(CapigJobs $this) {
        return $this.getStartupOptions();
    }

    public static final /* synthetic */ CliktJdbcOptions access$getJdbcOptions(CapigJobs $this) {
        return $this.getJdbcOptions();
    }

    public static final /* synthetic */ KLogger access$getLogger$cp() {
        return logger;
    }

    static {
        KProperty[] kPropertyArray = new KProperty[]{Reflection.property1((PropertyReference1)((PropertyReference1)new PropertyReference1Impl(CapigJobs.class, "startupOptions", "getStartupOptions()Lcom/facebook/business/cloudbridge/commons/config/CliktStartupOptions;", 0))), Reflection.property1((PropertyReference1)((PropertyReference1)new PropertyReference1Impl(CapigJobs.class, "jdbcOptions", "getJdbcOptions()Lcom/facebook/business/cloudbridge/commons/config/CliktJdbcOptions;", 0))), Reflection.property1((PropertyReference1)((PropertyReference1)new PropertyReference1Impl(CapigJobs.class, "jobOptions", "getJobOptions()Lcom/facebook/business/cloudbridge/commons/config/CliktJobOptions;", 0)))};
        $$delegatedProperties = kPropertyArray;
        Companion = new Companion(null);
        logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b"}, d2={"Lcom/facebook/business/cloudbridge/capig/jobs/CapigJobs$Companion;", "", "()V", "CLUSTER_DATA_KEY", "", "JOB_DEFAULT_DURATION_MAX_MINUTES", "logger", "Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-app.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

