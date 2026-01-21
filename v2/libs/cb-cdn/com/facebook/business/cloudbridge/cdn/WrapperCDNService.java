/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cdn.CDNInvalidationResult
 *  com.facebook.business.cloudbridge.cdn.CDNService
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ClusterType
 *  javax.inject.Inject
 *  javax.inject.Provider
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.cdn;

import com.facebook.business.cloudbridge.cdn.CDNInvalidationResult;
import com.facebook.business.cloudbridge.cdn.CDNService;
import com.facebook.business.cloudbridge.cdn.CloudflareCDNService;
import com.facebook.business.cloudbridge.cdn.EKSCDNService;
import com.facebook.business.cloudbridge.cdn.GKECDNService;
import com.facebook.business.cloudbridge.cdn.LCSCDNService;
import com.facebook.business.cloudbridge.cdn.WrapperCDNService;
import com.facebook.business.cloudbridge.domainmanagement.DomainHelper;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.ClusterType;
import javax.inject.Inject;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001BO\b\u0007\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u00a2\u0006\u0002\u0010\u000fJ\u000e\u0010\u0010\u001a\u00020\u0011H\u0096@\u00a2\u0006\u0002\u0010\u0012R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013"}, d2={"Lcom/facebook/business/cloudbridge/cdn/WrapperCDNService;", "Lcom/facebook/business/cloudbridge/cdn/CDNService;", "eksCDNService", "Ljavax/inject/Provider;", "Lcom/facebook/business/cloudbridge/cdn/EKSCDNService;", "lcsCDNService", "Lcom/facebook/business/cloudbridge/cdn/LCSCDNService;", "gkeCDNService", "Lcom/facebook/business/cloudbridge/cdn/GKECDNService;", "cloudflareCDNService", "Lcom/facebook/business/cloudbridge/cdn/CloudflareCDNService;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "domainHelper", "Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper;", "(Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper;)V", "invalidateCDN", "Lcom/facebook/business/cloudbridge/cdn/CDNInvalidationResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.libs.cb-cdn.jar-java17"})
public final class WrapperCDNService
implements CDNService {
    @NotNull
    private final Provider<EKSCDNService> eksCDNService;
    @NotNull
    private final Provider<LCSCDNService> lcsCDNService;
    @NotNull
    private final Provider<GKECDNService> gkeCDNService;
    @NotNull
    private final Provider<CloudflareCDNService> cloudflareCDNService;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final DomainHelper domainHelper;

    @Inject
    public WrapperCDNService(@NotNull Provider<EKSCDNService> eksCDNService, @NotNull Provider<LCSCDNService> lcsCDNService, @NotNull Provider<GKECDNService> gkeCDNService, @NotNull Provider<CloudflareCDNService> cloudflareCDNService, @NotNull ClusterMetadata clusterMetadata, @NotNull DomainHelper domainHelper) {
        Intrinsics.checkNotNullParameter(eksCDNService, (String)"eksCDNService");
        Intrinsics.checkNotNullParameter(lcsCDNService, (String)"lcsCDNService");
        Intrinsics.checkNotNullParameter(gkeCDNService, (String)"gkeCDNService");
        Intrinsics.checkNotNullParameter(cloudflareCDNService, (String)"cloudflareCDNService");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)domainHelper, (String)"domainHelper");
        this.eksCDNService = eksCDNService;
        this.lcsCDNService = lcsCDNService;
        this.gkeCDNService = gkeCDNService;
        this.cloudflareCDNService = cloudflareCDNService;
        this.clusterMetadata = clusterMetadata;
        this.domainHelper = domainHelper;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object invalidateCDN(@NotNull Continuation<? super CDNInvalidationResult> $completion) {
        if (!($completion instanceof invalidateCDN.1)) ** GOTO lbl-1000
        var5_2 = $completion;
        if ((var5_2.label & -2147483648) != 0) {
            var5_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ WrapperCDNService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.invalidateCDN((Continuation<? super CDNInvalidationResult>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var6_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.domainHelper.isCloudflareEnabled((Continuation)$continuation);
                if (v0 == var6_4) {
                    return var6_4;
                }
                ** GOTO lbl23
            }
            case 1: {
                this = (WrapperCDNService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl23:
                // 2 sources

                if (((Boolean)v0).booleanValue()) {
                    var3_5 = this.cloudflareCDNService.get();
                    Intrinsics.checkNotNullExpressionValue((Object)var3_5, (String)"get(...)");
                    v1 = (CDNService)var3_5;
                } else if (this.clusterMetadata.getClusterType() == ClusterType.AWS_EKS) {
                    var3_5 = this.eksCDNService.get();
                    Intrinsics.checkNotNullExpressionValue((Object)var3_5, (String)"get(...)");
                    v1 = (CDNService)var3_5;
                } else if (this.clusterMetadata.getClusterType() == ClusterType.AWS_APPRUNNER) {
                    var3_5 = this.lcsCDNService.get();
                    Intrinsics.checkNotNullExpressionValue((Object)var3_5, (String)"get(...)");
                    v1 = (CDNService)var3_5;
                } else {
                    var3_5 = this.gkeCDNService.get();
                    Intrinsics.checkNotNullExpressionValue((Object)var3_5, (String)"get(...)");
                    v1 = (CDNService)var3_5;
                }
                impl = v1;
                $continuation.L$0 = null;
                $continuation.label = 2;
                v2 = impl.invalidateCDN((Continuation)$continuation);
                if (v2 == var6_4) {
                    return var6_4;
                }
                ** GOTO lbl51
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl51:
                // 2 sources

                return v2;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

