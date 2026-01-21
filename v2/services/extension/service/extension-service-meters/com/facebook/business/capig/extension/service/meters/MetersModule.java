/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.extension.service.meters.Meters
 *  dagger.Module
 *  dagger.Provides
 *  io.micrometer.core.instrument.MeterRegistry
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.capig.extension.service.meters;

import com.facebook.business.capig.extension.service.meters.Meters;
import com.facebook.business.capig.extension.service.meters.MetersImpl;
import dagger.Module;
import dagger.Provides;
import io.micrometer.core.instrument.MeterRegistry;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Module
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/capig/extension/service/meters/MetersModule;", "", "()V", "provideMeters", "Lcom/facebook/business/capig/extension/service/meters/Meters;", "meterRegistry", "Lio/micrometer/core/instrument/MeterRegistry;", "signals.cloudbridge.v2.services.extension.service.extension-service-meters.jar-java17"})
public final class MetersModule {
    @Provides
    @NotNull
    public final Meters provideMeters(@NotNull MeterRegistry meterRegistry) {
        Intrinsics.checkNotNullParameter((Object)meterRegistry, (String)"meterRegistry");
        return new MetersImpl(meterRegistry);
    }
}

