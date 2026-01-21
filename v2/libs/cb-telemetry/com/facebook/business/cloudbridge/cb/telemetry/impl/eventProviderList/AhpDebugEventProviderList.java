/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cb.telemetry.MetricsProvider
 *  com.facebook.business.cloudbridge.cb.telemetry.MetricsProviderList
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl.eventProviderList;

import com.facebook.business.cloudbridge.cb.telemetry.MetricsProvider;
import com.facebook.business.cloudbridge.cb.telemetry.MetricsProviderList;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.events.AhpEventCountProvider;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.events.AhpEventSourceAndDestinationCountProvider;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.events.EventBreakdownProvider;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.events.EventPublishErrorCodeProvider;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\"\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0096@\u00a2\u0006\u0002\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/eventProviderList/AhpDebugEventProviderList;", "Lcom/facebook/business/cloudbridge/cb/telemetry/MetricsProviderList;", "ahpEventCountProvider", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/events/AhpEventCountProvider;", "eventPublishErrorCodeProvider", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/events/EventPublishErrorCodeProvider;", "eventBreakdownProvider", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/events/EventBreakdownProvider;", "ahpEventSourceAndDestinationCountProvider", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/events/AhpEventSourceAndDestinationCountProvider;", "(Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/events/AhpEventCountProvider;Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/events/EventPublishErrorCodeProvider;Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/events/EventBreakdownProvider;Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/events/AhpEventSourceAndDestinationCountProvider;)V", "getProviders", "", "Lcom/facebook/business/cloudbridge/cb/telemetry/MetricsProvider;", "inlineProviderList", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
public final class AhpDebugEventProviderList
implements MetricsProviderList {
    @NotNull
    private final AhpEventCountProvider ahpEventCountProvider;
    @NotNull
    private final EventPublishErrorCodeProvider eventPublishErrorCodeProvider;
    @NotNull
    private final EventBreakdownProvider eventBreakdownProvider;
    @NotNull
    private final AhpEventSourceAndDestinationCountProvider ahpEventSourceAndDestinationCountProvider;

    @Inject
    public AhpDebugEventProviderList(@NotNull AhpEventCountProvider ahpEventCountProvider, @NotNull EventPublishErrorCodeProvider eventPublishErrorCodeProvider, @NotNull EventBreakdownProvider eventBreakdownProvider, @NotNull AhpEventSourceAndDestinationCountProvider ahpEventSourceAndDestinationCountProvider) {
        Intrinsics.checkNotNullParameter((Object)ahpEventCountProvider, (String)"ahpEventCountProvider");
        Intrinsics.checkNotNullParameter((Object)eventPublishErrorCodeProvider, (String)"eventPublishErrorCodeProvider");
        Intrinsics.checkNotNullParameter((Object)eventBreakdownProvider, (String)"eventBreakdownProvider");
        Intrinsics.checkNotNullParameter((Object)ahpEventSourceAndDestinationCountProvider, (String)"ahpEventSourceAndDestinationCountProvider");
        this.ahpEventCountProvider = ahpEventCountProvider;
        this.eventPublishErrorCodeProvider = eventPublishErrorCodeProvider;
        this.eventBreakdownProvider = eventBreakdownProvider;
        this.ahpEventSourceAndDestinationCountProvider = ahpEventSourceAndDestinationCountProvider;
    }

    @Nullable
    public Object getProviders(@NotNull List<? extends MetricsProvider> inlineProviderList, @NotNull Continuation<? super List<? extends MetricsProvider>> $completion) {
        Object[] objectArray = new MetricsProvider[]{this.ahpEventCountProvider, this.eventPublishErrorCodeProvider, this.eventBreakdownProvider, this.ahpEventSourceAndDestinationCountProvider};
        return CollectionsKt.plus((Collection)inlineProviderList, (Iterable)CollectionsKt.listOf((Object[])objectArray));
    }
}

