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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\"\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0096@\u00a2\u0006\u0002\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/eventProviderList/AhpEventProviderList;", "Lcom/facebook/business/cloudbridge/cb/telemetry/MetricsProviderList;", "ahpEventCountProvider", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/events/AhpEventCountProvider;", "eventPublishErrorCodeProvider", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/events/EventPublishErrorCodeProvider;", "ahpEventSourceAndDestinationCountProvider", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/events/AhpEventSourceAndDestinationCountProvider;", "(Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/events/AhpEventCountProvider;Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/events/EventPublishErrorCodeProvider;Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/events/AhpEventSourceAndDestinationCountProvider;)V", "getProviders", "", "Lcom/facebook/business/cloudbridge/cb/telemetry/MetricsProvider;", "inlineProviderList", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
public final class AhpEventProviderList
implements MetricsProviderList {
    @NotNull
    private final AhpEventCountProvider ahpEventCountProvider;
    @NotNull
    private final EventPublishErrorCodeProvider eventPublishErrorCodeProvider;
    @NotNull
    private final AhpEventSourceAndDestinationCountProvider ahpEventSourceAndDestinationCountProvider;

    @Inject
    public AhpEventProviderList(@NotNull AhpEventCountProvider ahpEventCountProvider, @NotNull EventPublishErrorCodeProvider eventPublishErrorCodeProvider, @NotNull AhpEventSourceAndDestinationCountProvider ahpEventSourceAndDestinationCountProvider) {
        Intrinsics.checkNotNullParameter((Object)ahpEventCountProvider, (String)"ahpEventCountProvider");
        Intrinsics.checkNotNullParameter((Object)eventPublishErrorCodeProvider, (String)"eventPublishErrorCodeProvider");
        Intrinsics.checkNotNullParameter((Object)ahpEventSourceAndDestinationCountProvider, (String)"ahpEventSourceAndDestinationCountProvider");
        this.ahpEventCountProvider = ahpEventCountProvider;
        this.eventPublishErrorCodeProvider = eventPublishErrorCodeProvider;
        this.ahpEventSourceAndDestinationCountProvider = ahpEventSourceAndDestinationCountProvider;
    }

    @Nullable
    public Object getProviders(@NotNull List<? extends MetricsProvider> inlineProviderList, @NotNull Continuation<? super List<? extends MetricsProvider>> $completion) {
        Object[] objectArray = new MetricsProvider[]{this.ahpEventCountProvider, this.eventPublishErrorCodeProvider, this.ahpEventSourceAndDestinationCountProvider};
        return CollectionsKt.plus((Collection)inlineProviderList, (Iterable)CollectionsKt.listOf((Object[])objectArray));
    }
}

