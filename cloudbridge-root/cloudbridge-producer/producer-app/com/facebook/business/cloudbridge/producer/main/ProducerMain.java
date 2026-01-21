/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.config.CliktClusterMetadata
 *  com.facebook.business.cloudbridge.commons.config.CliktClusterMetadataKt
 *  com.facebook.business.cloudbridge.commons.config.CliktJdbcOptions
 *  com.facebook.business.cloudbridge.commons.config.CliktJobOptionsKt
 *  com.facebook.business.cloudbridge.commons.config.CliktMeterConfig
 *  com.facebook.business.cloudbridge.commons.config.CliktMeterConfigKt
 *  com.facebook.business.cloudbridge.commons.config.CliktStartupOptions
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
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.PropertyReference1
 *  kotlin.jvm.internal.PropertyReference1Impl
 *  kotlin.jvm.internal.Reflection
 *  kotlin.properties.ReadOnlyProperty
 *  kotlin.reflect.KProperty
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.producer.main;

import com.facebook.business.cloudbridge.commons.config.CliktClusterMetadata;
import com.facebook.business.cloudbridge.commons.config.CliktClusterMetadataKt;
import com.facebook.business.cloudbridge.commons.config.CliktJdbcOptions;
import com.facebook.business.cloudbridge.commons.config.CliktJobOptionsKt;
import com.facebook.business.cloudbridge.commons.config.CliktMeterConfig;
import com.facebook.business.cloudbridge.commons.config.CliktMeterConfigKt;
import com.facebook.business.cloudbridge.commons.config.CliktStartupOptions;
import com.facebook.business.cloudbridge.infra.core.StartupMetadata;
import com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregatorsModule;
import com.facebook.business.cloudbridge.producer.main.DaggerProducerComponent;
import com.facebook.business.cloudbridge.producer.main.ProducerComponent;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0018\u001a\u00020\u0019H\u0016R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\b\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0017\u0010\b\u001a\u0004\b\u0015\u0010\u0016\u00a8\u0006\u001b"}, d2={"Lcom/facebook/business/cloudbridge/producer/main/ProducerMain;", "Lcom/github/ajalt/clikt/core/CliktCommand;", "()V", "clusterOptions", "Lcom/facebook/business/cloudbridge/commons/config/CliktClusterMetadata;", "getClusterOptions", "()Lcom/facebook/business/cloudbridge/commons/config/CliktClusterMetadata;", "clusterOptions$delegate", "Lkotlin/properties/ReadOnlyProperty;", "jdbcOptions", "Lcom/facebook/business/cloudbridge/commons/config/CliktJdbcOptions;", "getJdbcOptions", "()Lcom/facebook/business/cloudbridge/commons/config/CliktJdbcOptions;", "jdbcOptions$delegate", "meterOptions", "Lcom/facebook/business/cloudbridge/commons/config/CliktMeterConfig;", "getMeterOptions", "()Lcom/facebook/business/cloudbridge/commons/config/CliktMeterConfig;", "meterOptions$delegate", "startupOptions", "Lcom/facebook/business/cloudbridge/commons/config/CliktStartupOptions;", "getStartupOptions", "()Lcom/facebook/business/cloudbridge/commons/config/CliktStartupOptions;", "startupOptions$delegate", "run", "", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-producer.producer-app.jar-java17"})
public final class ProducerMain
extends CliktCommand {
    @NotNull
    public static final Companion Companion;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private final ReadOnlyProperty clusterOptions$delegate = ParameterGroupKt.provideDelegate((OptionGroup)((OptionGroup)new CliktClusterMetadata()), (CliktCommand)this, $$delegatedProperties[0]);
    @NotNull
    private final ReadOnlyProperty startupOptions$delegate = ParameterGroupKt.provideDelegate((OptionGroup)((OptionGroup)new CliktStartupOptions()), (CliktCommand)this, $$delegatedProperties[1]);
    @NotNull
    private final ReadOnlyProperty jdbcOptions$delegate = ParameterGroupKt.provideDelegate((OptionGroup)((OptionGroup)new CliktJdbcOptions()), (CliktCommand)this, $$delegatedProperties[2]);
    @NotNull
    private final ReadOnlyProperty meterOptions$delegate = ParameterGroupKt.provideDelegate((OptionGroup)((OptionGroup)new CliktMeterConfig()), (CliktCommand)this, $$delegatedProperties[3]);
    @NotNull
    private static final String CLUSTER_DATA_KEY = "producer_env";

    public ProducerMain() {
        super(null, null, null, false, false, null, null, false, false, 511, null);
    }

    private final CliktClusterMetadata getClusterOptions() {
        return (CliktClusterMetadata)this.clusterOptions$delegate.getValue((Object)this, $$delegatedProperties[0]);
    }

    private final CliktStartupOptions getStartupOptions() {
        return (CliktStartupOptions)this.startupOptions$delegate.getValue((Object)this, $$delegatedProperties[1]);
    }

    private final CliktJdbcOptions getJdbcOptions() {
        return (CliktJdbcOptions)this.jdbcOptions$delegate.getValue((Object)this, $$delegatedProperties[2]);
    }

    private final CliktMeterConfig getMeterOptions() {
        return (CliktMeterConfig)this.meterOptions$delegate.getValue((Object)this, $$delegatedProperties[3]);
    }

    public void run() {
        BuildersKt.runBlocking$default(null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
            Object L$0;
            Object L$1;
            int label;
            final /* synthetic */ ProducerMain this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var13_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        startupMetadata = ProducerMain.access$getStartupOptions(this.this$0).toStartupMetadata();
                        jdbcMetadata = ProducerMain.access$getJdbcOptions(this.this$0).toJdbcMetadata();
                        startupModule = new StartupSupportModule(startupMetadata, jdbcMetadata, null, 4, null);
                        startupComponent = DaggerStartupComponent.builder().supportModule(startupModule).build();
                        incomingEnv = MapsKt.plus((Map)ProducerMain.access$getClusterOptions(this.this$0).toEnvMap(), (Map)ProducerMain.access$getMeterOptions(this.this$0).toEnvMap());
                        this.L$0 = startupMetadata;
                        this.L$1 = startupComponent;
                        this.label = 1;
                        v0 = startupComponent.startupEnvironment().mergeEnv("producer_env", incomingEnv, (Continuation)this);
                        if (v0 == var13_2) {
                            return var13_2;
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
                        clusterMetadata = CliktClusterMetadataKt.toClusterMetadata((Map)mergedEnv, (StartupMetadata)startupMetadata, (String)"2.4.0", (String)"D89945490");
                        meterConfig = CliktMeterConfigKt.toMeterMetadata((Map)mergedEnv, (StartupMetadata)startupMetadata, (String)"producer");
                        jobMetadata = CliktJobOptionsKt.toJobMetadata((Map)mergedEnv);
                        appSupport = new CloudbridgeAppSupportModule(startupComponent, clusterMetadata, jobMetadata, meterConfig);
                        component = ((ProducerComponent.Builder)DaggerProducerComponent.builder().cloudbridgeAppSupportModule(appSupport)).metricsAggregatorsModule(new MetricsAggregatorsModule(meterConfig)).build();
                        this.L$0 = null;
                        this.L$1 = null;
                        this.label = 2;
                        v1 = component.application().runApp((Continuation)this);
                        if (v1 == var13_2) {
                            return var13_2;
                        }
                        ** GOTO lbl38
                    }
                    case 2: {
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = $result;
lbl38:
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

    public static final /* synthetic */ CliktStartupOptions access$getStartupOptions(ProducerMain $this) {
        return $this.getStartupOptions();
    }

    public static final /* synthetic */ CliktJdbcOptions access$getJdbcOptions(ProducerMain $this) {
        return $this.getJdbcOptions();
    }

    public static final /* synthetic */ CliktClusterMetadata access$getClusterOptions(ProducerMain $this) {
        return $this.getClusterOptions();
    }

    public static final /* synthetic */ CliktMeterConfig access$getMeterOptions(ProducerMain $this) {
        return $this.getMeterOptions();
    }

    static {
        KProperty[] kPropertyArray = new KProperty[]{Reflection.property1((PropertyReference1)((PropertyReference1)new PropertyReference1Impl(ProducerMain.class, "clusterOptions", "getClusterOptions()Lcom/facebook/business/cloudbridge/commons/config/CliktClusterMetadata;", 0))), Reflection.property1((PropertyReference1)((PropertyReference1)new PropertyReference1Impl(ProducerMain.class, "startupOptions", "getStartupOptions()Lcom/facebook/business/cloudbridge/commons/config/CliktStartupOptions;", 0))), Reflection.property1((PropertyReference1)((PropertyReference1)new PropertyReference1Impl(ProducerMain.class, "jdbcOptions", "getJdbcOptions()Lcom/facebook/business/cloudbridge/commons/config/CliktJdbcOptions;", 0))), Reflection.property1((PropertyReference1)((PropertyReference1)new PropertyReference1Impl(ProducerMain.class, "meterOptions", "getMeterOptions()Lcom/facebook/business/cloudbridge/commons/config/CliktMeterConfig;", 0)))};
        $$delegatedProperties = kPropertyArray;
        Companion = new Companion(null);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/producer/main/ProducerMain$Companion;", "", "()V", "CLUSTER_DATA_KEY", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-producer.producer-app.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

