/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.datamodels.tenant.Tenant
 *  com.facebook.business.cloudbridge.datamodels.tenant.TenantIngressDomain
 *  com.facebook.business.cloudbridge.infra.core.ingress.IngressDomainService
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DomainSetupTypeDTO
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.domainmanagement.eks.nlb;

import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import com.facebook.business.cloudbridge.datamodels.tenant.TenantIngressDomain;
import com.facebook.business.cloudbridge.domainmanagement.DomainHelper;
import com.facebook.business.cloudbridge.domainmanagement.eks.nlb.NLBDomainServiceImpl;
import com.facebook.business.cloudbridge.infra.core.ingress.IngressDomainService;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DomainSetupTypeDTO;
import java.io.Serializable;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\tJ\u000e\u0010\n\u001a\u00020\u000bH\u0096@\u00a2\u0006\u0002\u0010\tJ\u000e\u0010\f\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\tJ\u0010\u0010\r\u001a\u0004\u0018\u00010\bH\u0096@\u00a2\u0006\u0002\u0010\tJ\u0018\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0096@\u00a2\u0006\u0002\u0010\u0012J\u000e\u0010\u0013\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\tJ\u0016\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\u0016J\u001a\u0010\u0017\u001a\u0004\u0018\u00010\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0096@\u00a2\u0006\u0002\u0010\u0012J\u001a\u0010\u0018\u001a\u0004\u0018\u00010\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\bH\u0096@\u00a2\u0006\u0002\u0010\u0016J\u000e\u0010\u001a\u001a\u00020\u001bH\u0096@\u00a2\u0006\u0002\u0010\tJ\u000e\u0010\u001c\u001a\u00020\u001bH\u0096@\u00a2\u0006\u0002\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001d"}, d2={"Lcom/facebook/business/cloudbridge/domainmanagement/eks/nlb/NLBDomainServiceImpl;", "Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper;", "ingressDomainService", "Lcom/facebook/business/cloudbridge/infra/core/ingress/IngressDomainService;", "tenantDBDao", "Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;", "(Lcom/facebook/business/cloudbridge/infra/core/ingress/IngressDomainService;Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;)V", "getControlPlaneDomain", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDomainSetupType", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DomainSetupTypeDTO;", "getFallbackHostDomain", "getInstanceDomain", "getOptimalAndFallbackDomain", "Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper$OptimalAndFallbackDomain;", "tenant", "Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;", "(Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getOptimalHostDomain", "getStaticDomainForTenant", "ingressDomain", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTenantDomain", "getTenantDomainFromId", "tenantId", "isCloudflareEnabled", "", "isDefaultDomainEnabled", "signals.cloudbridge.v2.libs.cb-domain-management.jar-java17"})
@SourceDebugExtension(value={"SMAP\nNLBDomainServiceImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NLBDomainServiceImpl.kt\ncom/facebook/business/cloudbridge/domainmanagement/eks/nlb/NLBDomainServiceImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,77:1\n1#2:78\n*E\n"})
public final class NLBDomainServiceImpl
implements DomainHelper {
    @NotNull
    private final IngressDomainService ingressDomainService;
    @NotNull
    private final TenantDbDao tenantDBDao;

    @Inject
    public NLBDomainServiceImpl(@NotNull IngressDomainService ingressDomainService, @NotNull TenantDbDao tenantDBDao) {
        Intrinsics.checkNotNullParameter((Object)ingressDomainService, (String)"ingressDomainService");
        Intrinsics.checkNotNullParameter((Object)tenantDBDao, (String)"tenantDBDao");
        this.ingressDomainService = ingressDomainService;
        this.tenantDBDao = tenantDBDao;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object getInstanceDomain(@NotNull Continuation<? super String> $completion) {
        if (!($completion instanceof getInstanceDomain.1)) ** GOTO lbl-1000
        var6_2 = $completion;
        if ((var6_2.label & -2147483648) != 0) {
            var6_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ NLBDomainServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getInstanceDomain((Continuation<? super String>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var7_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.ingressDomainService.getPartnerIngressDomain((Continuation)$continuation);
                if (v0 == var7_4) {
                    return var7_4;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                if (StringsKt.isBlank((CharSequence)(var3_6 = (CharSequence)(agencyDomain = (String)v0)))) {
                    $i$a$-ifBlank-NLBDomainServiceImpl$getInstanceDomain$2 = false;
                    v1 = null;
                } else {
                    v1 = var3_6;
                }
                return v1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override
    @Nullable
    public Object isCloudflareEnabled(@NotNull Continuation<? super Boolean> $completion) {
        return Boxing.boxBoolean((boolean)false);
    }

    @Override
    @Nullable
    public Object getDomainSetupType(@NotNull Continuation<? super DomainSetupTypeDTO> $completion) {
        return DomainSetupTypeDTO.EMPTY;
    }

    @Override
    @Nullable
    public Object isDefaultDomainEnabled(@NotNull Continuation<? super Boolean> $completion) {
        return Boxing.boxBoolean((boolean)false);
    }

    @Override
    @Nullable
    public Object getOptimalHostDomain(@NotNull Continuation<? super String> $completion) {
        return this.getFallbackHostDomain($completion);
    }

    @Override
    @Nullable
    public Object getFallbackHostDomain(@NotNull Continuation<? super String> $completion) {
        return this.ingressDomainService.getPartnerIngressDomain($completion);
    }

    @Override
    @Nullable
    public Object getTenantDomain(@Nullable Tenant tenant, @NotNull Continuation<? super String> $completion) {
        Object object = tenant;
        if (object == null || (object = object.getIngressDomains()) == null || (object = (TenantIngressDomain)CollectionsKt.firstOrNull((List)object)) == null) {
            return null;
        }
        Object tenantIngressDomain = object;
        String tenantDomain = tenantIngressDomain.getIngressDomain();
        CharSequence charSequence = tenantDomain;
        return !(charSequence == null || StringsKt.isBlank((CharSequence)charSequence)) ? tenantDomain : null;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object getTenantDomainFromId(@Nullable String var1_1, @NotNull Continuation<? super String> $completion) {
        if (!($completion instanceof getTenantDomainFromId.1)) ** GOTO lbl-1000
        var6_3 = $completion;
        if ((var6_3.label & -2147483648) != 0) {
            var6_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ NLBDomainServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getTenantDomainFromId(null, (Continuation<? super String>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var7_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var3_6 = (CharSequence)tenantId;
                if (var3_6 == null || StringsKt.isBlank((CharSequence)var3_6) != false) {
                    return null;
                }
                var4_7 = this;
                $continuation.L$0 = var4_7;
                $continuation.label = 1;
                v0 = this.tenantDBDao.getByIdFast((Serializable)tenantId, (Continuation)$continuation);
                if (v0 == var7_5) {
                    return var7_5;
                }
                ** GOTO lbl26
            }
            case 1: {
                var4_7 = (NLBDomainServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl26:
                // 2 sources

                $continuation.L$0 = null;
                $continuation.label = 2;
                v1 = var4_7.getTenantDomain((Tenant)v0, (Continuation<? super String>)$continuation);
                if (v1 == var7_5) {
                    return var7_5;
                }
                ** GOTO lbl35
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl35:
                // 2 sources

                return v1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object getOptimalAndFallbackDomain(@Nullable Tenant var1_1, @NotNull Continuation<? super DomainHelper.OptimalAndFallbackDomain> $completion) {
        if (!($completion instanceof getOptimalAndFallbackDomain.1)) ** GOTO lbl-1000
        var6_3 = $completion;
        if ((var6_3.label & -2147483648) != 0) {
            var6_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ NLBDomainServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getOptimalAndFallbackDomain(null, (Continuation<? super DomainHelper.OptimalAndFallbackDomain>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var7_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.getTenantDomain((Tenant)tenant, (Continuation<? super String>)$continuation);
                if (v0 == var7_5) {
                    return var7_5;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (NLBDomainServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                tenantDomain = (String)v0;
                $continuation.L$0 = tenantDomain;
                $continuation.label = 2;
                v1 = this.getOptimalHostDomain((Continuation<? super String>)$continuation);
                if (v1 == var7_5) {
                    return var7_5;
                }
                ** GOTO lbl33
            }
            case 2: {
                tenantDomain = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl33:
                // 2 sources

                optimalDomain = (String)v1;
                return tenantDomain == null ? new DomainHelper.OptimalAndFallbackDomain(optimalDomain, optimalDomain) : new DomainHelper.OptimalAndFallbackDomain(tenantDomain, optimalDomain);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override
    @Nullable
    public Object getControlPlaneDomain(@NotNull Continuation<? super String> $completion) {
        return this.getOptimalHostDomain($completion);
    }

    @Override
    @Nullable
    public Object getStaticDomainForTenant(@NotNull String ingressDomain, @NotNull Continuation<? super String> $completion) {
        return ingressDomain;
    }
}

