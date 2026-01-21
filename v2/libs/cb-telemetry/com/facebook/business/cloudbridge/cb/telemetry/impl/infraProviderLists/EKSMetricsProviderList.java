/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cb.telemetry.MetricsProvider
 *  com.facebook.business.cloudbridge.cb.telemetry.MetricsProviderList
 *  com.facebook.business.cloudbridge.cb.telemetry.MetricsProviderList$DefaultImpls
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl.infraProviderLists;

import com.facebook.business.cloudbridge.cb.telemetry.MetricsProvider;
import com.facebook.business.cloudbridge.cb.telemetry.MetricsProviderList;
import com.facebook.business.cloudbridge.cb.telemetry.impl.infraProviderLists.EKSMetricsProviderList;
import com.facebook.business.cloudbridge.cb.telemetry.impl.infraProviderLists.OneboxMetricsProviderList;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.eks.ALBHostMetricsProvider;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.k8s.HelmMetricsProvider;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\"\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0096@\u00a2\u0006\u0002\u0010\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/infraProviderLists/EKSMetricsProviderList;", "Lcom/facebook/business/cloudbridge/cb/telemetry/MetricsProviderList;", "oneboxMetricsProviderList", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/infraProviderLists/OneboxMetricsProviderList;", "albHostMetricsProvider", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/eks/ALBHostMetricsProvider;", "helmMetricsProvider", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/k8s/HelmMetricsProvider;", "(Lcom/facebook/business/cloudbridge/cb/telemetry/impl/infraProviderLists/OneboxMetricsProviderList;Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/eks/ALBHostMetricsProvider;Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/k8s/HelmMetricsProvider;)V", "getProviders", "", "Lcom/facebook/business/cloudbridge/cb/telemetry/MetricsProvider;", "inlineProviderList", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
public final class EKSMetricsProviderList
implements MetricsProviderList {
    @NotNull
    private final OneboxMetricsProviderList oneboxMetricsProviderList;
    @NotNull
    private final ALBHostMetricsProvider albHostMetricsProvider;
    @NotNull
    private final HelmMetricsProvider helmMetricsProvider;

    @Inject
    public EKSMetricsProviderList(@NotNull OneboxMetricsProviderList oneboxMetricsProviderList, @NotNull ALBHostMetricsProvider albHostMetricsProvider, @NotNull HelmMetricsProvider helmMetricsProvider) {
        Intrinsics.checkNotNullParameter((Object)oneboxMetricsProviderList, (String)"oneboxMetricsProviderList");
        Intrinsics.checkNotNullParameter((Object)albHostMetricsProvider, (String)"albHostMetricsProvider");
        Intrinsics.checkNotNullParameter((Object)helmMetricsProvider, (String)"helmMetricsProvider");
        this.oneboxMetricsProviderList = oneboxMetricsProviderList;
        this.albHostMetricsProvider = albHostMetricsProvider;
        this.helmMetricsProvider = helmMetricsProvider;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object getProviders(@NotNull List<? extends MetricsProvider> var1_1, @NotNull Continuation<? super List<? extends MetricsProvider>> $completion) {
        if (!($completion instanceof getProviders.1)) ** GOTO lbl-1000
        var6_3 = $completion;
        if ((var6_3.label & -2147483648) != 0) {
            var6_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ EKSMetricsProviderList this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getProviders(null, (Continuation<? super List<? extends MetricsProvider>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var7_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var4_6 = (Collection)inlineProviderList;
                $continuation.L$0 = this;
                $continuation.L$1 = var4_6;
                $continuation.label = 1;
                v0 = MetricsProviderList.DefaultImpls.getProviders$default((MetricsProviderList)this.oneboxMetricsProviderList, null, (Continuation)$continuation, (int)1, null);
                if (v0 == var7_5) {
                    return var7_5;
                }
                ** GOTO lbl25
            }
            case 1: {
                var4_6 = (Collection)$continuation.L$1;
                this = (EKSMetricsProviderList)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl25:
                // 2 sources

                var3_7 = new MetricsProvider[]{this.albHostMetricsProvider, this.helmMetricsProvider};
                return CollectionsKt.plus((Collection)CollectionsKt.plus((Collection)var4_6, (Iterable)((Iterable)v0)), (Iterable)CollectionsKt.listOf((Object[])var3_7));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

