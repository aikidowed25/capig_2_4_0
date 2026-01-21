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
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.k8s.CertMetricsProvider;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.k8s.K8sCertExpireTimeMetricsProvider;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.k8s.K8sVersionMetricsProvider;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.k8s.PodMetricsProvider;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.k8s.PodResourceMetricsProvider;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.onebox.HostTypeMetricsProvider;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.onebox.NodeResourceMetricsProvider;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001BG\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u00a2\u0006\u0002\u0010\u0012J\"\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0096@\u00a2\u0006\u0002\u0010\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0018"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/infraProviderLists/OneboxMetricsProviderList;", "Lcom/facebook/business/cloudbridge/cb/telemetry/MetricsProviderList;", "commonMetricsProviderList", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/infraProviderLists/CommonMetricsProviderList;", "certMetricsProvider", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/k8s/CertMetricsProvider;", "k8sCertExpireTimeMetricsProvider", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/k8s/K8sCertExpireTimeMetricsProvider;", "k8sVersionMetricsProvider", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/k8s/K8sVersionMetricsProvider;", "podMetricsProvider", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/k8s/PodMetricsProvider;", "podResourceMetricsProvider", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/k8s/PodResourceMetricsProvider;", "nodeResourceMetricsProvider", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/onebox/NodeResourceMetricsProvider;", "hostTypeMetricsProvider", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/onebox/HostTypeMetricsProvider;", "(Lcom/facebook/business/cloudbridge/cb/telemetry/impl/infraProviderLists/CommonMetricsProviderList;Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/k8s/CertMetricsProvider;Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/k8s/K8sCertExpireTimeMetricsProvider;Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/k8s/K8sVersionMetricsProvider;Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/k8s/PodMetricsProvider;Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/k8s/PodResourceMetricsProvider;Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/onebox/NodeResourceMetricsProvider;Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/onebox/HostTypeMetricsProvider;)V", "getProviders", "", "Lcom/facebook/business/cloudbridge/cb/telemetry/MetricsProvider;", "inlineProviderList", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
public final class OneboxMetricsProviderList
implements MetricsProviderList {
    @NotNull
    private final CommonMetricsProviderList commonMetricsProviderList;
    @NotNull
    private final CertMetricsProvider certMetricsProvider;
    @NotNull
    private final K8sCertExpireTimeMetricsProvider k8sCertExpireTimeMetricsProvider;
    @NotNull
    private final K8sVersionMetricsProvider k8sVersionMetricsProvider;
    @NotNull
    private final PodMetricsProvider podMetricsProvider;
    @NotNull
    private final PodResourceMetricsProvider podResourceMetricsProvider;
    @NotNull
    private final NodeResourceMetricsProvider nodeResourceMetricsProvider;
    @NotNull
    private final HostTypeMetricsProvider hostTypeMetricsProvider;

    @Inject
    public OneboxMetricsProviderList(@NotNull CommonMetricsProviderList commonMetricsProviderList, @NotNull CertMetricsProvider certMetricsProvider, @NotNull K8sCertExpireTimeMetricsProvider k8sCertExpireTimeMetricsProvider, @NotNull K8sVersionMetricsProvider k8sVersionMetricsProvider, @NotNull PodMetricsProvider podMetricsProvider, @NotNull PodResourceMetricsProvider podResourceMetricsProvider, @NotNull NodeResourceMetricsProvider nodeResourceMetricsProvider, @NotNull HostTypeMetricsProvider hostTypeMetricsProvider) {
        Intrinsics.checkNotNullParameter((Object)commonMetricsProviderList, (String)"commonMetricsProviderList");
        Intrinsics.checkNotNullParameter((Object)certMetricsProvider, (String)"certMetricsProvider");
        Intrinsics.checkNotNullParameter((Object)k8sCertExpireTimeMetricsProvider, (String)"k8sCertExpireTimeMetricsProvider");
        Intrinsics.checkNotNullParameter((Object)k8sVersionMetricsProvider, (String)"k8sVersionMetricsProvider");
        Intrinsics.checkNotNullParameter((Object)podMetricsProvider, (String)"podMetricsProvider");
        Intrinsics.checkNotNullParameter((Object)podResourceMetricsProvider, (String)"podResourceMetricsProvider");
        Intrinsics.checkNotNullParameter((Object)nodeResourceMetricsProvider, (String)"nodeResourceMetricsProvider");
        Intrinsics.checkNotNullParameter((Object)hostTypeMetricsProvider, (String)"hostTypeMetricsProvider");
        this.commonMetricsProviderList = commonMetricsProviderList;
        this.certMetricsProvider = certMetricsProvider;
        this.k8sCertExpireTimeMetricsProvider = k8sCertExpireTimeMetricsProvider;
        this.k8sVersionMetricsProvider = k8sVersionMetricsProvider;
        this.podMetricsProvider = podMetricsProvider;
        this.podResourceMetricsProvider = podResourceMetricsProvider;
        this.nodeResourceMetricsProvider = nodeResourceMetricsProvider;
        this.hostTypeMetricsProvider = hostTypeMetricsProvider;
    }

    @Nullable
    public Object getProviders(@NotNull List<? extends MetricsProvider> inlineProviderList, @NotNull Continuation<? super List<? extends MetricsProvider>> $completion) {
        Object[] objectArray = new MetricsProvider[]{this.certMetricsProvider, this.k8sCertExpireTimeMetricsProvider, this.k8sVersionMetricsProvider, this.podMetricsProvider, this.podResourceMetricsProvider, this.nodeResourceMetricsProvider, this.hostTypeMetricsProvider};
        return CollectionsKt.plus((Collection)CollectionsKt.plus((Collection)inlineProviderList, (Iterable)this.commonMetricsProviderList.getProviders()), (Iterable)CollectionsKt.listOf((Object[])objectArray));
    }
}

