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
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.events.ProducerEventCountProvider;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\"\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0096@\u00a2\u0006\u0002\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/eventProviderList/ProducerEventProviderList;", "Lcom/facebook/business/cloudbridge/cb/telemetry/MetricsProviderList;", "producerEventCountProvider", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/events/ProducerEventCountProvider;", "(Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/events/ProducerEventCountProvider;)V", "getProviders", "", "Lcom/facebook/business/cloudbridge/cb/telemetry/MetricsProvider;", "inlineProviderList", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
public final class ProducerEventProviderList
implements MetricsProviderList {
    @NotNull
    private final ProducerEventCountProvider producerEventCountProvider;

    @Inject
    public ProducerEventProviderList(@NotNull ProducerEventCountProvider producerEventCountProvider) {
        Intrinsics.checkNotNullParameter((Object)producerEventCountProvider, (String)"producerEventCountProvider");
        this.producerEventCountProvider = producerEventCountProvider;
    }

    @Nullable
    public Object getProviders(@NotNull List<? extends MetricsProvider> inlineProviderList, @NotNull Continuation<? super List<? extends MetricsProvider>> $completion) {
        return CollectionsKt.plus((Collection)inlineProviderList, (Iterable)CollectionsKt.listOf((Object)this.producerEventCountProvider));
    }
}

