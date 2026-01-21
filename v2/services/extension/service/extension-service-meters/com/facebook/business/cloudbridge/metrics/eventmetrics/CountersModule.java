/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.metrics.eventmetrics.Counters
 *  dagger.Module
 *  dagger.Provides
 *  javax.inject.Provider
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.metrics.eventmetrics;

import com.facebook.business.capig.extension.service.meters.MetersModule;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.metrics.eventmetrics.Counters;
import com.facebook.business.cloudbridge.metrics.eventmetrics.CountersModule;
import com.facebook.business.cloudbridge.metrics.eventmetrics.InMemoryCounters;
import com.facebook.business.cloudbridge.metrics.eventmetrics.LiteInMemoryCounters;
import dagger.Module;
import dagger.Provides;
import javax.inject.Provider;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;

@Module(includes={MetersModule.class})
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0005\u00a2\u0006\u0002\u0010\u0002J,\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\u0006\u0010\n\u001a\u00020\u000bH\u0007\u00a8\u0006\r"}, d2={"Lcom/facebook/business/cloudbridge/metrics/eventmetrics/CountersModule;", "", "()V", "provideCounters", "Lcom/facebook/business/cloudbridge/metrics/eventmetrics/Counters;", "liteProvider", "Ljavax/inject/Provider;", "Lcom/facebook/business/cloudbridge/metrics/eventmetrics/LiteInMemoryCounters;", "inMemoryProvider", "Lcom/facebook/business/cloudbridge/metrics/eventmetrics/InMemoryCounters;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "Companion", "signals.cloudbridge.v2.services.extension.service.extension-service-meters.jar-java17"})
public final class CountersModule {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Provides
    @Singleton
    @NotNull
    public final Counters provideCounters(@NotNull Provider<LiteInMemoryCounters> liteProvider, @NotNull Provider<InMemoryCounters> inMemoryProvider, @NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter(liteProvider, (String)"liteProvider");
        Intrinsics.checkNotNullParameter(inMemoryProvider, (String)"inMemoryProvider");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        if (clusterMetadata.getLiteMetricsEnabled()) {
            logger.info((Function0)provideCounters.1.INSTANCE);
            Object object = liteProvider.get();
            Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
            return (Counters)object;
        }
        logger.info((Function0)provideCounters.2.INSTANCE);
        Object object = inMemoryProvider.get();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (Counters)object;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/metrics/eventmetrics/CountersModule$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.services.extension.service.extension-service-meters.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

