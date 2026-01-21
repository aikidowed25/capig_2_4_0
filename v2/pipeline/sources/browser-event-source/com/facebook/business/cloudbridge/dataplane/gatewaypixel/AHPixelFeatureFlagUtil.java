/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.dataplane.gatewaypixel;

import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u0006H\u0086@\u00a2\u0006\u0002\u0010\u0007J\u000e\u0010\b\u001a\u00020\u0006H\u0086@\u00a2\u0006\u0002\u0010\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/gatewaypixel/AHPixelFeatureFlagUtil;", "", "ahpConfigFeatures", "Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;", "(Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;)V", "isAHPixelEnabled", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isClientSideEventFilteringEnabled", "signals.cloudbridge.v2.pipeline.sources.browser-event-source.jar-java17"})
public final class AHPixelFeatureFlagUtil {
    @NotNull
    private final AHPConfigFeatures ahpConfigFeatures;

    @Inject
    public AHPixelFeatureFlagUtil(@NotNull AHPConfigFeatures ahpConfigFeatures) {
        Intrinsics.checkNotNullParameter((Object)ahpConfigFeatures, (String)"ahpConfigFeatures");
        this.ahpConfigFeatures = ahpConfigFeatures;
    }

    @Nullable
    public final Object isAHPixelEnabled(@NotNull Continuation<? super Boolean> $completion) {
        return this.ahpConfigFeatures.isSignalsGatewayPlatform($completion);
    }

    @Nullable
    public final Object isClientSideEventFilteringEnabled(@NotNull Continuation<? super Boolean> $completion) {
        return this.ahpConfigFeatures.is1PPixelClientSideEventFilteringEnabled($completion);
    }
}

