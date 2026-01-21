/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.eventMetrics.EventMetricsCollectionService
 *  com.facebook.business.cloudbridge.eventMetrics.EventMetricsService
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ClusterType
 *  dagger.Module
 *  dagger.Provides
 *  javax.inject.Provider
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.eventMetrics;

import com.facebook.business.cloudbridge.eventMetrics.EventMetricsCollectionService;
import com.facebook.business.cloudbridge.eventMetrics.EventMetricsService;
import com.facebook.business.cloudbridge.eventMetrics.EventMetricsServiceImpl;
import com.facebook.business.cloudbridge.eventMetrics.eventMetricsCollection.GkeEventMetricsCollectionService;
import com.facebook.business.cloudbridge.eventMetrics.eventMetricsCollection.NoopEventMetricsCollectionService;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.ClusterType;
import dagger.Module;
import dagger.Provides;
import javax.inject.Provider;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Module
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J,\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007\u00a8\u0006\u0010"}, d2={"Lcom/facebook/business/cloudbridge/eventMetrics/EventMetricsServiceModule;", "", "()V", "provideEventMetricsCollectionService", "Lcom/facebook/business/cloudbridge/eventMetrics/EventMetricsCollectionService;", "gkeMetricsCollection", "Ljavax/inject/Provider;", "Lcom/facebook/business/cloudbridge/eventMetrics/eventMetricsCollection/GkeEventMetricsCollectionService;", "noopMetricsCollection", "Lcom/facebook/business/cloudbridge/eventMetrics/eventMetricsCollection/NoopEventMetricsCollectionService;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "provideEventMetricsService", "Lcom/facebook/business/cloudbridge/eventMetrics/EventMetricsService;", "eventMetricsServiceImpl", "Lcom/facebook/business/cloudbridge/eventMetrics/EventMetricsServiceImpl;", "signals.cloudbridge.v2.libs.cb-event-metrics.jar-java17"})
public final class EventMetricsServiceModule {
    @Provides
    @Singleton
    @NotNull
    public final EventMetricsService provideEventMetricsService(@NotNull EventMetricsServiceImpl eventMetricsServiceImpl) {
        Intrinsics.checkNotNullParameter((Object)eventMetricsServiceImpl, (String)"eventMetricsServiceImpl");
        return eventMetricsServiceImpl;
    }

    @Provides
    @Singleton
    @NotNull
    public final EventMetricsCollectionService provideEventMetricsCollectionService(@NotNull Provider<GkeEventMetricsCollectionService> gkeMetricsCollection, @NotNull Provider<NoopEventMetricsCollectionService> noopMetricsCollection, @NotNull ClusterMetadata clusterMetadata) {
        EventMetricsCollectionService eventMetricsCollectionService;
        Intrinsics.checkNotNullParameter(gkeMetricsCollection, (String)"gkeMetricsCollection");
        Intrinsics.checkNotNullParameter(noopMetricsCollection, (String)"noopMetricsCollection");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        if (WhenMappings.$EnumSwitchMapping$0[clusterMetadata.getClusterType().ordinal()] == 1) {
            Object object = gkeMetricsCollection.get();
            Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
            eventMetricsCollectionService = (EventMetricsCollectionService)object;
        } else {
            Object object = noopMetricsCollection.get();
            Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
            eventMetricsCollectionService = (EventMetricsCollectionService)object;
        }
        return eventMetricsCollectionService;
    }

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[ClusterType.values().length];
            try {
                nArray[ClusterType.GCP_GKE.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

