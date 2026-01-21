/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.config.CliktClusterMetadata
 *  com.facebook.business.cloudbridge.commons.config.CliktClusterMetadataKt
 *  com.facebook.business.cloudbridge.commons.config.CliktJdbcOptions
 *  com.facebook.business.cloudbridge.commons.config.CliktJobOptions
 *  com.facebook.business.cloudbridge.commons.config.CliktJobOptionsKt
 *  com.facebook.business.cloudbridge.commons.config.CliktMeterConfig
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
 *  com.meta.business.cloudbridge.util.CronJobHashedHourProvider
 *  io.vertx.core.DeploymentOptions
 *  io.vertx.core.ThreadingModel
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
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
 */
package com.facebook.business.cloudbridge.capig.main;

import com.facebook.business.cloudbridge.capig.main.CapigComponent;
import com.facebook.business.cloudbridge.capig.main.CapigMain;
import com.facebook.business.cloudbridge.capig.main.CapigMetadata;
import com.facebook.business.cloudbridge.capig.main.CapigSchedulerTaskInitializer;
import com.facebook.business.cloudbridge.capig.main.CliktCapigOptions;
import com.facebook.business.cloudbridge.capig.main.CliktCapigOptionsKt;
import com.facebook.business.cloudbridge.capig.main.DaggerCapigComponent;
import com.facebook.business.cloudbridge.commons.config.CliktClusterMetadata;
import com.facebook.business.cloudbridge.commons.config.CliktClusterMetadataKt;
import com.facebook.business.cloudbridge.commons.config.CliktJdbcOptions;
import com.facebook.business.cloudbridge.commons.config.CliktJobOptions;
import com.facebook.business.cloudbridge.commons.config.CliktJobOptionsKt;
import com.facebook.business.cloudbridge.commons.config.CliktMeterConfig;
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
import com.meta.business.cloudbridge.util.CronJobHashedHourProvider;
import io.vertx.core.DeploymentOptions;
import io.vertx.core.ThreadingModel;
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

