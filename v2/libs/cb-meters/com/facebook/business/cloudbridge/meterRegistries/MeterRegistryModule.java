/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.extension.service.meters.MetersModule
 *  com.facebook.business.cloudbridge.infra.core.MeterConfig
 *  com.facebook.business.cloudbridge.meters.MeterOptionsProvider
 *  dagger.Module
 *  dagger.Provides
 *  io.micrometer.core.instrument.MeterRegistry
 *  io.vertx.micrometer.MicrometerMetricsOptions
 *  io.vertx.micrometer.backends.BackendRegistries
 *  io.vertx.micrometer.backends.BackendRegistry
 *  javax.inject.Singleton
 *  kotlin.Lazy
 *  kotlin.LazyKt
 *  kotlin.Metadata
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.meterRegistries;

import com.facebook.business.capig.extension.service.meters.MetersModule;
import com.facebook.business.cloudbridge.infra.core.MeterConfig;
import com.facebook.business.cloudbridge.meters.MeterModule;
import com.facebook.business.cloudbridge.meters.MeterOptionsProvider;
import dagger.Module;
import dagger.Provides;
import io.micrometer.core.instrument.MeterRegistry;
import io.vertx.micrometer.MicrometerMetricsOptions;
import io.vertx.micrometer.backends.BackendRegistries;
import io.vertx.micrometer.backends.BackendRegistry;
import javax.inject.Singleton;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Module(includes={MetersModule.class, MeterModule.class})
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007\u00a8\u0006\u000b\u00b2\u0006\n\u0010\f\u001a\u00020\nX\u008a\u0084\u0002"}, d2={"Lcom/facebook/business/cloudbridge/meterRegistries/MeterRegistryModule;", "", "()V", "backendRegistry", "Lio/vertx/micrometer/backends/BackendRegistry;", "meterOptionsProvider", "Lcom/facebook/business/cloudbridge/meters/MeterOptionsProvider;", "meterConfig", "Lcom/facebook/business/cloudbridge/infra/core/MeterConfig;", "provideMeterRegistry", "Lio/micrometer/core/instrument/MeterRegistry;", "signals.cloudbridge.v2.libs.cb-meters.jar-java17", "registry"})
public final class MeterRegistryModule {
    @Provides
    @Singleton
    @NotNull
    public final MeterRegistry provideMeterRegistry(@NotNull MeterOptionsProvider meterOptionsProvider, @NotNull MeterConfig meterConfig) {
        Intrinsics.checkNotNullParameter((Object)meterOptionsProvider, (String)"meterOptionsProvider");
        Intrinsics.checkNotNullParameter((Object)meterConfig, (String)"meterConfig");
        Lazy registry$delegate = LazyKt.lazy((Function0)((Function0)new Function0<MeterRegistry>(this, meterOptionsProvider, meterConfig){
            final /* synthetic */ MeterRegistryModule this$0;
            final /* synthetic */ MeterOptionsProvider $meterOptionsProvider;
            final /* synthetic */ MeterConfig $meterConfig;
            {
                this.this$0 = $receiver;
                this.$meterOptionsProvider = $meterOptionsProvider;
                this.$meterConfig = $meterConfig;
                super(0);
            }

            public final MeterRegistry invoke() {
                MeterRegistry meterRegistry = BackendRegistries.getDefaultNow();
                if (meterRegistry == null) {
                    meterRegistry = MeterRegistryModule.access$backendRegistry(this.this$0, this.$meterOptionsProvider, this.$meterConfig).getMeterRegistry();
                }
                return meterRegistry;
            }
        }));
        return MeterRegistryModule.provideMeterRegistry$lambda$0((Lazy<? extends MeterRegistry>)registry$delegate);
    }

    private final BackendRegistry backendRegistry(MeterOptionsProvider meterOptionsProvider, MeterConfig meterConfig) {
        MicrometerMetricsOptions option = meterOptionsProvider.getMeterMetricsOptions(meterConfig);
        MeterRegistry micrometerRegistry = BackendRegistries.getNow((String)option.getRegistryName());
        BackendRegistry backendRegistry = BackendRegistries.setupBackend((MicrometerMetricsOptions)option, (MeterRegistry)micrometerRegistry);
        Intrinsics.checkNotNullExpressionValue((Object)backendRegistry, (String)"setupBackend(...)");
        return backendRegistry;
    }

    private static final MeterRegistry provideMeterRegistry$lambda$0(Lazy<? extends MeterRegistry> $registry$delegate) {
        Lazy<? extends MeterRegistry> lazy = $registry$delegate;
        Object object = lazy.getValue();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"getValue(...)");
        return (MeterRegistry)object;
    }

    public static final /* synthetic */ BackendRegistry access$backendRegistry(MeterRegistryModule $this, MeterOptionsProvider meterOptionsProvider, MeterConfig meterConfig) {
        return $this.backendRegistry(meterOptionsProvider, meterConfig);
    }
}

