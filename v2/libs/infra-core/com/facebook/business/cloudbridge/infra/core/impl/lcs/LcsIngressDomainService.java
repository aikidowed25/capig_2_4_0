/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ingress.IngressDomainService
 *  com.facebook.business.cloudbridge.storage.config.ConfigAccessor
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DomainConfig
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.infra.core.impl.lcs;

import com.facebook.business.cloudbridge.infra.core.impl.lcs.LcsIngressDomainService;
import com.facebook.business.cloudbridge.infra.core.ingress.IngressDomainService;
import com.facebook.business.cloudbridge.storage.config.ConfigAccessor;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DomainConfig;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\tJ\u001e\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\rH\u0016J\u0018\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\bH\u0016J\u0016\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\tJ\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\tJ\b\u0010\u0014\u001a\u00020\bH\u0016J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\r2\u0006\u0010\u000b\u001a\u00020\bH\u0016J\u0010\u0010\u0016\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0016J\b\u0010\u0017\u001a\u00020\bH\u0016J\u000e\u0010\u0018\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\u0019J\b\u0010\u001a\u001a\u00020\u0013H\u0016J\u0018\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001d"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/impl/lcs/LcsIngressDomainService;", "Lcom/facebook/business/cloudbridge/infra/core/ingress/IngressDomainService;", "configAccessor", "Lcom/facebook/business/cloudbridge/storage/config/ConfigAccessor;", "(Lcom/facebook/business/cloudbridge/storage/config/ConfigAccessor;)V", "addIngressDomain", "", "domainName", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "associateCertificateWithIngress", "ingressName", "certificateNames", "", "createCertificate", "certName", "domain", "deleteIngressDomain", "existsIngressDomain", "", "getALBUrl", "getAssociatedCertificates", "getIngressLoadBalancerIP", "getIngressLoadBalancerIPv6", "getPartnerIngressDomain", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isALBInUse", "removeCertificate", "certificateName", "signals.cloudbridge.v2.libs.infra-core.jar-java17"})
public final class LcsIngressDomainService
implements IngressDomainService {
    @NotNull
    private final ConfigAccessor configAccessor;

    @Inject
    public LcsIngressDomainService(@NotNull ConfigAccessor configAccessor) {
        Intrinsics.checkNotNullParameter((Object)configAccessor, (String)"configAccessor");
        this.configAccessor = configAccessor;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object getPartnerIngressDomain(@NotNull Continuation<? super String> $completion) {
        if (!($completion instanceof getPartnerIngressDomain.1)) ** GOTO lbl-1000
        var4_2 = $completion;
        if ((var4_2.label & -2147483648) != 0) {
            var4_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ LcsIngressDomainService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getPartnerIngressDomain((Continuation<? super String>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var5_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.configAccessor.readConfigFast(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Continuation)$continuation);
                if (v0 == var5_4) {
                    return var5_4;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                domainConfig = (DomainConfig)v0;
                return domainConfig.getHubDomainName();
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public Object existsIngressDomain(@NotNull String domainName, @NotNull Continuation<? super Boolean> $completion) {
        return Boxing.boxBoolean((boolean)false);
    }

    @Nullable
    public Object addIngressDomain(@NotNull String domainName, @NotNull Continuation<? super Unit> $completion) {
        return Unit.INSTANCE;
    }

    @Nullable
    public Object deleteIngressDomain(@NotNull String domainName, @NotNull Continuation<? super Unit> $completion) {
        return Unit.INSTANCE;
    }

    public void createCertificate(@NotNull String certName, @NotNull String domain2) {
        Intrinsics.checkNotNullParameter((Object)certName, (String)"certName");
        Intrinsics.checkNotNullParameter((Object)domain2, (String)"domain");
    }

    public void associateCertificateWithIngress(@NotNull String ingressName, @NotNull List<String> certificateNames) {
        Intrinsics.checkNotNullParameter((Object)ingressName, (String)"ingressName");
        Intrinsics.checkNotNullParameter(certificateNames, (String)"certificateNames");
    }

    @NotNull
    public String getIngressLoadBalancerIP(@NotNull String ingressName) {
        Intrinsics.checkNotNullParameter((Object)ingressName, (String)"ingressName");
        return "";
    }

    @NotNull
    public String getIngressLoadBalancerIPv6() {
        return "";
    }

    @NotNull
    public List<String> getAssociatedCertificates(@NotNull String ingressName) {
        Intrinsics.checkNotNullParameter((Object)ingressName, (String)"ingressName");
        return CollectionsKt.emptyList();
    }

    @NotNull
    public String getALBUrl() {
        return "";
    }

    public boolean isALBInUse() {
        return false;
    }

    public void removeCertificate(@NotNull String certificateName, @NotNull String ingressName) {
        Intrinsics.checkNotNullParameter((Object)certificateName, (String)"certificateName");
        Intrinsics.checkNotNullParameter((Object)ingressName, (String)"ingressName");
    }
}