@CoverageIgnore(reason="This class is entry point to app and can be tested with integration tests")
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 $2\u00020\u0001:\u0001$B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\"\u001a\u00020#H\u0016R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\b\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0017\u0010\b\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u0018\u001a\u00020\u00198BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001c\u0010\b\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010\u001d\u001a\u00020\u001e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b!\u0010\b\u001a\u0004\b\u001f\u0010 \u00a8\u0006%"}, d2={"Lcom/facebook/business/cloudbridge/capig/main/CapigMain;", "Lcom/github/ajalt/clikt/core/CliktCommand;", "()V", "capigOptions", "Lcom/facebook/business/cloudbridge/capig/main/CliktCapigOptions;", "getCapigOptions", "()Lcom/facebook/business/cloudbridge/capig/main/CliktCapigOptions;", "capigOptions$delegate", "Lkotlin/properties/ReadOnlyProperty;", "clusterOptions", "Lcom/facebook/business/cloudbridge/commons/config/CliktClusterMetadata;", "getClusterOptions", "()Lcom/facebook/business/cloudbridge/commons/config/CliktClusterMetadata;", "clusterOptions$delegate", "jdbcOptions", "Lcom/facebook/business/cloudbridge/commons/config/CliktJdbcOptions;", "getJdbcOptions", "()Lcom/facebook/business/cloudbridge/commons/config/CliktJdbcOptions;", "jdbcOptions$delegate", "jobOptions", "Lcom/facebook/business/cloudbridge/commons/config/CliktJobOptions;", "getJobOptions", "()Lcom/facebook/business/cloudbridge/commons/config/CliktJobOptions;", "jobOptions$delegate", "meterOptions", "Lcom/facebook/business/cloudbridge/commons/config/CliktMeterConfig;", "getMeterOptions", "()Lcom/facebook/business/cloudbridge/commons/config/CliktMeterConfig;", "meterOptions$delegate", "startupOptions", "Lcom/facebook/business/cloudbridge/commons/config/CliktStartupOptions;", "getStartupOptions", "()Lcom/facebook/business/cloudbridge/commons/config/CliktStartupOptions;", "startupOptions$delegate", "run", "", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-app.jar-java17"})
public final class CapigMain
extends CliktCommand {
    @NotNull
    public static final Companion Companion;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private final ReadOnlyProperty clusterOptions$delegate = ParameterGroupKt.provideDelegate((OptionGroup)((OptionGroup)new CliktClusterMetadata()), (CliktCommand)this, $$delegatedProperties[0]);
    @NotNull
    private final ReadOnlyProperty capigOptions$delegate = ParameterGroupKt.provideDelegate((OptionGroup)new CliktCapigOptions(), (CliktCommand)this, $$delegatedProperties[1]);
    @NotNull
    private final ReadOnlyProperty startupOptions$delegate = ParameterGroupKt.provideDelegate((OptionGroup)((OptionGroup)new CliktStartupOptions()), (CliktCommand)this, $$delegatedProperties[2]);
    @NotNull
    private final ReadOnlyProperty jdbcOptions$delegate = ParameterGroupKt.provideDelegate((OptionGroup)((OptionGroup)new CliktJdbcOptions()), (CliktCommand)this, $$delegatedProperties[3]);
    @NotNull
    private final ReadOnlyProperty meterOptions$delegate = ParameterGroupKt.provideDelegate((OptionGroup)((OptionGroup)new CliktMeterConfig()), (CliktCommand)this, $$delegatedProperties[4]);
    @NotNull
    private final ReadOnlyProperty jobOptions$delegate = ParameterGroupKt.provideDelegate((OptionGroup)((OptionGroup)new CliktJobOptions()), (CliktCommand)this, $$delegatedProperties[5]);
    @NotNull
    private static final String CLUSTER_DATA_KEY = "capig_env";
    @NotNull
    private static final KLogger logger;

    public CapigMain() {
        super(null, null, null, false, false, null, null, false, false, 511, null);
    }

    private final CliktClusterMetadata getClusterOptions() {
        return (CliktClusterMetadata)this.clusterOptions$delegate.getValue((Object)this, $$delegatedProperties[0]);
    }

    private final CliktCapigOptions getCapigOptions() {
        return (CliktCapigOptions)((Object)this.capigOptions$delegate.getValue((Object)this, $$delegatedProperties[1]));
    }

    private final CliktStartupOptions getStartupOptions() {
        return (CliktStartupOptions)this.startupOptions$delegate.getValue((Object)this, $$delegatedProperties[2]);
    }

    private final CliktJdbcOptions getJdbcOptions() {
        return (CliktJdbcOptions)this.jdbcOptions$delegate.getValue((Object)this, $$delegatedProperties[3]);
    }

    private final CliktMeterConfig getMeterOptions() {
        return (CliktMeterConfig)this.meterOptions$delegate.getValue((Object)this, $$delegatedProperties[4]);
    }

    private final CliktJobOptions getJobOptions() {
        return (CliktJobOptions)this.jobOptions$delegate.getValue((Object)this, $$delegatedProperties[5]);
    }

    public void run() {
        BuildersKt.runBlocking$default(null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
            Object L$0;
            Object L$1;
            int label;
            final /* synthetic */ CapigMain this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var20_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        startupMetadata = CapigMain.access$getStartupOptions(this.this$0).toStartupMetadata();
                        jdbcMetadata = CapigMain.access$getJdbcOptions(this.this$0).toJdbcMetadata();
                        startupModule = new StartupSupportModule(startupMetadata, jdbcMetadata, null, 4, null);
                        startupComponent = DaggerStartupComponent.builder().supportModule(startupModule).build();
                        incomingEnv = MapsKt.plus((Map)MapsKt.plus((Map)MapsKt.plus(CapigMain.access$getCapigOptions(this.this$0).toEnvMap(), (Map)CapigMain.access$getClusterOptions(this.this$0).toEnvMap()), (Map)CapigMain.access$getMeterOptions(this.this$0).toEnvMap()), (Map)CapigMain.access$getJobOptions(this.this$0).toEnvMap());
                        this.L$0 = startupMetadata;
                        this.L$1 = startupComponent;
                        this.label = 1;
                        v0 = startupComponent.startupEnvironment().mergeEnv("capig_env", incomingEnv, (Continuation)this);
                        if (v0 == var20_2) {
                            return var20_2;
                        }
                        ** GOTO lbl22
                    }
                    case 1: {
                        startupComponent = (StartupComponent)this.L$1;
                        startupMetadata = (StartupMetadata)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl22:
                        // 2 sources

                        mergedEnv = (Map)v0;
                        capigMetadata = CliktCapigOptionsKt.toCapigMetadata(mergedEnv);
                        clusterMetadata = CliktClusterMetadataKt.toClusterMetadata((Map)mergedEnv, (StartupMetadata)startupMetadata, (String)"2.4.0", (String)"D89945490");
                        serviceName = clusterMetadata.isQueueConsumer() != false ? "consumer" : "capig";
                        meterConfig = CliktMeterConfigKt.toMeterMetadata((Map)mergedEnv, (StartupMetadata)startupMetadata, (String)serviceName);
                        jobMetadata = CliktJobOptionsKt.toJobMetadata((Map)mergedEnv);
                        CapigMain.access$getLogger$cp().info((Function0)new Function0<Object>(capigMetadata){
                            final /* synthetic */ CapigMetadata $capigMetadata;
                            {
                                this.$capigMetadata = $capigMetadata;
                                super(0);
                            }

                            public final Object invoke() {
                                return "Capig config is " + this.$capigMetadata;
                            }
                        });
                        CapigMain.access$getLogger$cp().info((Function0)new Function0<Object>(clusterMetadata){
                            final /* synthetic */ ClusterMetadata $clusterMetadata;
                            {
                                this.$clusterMetadata = $clusterMetadata;
                                super(0);
                            }

                            public final Object invoke() {
                                return "Cluster config is " + this.$clusterMetadata;
                            }
                        });
                        cronJobHashedHourProvider = new CronJobHashedHourProvider(clusterMetadata);
                        appSupport = new CloudbridgeAppSupportModule(startupComponent, clusterMetadata, jobMetadata, meterConfig);
                        var17_17 = var16_16 = new DeploymentOptions();
                        var19_18 = ((CapigComponent.Builder)DaggerCapigComponent.builder().cloudbridgeAppSupportModule(appSupport)).metricsAggregatorsModule(new MetricsAggregatorsModule(meterConfig)).httpHost(capigMetadata.getHost()).httpPort(capigMetadata.getPort()).appSecret(capigMetadata.getAppSecret()).schedulerTasks(new CapigSchedulerTaskInitializer(cronJobHashedHourProvider).getSchedulerTask());
                        $i$a$-apply-CapigMain$run$1$component$1 = false;
                        $this$invokeSuspend_u24lambda_u240.setThreadingModel(ThreadingModel.WORKER);
                        $this$invokeSuspend_u24lambda_u240.setInstances(capigMetadata.getPipelineWorkerPoolSize());
                        $this$invokeSuspend_u24lambda_u240.setWorkerPoolSize(capigMetadata.getPipelineWorkerPoolSize());
                        $this$invokeSuspend_u24lambda_u240.setWorkerPoolName("pipeline_workers");
                        component = var19_18.pipelineDeploymentOptions(var16_16).graphAPIURL("https://graph.facebook.com/").capiBasePublisherPath("https://graph.facebook.com/").capiBasePublisherPathSslEnabled(true).build();
                        this.L$0 = component;
                        this.L$1 = null;
                        this.label = 2;
                        v1 = component.bootstrapService().run((Continuation<? super Unit>)((Continuation)this));
                        if (v1 == var20_2) {
                            return var20_2;
                        }
                        ** GOTO lbl56
                    }
                    case 2: {
                        component = (CapigComponent)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = $result;
lbl56:
                        // 2 sources

                        this.L$0 = null;
                        this.label = 3;
                        v2 = component.application().runApp((Continuation)this);
                        if (v2 == var20_2) {
                            return var20_2;
                        }
                        ** GOTO lbl65
                    }
                    case 3: {
                        ResultKt.throwOnFailure((Object)$result);
                        v2 = $result;
lbl65:
                        // 2 sources

                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)1, null);
    }

    public static final /* synthetic */ CliktStartupOptions access$getStartupOptions(CapigMain $this) {
        return $this.getStartupOptions();
    }

    public static final /* synthetic */ CliktJdbcOptions access$getJdbcOptions(CapigMain $this) {
        return $this.getJdbcOptions();
    }

    public static final /* synthetic */ CliktCapigOptions access$getCapigOptions(CapigMain $this) {
        return $this.getCapigOptions();
    }

    public static final /* synthetic */ CliktClusterMetadata access$getClusterOptions(CapigMain $this) {
        return $this.getClusterOptions();
    }

    public static final /* synthetic */ CliktMeterConfig access$getMeterOptions(CapigMain $this) {
        return $this.getMeterOptions();
    }

    public static final /* synthetic */ CliktJobOptions access$getJobOptions(CapigMain $this) {
        return $this.getJobOptions();
    }

    public static final /* synthetic */ KLogger access$getLogger$cp() {
        return logger;
    }

    static {
        KProperty[] kPropertyArray = new KProperty[]{Reflection.property1((PropertyReference1)((PropertyReference1)new PropertyReference1Impl(CapigMain.class, "clusterOptions", "getClusterOptions()Lcom/facebook/business/cloudbridge/commons/config/CliktClusterMetadata;", 0))), Reflection.property1((PropertyReference1)((PropertyReference1)new PropertyReference1Impl(CapigMain.class, "capigOptions", "getCapigOptions()Lcom/facebook/business/cloudbridge/capig/main/CliktCapigOptions;", 0))), Reflection.property1((PropertyReference1)((PropertyReference1)new PropertyReference1Impl(CapigMain.class, "startupOptions", "getStartupOptions()Lcom/facebook/business/cloudbridge/commons/config/CliktStartupOptions;", 0))), Reflection.property1((PropertyReference1)((PropertyReference1)new PropertyReference1Impl(CapigMain.class, "jdbcOptions", "getJdbcOptions()Lcom/facebook/business/cloudbridge/commons/config/CliktJdbcOptions;", 0))), Reflection.property1((PropertyReference1)((PropertyReference1)new PropertyReference1Impl(CapigMain.class, "meterOptions", "getMeterOptions()Lcom/facebook/business/cloudbridge/commons/config/CliktMeterConfig;", 0))), Reflection.property1((PropertyReference1)((PropertyReference1)new PropertyReference1Impl(CapigMain.class, "jobOptions", "getJobOptions()Lcom/facebook/business/cloudbridge/commons/config/CliktJobOptions;", 0)))};
        $$delegatedProperties = kPropertyArray;
        Companion = new Companion(null);
        logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/capig/main/CapigMain$Companion;", "", "()V", "CLUSTER_DATA_KEY", "", "logger", "Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-app.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

