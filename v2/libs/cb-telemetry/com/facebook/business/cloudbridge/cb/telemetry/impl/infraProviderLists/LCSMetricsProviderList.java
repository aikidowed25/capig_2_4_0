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
package com.facebook.business.cloudbridge.cb.telemetry.impl.infraProviderLists;

import com.facebook.business.cloudbridge.cb.telemetry.MetricsProvider;
import com.facebook.business.cloudbridge.cb.telemetry.MetricsProviderList;
import com.facebook.business.cloudbridge.cb.telemetry.impl.infraProviderLists.CommonMetricsProviderList;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.common.PeakQPSProvider;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.lcs.ServiceResouceMetricsProvider;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\"\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0096@\u00a2\u0006\u0002\u0010\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/infraProviderLists/LCSMetricsProviderList;", "Lcom/facebook/business/cloudbridge/cb/telemetry/MetricsProviderList;", "serviceResouceMetricsProvider", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/lcs/ServiceResouceMetricsProvider;", "commonMetricsProviderList", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/infraProviderLists/CommonMetricsProviderList;", "peakQPSProvider", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/common/PeakQPSProvider;", "(Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/lcs/ServiceResouceMetricsProvider;Lcom/facebook/business/cloudbridge/cb/telemetry/impl/infraProviderLists/CommonMetricsProviderList;Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/common/PeakQPSProvider;)V", "getProviders", "", "Lcom/facebook/business/cloudbridge/cb/telemetry/MetricsProvider;", "inlineProviderList", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
public final class LCSMetricsProviderList
implements MetricsProviderList {
    @NotNull
    private final ServiceResouceMetricsProvider serviceResouceMetricsProvider;
    @NotNull
    private final CommonMetricsProviderList commonMetricsProviderList;
    @NotNull
    private final PeakQPSProvider peakQPSProvider;

    @Inject
    public LCSMetricsProviderList(@NotNull ServiceResouceMetricsProvider serviceResouceMetricsProvider, @NotNull CommonMetricsProviderList commonMetricsProviderList, @NotNull PeakQPSProvider peakQPSProvider) {
        Intrinsics.checkNotNullParameter((Object)serviceResouceMetricsProvider, (String)"serviceResouceMetricsProvider");
        Intrinsics.checkNotNullParameter((Object)commonMetricsProviderList, (String)"commonMetricsProviderList");
        Intrinsics.checkNotNullParameter((Object)peakQPSProvider, (String)"peakQPSProvider");
        this.serviceResouceMetricsProvider = serviceResouceMetricsProvider;
        this.commonMetricsProviderList = commonMetricsProviderList;
        this.peakQPSProvider = peakQPSProvider;
    }

    @Nullable
    public Object getProviders(@NotNull List<? extends MetricsProvider> inlineProviderList, @NotNull Continuation<? super List<? extends MetricsProvider>> $completion) {
        Object[] objectArray = new MetricsProvider[]{this.serviceResouceMetricsProvider, this.peakQPSProvider};
        return CollectionsKt.plus((Collection)CollectionsKt.plus((Collection)inlineProviderList, (Iterable)this.commonMetricsProviderList.getProviders()), (Iterable)CollectionsKt.listOf((Object[])objectArray));
    }
}

