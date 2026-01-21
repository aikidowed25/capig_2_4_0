/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.datamodels.tenant.Tenant
 *  com.facebook.business.cloudbridge.datamodels.tenant.TenantIngressDomain
 *  com.facebook.business.cloudbridge.infra.core.ingress.IngressDomainService
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DomainConfig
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
 *  kotlin.jvm.internal.Reflection
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.domainmanagement.eks.alb;

import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import com.facebook.business.cloudbridge.datamodels.tenant.TenantIngressDomain;
import com.facebook.business.cloudbridge.domainmanagement.DomainHelper;
import com.facebook.business.cloudbridge.domainmanagement.eks.alb.ALBDomainServiceImpl;
import com.facebook.business.cloudbridge.infra.core.ingress.IngressDomainService;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DomainConfig;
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
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u000bJ\u000e\u0010\f\u001a\u00020\rH\u0096@\u00a2\u0006\u0002\u0010\u000bJ\u000e\u0010\u000e\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u000bJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\nH\u0096@\u00a2\u0006\u0002\u0010\u000bJ\u0018\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0096@\u00a2\u0006\u0002\u0010\u0014J\u000e\u0010\u0015\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u000bJ\u0016\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u0018J\u001a\u0010\u0019\u001a\u0004\u0018\u00010\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0096@\u00a2\u0006\u0002\u0010\u0014J\u001a\u0010\u001a\u001a\u0004\u0018\u00010\n2\b\u0010\u001b\u001a\u0004\u0018\u00010\nH\u0096@\u00a2\u0006\u0002\u0010\u0018J\u000e\u0010\u001c\u001a\u00020\u001dH\u0096@\u00a2\u0006\u0002\u0010\u000bJ\u000e\u0010\u001e\u001a\u00020\u001dH\u0096@\u00a2\u0006\u0002\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001f"}, d2={"Lcom/facebook/business/cloudbridge/domainmanagement/eks/alb/ALBDomainServiceImpl;", "Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "ingressDomainService", "Lcom/facebook/business/cloudbridge/infra/core/ingress/IngressDomainService;", "tenantDBDao", "Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;", "(Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;Lcom/facebook/business/cloudbridge/infra/core/ingress/IngressDomainService;Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;)V", "getControlPlaneDomain", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDomainSetupType", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DomainSetupTypeDTO;", "getFallbackHostDomain", "getInstanceDomain", "getOptimalAndFallbackDomain", "Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper$OptimalAndFallbackDomain;", "tenant", "Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;", "(Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getOptimalHostDomain", "getStaticDomainForTenant", "ingressDomain", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTenantDomain", "getTenantDomainFromId", "tenantId", "isCloudflareEnabled", "", "isDefaultDomainEnabled", "signals.cloudbridge.v2.libs.cb-domain-management.jar-java17"})
public final class ALBDomainServiceImpl
implements DomainHelper {
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private final IngressDomainService ingressDomainService;
    @NotNull
    private final TenantDbDao tenantDBDao;

    @Inject
    public ALBDomainServiceImpl(@NotNull ConfigDao configDao, @NotNull IngressDomainService ingressDomainService, @NotNull TenantDbDao tenantDBDao) {
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)ingressDomainService, (String)"ingressDomainService");
        Intrinsics.checkNotNullParameter((Object)tenantDBDao, (String)"tenantDBDao");
        this.configDao = configDao;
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
        var4_2 = $completion;
        if ((var4_2.label & -2147483648) != 0) {
            var4_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ ALBDomainServiceImpl this$0;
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
        var5_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Continuation)$continuation);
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

                return Intrinsics.areEqual((Object)(domainConfig = (DomainConfig)v0).getDomainManageStatus(), (Object)"CERTIFICATE_BOUND_TO_LB") != false ? domainConfig.getPrimaryDomainName() : null;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object isCloudflareEnabled(@NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof isCloudflareEnabled.1)) ** GOTO lbl-1000
        var4_2 = $completion;
        if ((var4_2.label & -2147483648) != 0) {
            var4_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ ALBDomainServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.isCloudflareEnabled((Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var5_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Continuation)$continuation);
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

                return Boxing.boxBoolean((boolean)(Intrinsics.areEqual((Object)(domainConfig = (DomainConfig)v0).getDomainSetUpOption(), (Object)"CLOUDFLARE") != false && StringsKt.contains$default((CharSequence)domainConfig.getDomainManageStatus(), (CharSequence)"CERTIFICATE_BOUND_TO_LB", (boolean)false, (int)2, null) != false));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object getDomainSetupType(@NotNull Continuation<? super DomainSetupTypeDTO> $completion) {
        if (!($completion instanceof getDomainSetupType.1)) ** GOTO lbl-1000
        var4_2 = $completion;
        if ((var4_2.label & -2147483648) != 0) {
            var4_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ ALBDomainServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getDomainSetupType((Continuation<? super DomainSetupTypeDTO>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var5_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Continuation)$continuation);
                if (v0 == var5_4) {
                    return var5_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (ALBDomainServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                domainConfig = (DomainConfig)v0;
                $continuation.L$0 = domainConfig;
                $continuation.label = 2;
                v1 = this.isCloudflareEnabled((Continuation<? super Boolean>)$continuation);
                if (v1 == var5_4) {
                    return var5_4;
                }
                ** GOTO lbl33
            }
            case 2: {
                domainConfig = (DomainConfig)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl33:
                // 2 sources

                if (((Boolean)v1).booleanValue()) {
                    return DomainSetupTypeDTO.CLOUDFLARE;
                }
                if (Intrinsics.areEqual((Object)domainConfig.getDomainSetUpOption(), (Object)"ACM") && Intrinsics.areEqual((Object)domainConfig.getDomainManageStatus(), (Object)"CERTIFICATE_BOUND_TO_LB")) {
                    return DomainSetupTypeDTO.ACM;
                }
                return DomainSetupTypeDTO.EMPTY;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object isDefaultDomainEnabled(@NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof isDefaultDomainEnabled.1)) ** GOTO lbl-1000
        var4_2 = $completion;
        if ((var4_2.label & -2147483648) != 0) {
            var4_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ ALBDomainServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.isDefaultDomainEnabled((Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var5_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Continuation)$continuation);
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

                return Boxing.boxBoolean((boolean)(((CharSequence)(domainConfig = (DomainConfig)v0).getFallbackDomainName()).length() > 0));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object getOptimalHostDomain(@NotNull Continuation<? super String> $completion) {
        if (!($completion instanceof getOptimalHostDomain.1)) ** GOTO lbl-1000
        var7_2 = $completion;
        if ((var7_2.label & -2147483648) != 0) {
            var7_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ ALBDomainServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getOptimalHostDomain((Continuation<? super String>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var8_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Continuation)$continuation);
                if (v0 == var8_4) {
                    return var8_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (ALBDomainServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                domainConfig = (DomainConfig)v0;
                primaryDomain = domainConfig.getPrimaryDomainName();
                domainStatus = domainConfig.getDomainManageStatus();
                domainSetUpOption = domainConfig.getDomainSetUpOption();
                if (Intrinsics.areEqual((Object)domainSetUpOption, (Object)"CLOUDFLARE") && StringsKt.isBlank((CharSequence)primaryDomain) == false || Intrinsics.areEqual((Object)domainStatus, (Object)"CERTIFICATE_BOUND_TO_LB") || Intrinsics.areEqual((Object)domainStatus, (Object)"CERTIFICATE_BOUND_TO_LB_WITH_AUTO_RENEW")) {
                    return primaryDomain;
                }
                $continuation.L$0 = null;
                $continuation.label = 2;
                v1 = this.getFallbackHostDomain((Continuation<? super String>)$continuation);
                if (v1 == var8_4) {
                    return var8_4;
                }
                ** GOTO lbl37
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl37:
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
    public Object getFallbackHostDomain(@NotNull Continuation<? super String> $completion) {
        if (!($completion instanceof getFallbackHostDomain.1)) ** GOTO lbl-1000
        var5_2 = $completion;
        if ((var5_2.label & -2147483648) != 0) {
            var5_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ ALBDomainServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getFallbackHostDomain((Continuation<? super String>)((Continuation)this));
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
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Continuation)$continuation);
                if (v0 == var6_4) {
                    return var6_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (ALBDomainServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                if (StringsKt.isBlank((CharSequence)(fallbackDomain = (domainConfig = (DomainConfig)v0).getFallbackDomainName())) == false) {
                    return fallbackDomain;
                }
                $continuation.L$0 = null;
                $continuation.label = 2;
                v1 = this.ingressDomainService.getPartnerIngressDomain((Continuation)$continuation);
                if (v1 == var6_4) {
                    return var6_4;
                }
                ** GOTO lbl33
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl33:
                // 2 sources

                return v1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    @Nullable
    public Object getTenantDomain(@Nullable Tenant var1_1, @NotNull Continuation<? super String> $completion) {
        if (!($completion instanceof getTenantDomain.1)) ** GOTO lbl-1000
        var8_3 = $completion;
        if ((var8_3.label & -2147483648) != 0) {
            var8_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ ALBDomainServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getTenantDomain(null, (Continuation<? super String>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var9_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = tenant;
                $continuation.label = 1;
                v0 = this.configDao.readConfigFast(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Continuation)$continuation);
                if (v0 == var9_5) {
                    return var9_5;
                }
                ** GOTO lbl22
            }
            case 1: {
                tenant = (Tenant)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                isACM = Intrinsics.areEqual((Object)((DomainConfig)v0).getDomainSetUpOption(), (Object)"ACM");
                v1 /* !! */  = tenant;
                if (v1 /* !! */  == null || (v1 /* !! */  = v1 /* !! */ .getIngressDomains()) == null || (v1 /* !! */  = (TenantIngressDomain)CollectionsKt.firstOrNull((List)v1 /* !! */ )) == null) {
                    return null;
                }
                tenantIngressDomain /* !! */  = v1 /* !! */ ;
                if (!isACM) ** GOTO lbl-1000
                v2 = tenantIngressDomain /* !! */ .getDomainManageStatus();
                v3 = v2 != null ? StringsKt.contains$default((CharSequence)v2, (CharSequence)"CERTIFICATE_BOUND_TO_LB", (boolean)false, (int)2, null) : false;
                if (v3) lbl-1000:
                // 2 sources

                {
                    v4 = tenantIngressDomain /* !! */ .getIngressDomain();
                } else {
                    v4 = null;
                }
                tenantDomain = v4;
                var6_9 = tenantDomain;
                return (var6_9 == null || StringsKt.isBlank((CharSequence)var6_9) != false) == false ? tenantDomain : null;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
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
                final /* synthetic */ ALBDomainServiceImpl this$0;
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
                var4_7 = (ALBDomainServiceImpl)$continuation.L$0;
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
        var7_3 = $completion;
        if ((var7_3.label & -2147483648) != 0) {
            var7_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ ALBDomainServiceImpl this$0;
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
        var8_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.getTenantDomain((Tenant)tenant, (Continuation<? super String>)$continuation);
                if (v0 == var8_5) {
                    return var8_5;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (ALBDomainServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                tenantDomain = (String)v0;
                $continuation.L$0 = this;
                $continuation.L$1 = tenantDomain;
                $continuation.label = 2;
                v1 = this.getOptimalHostDomain((Continuation<? super String>)$continuation);
                if (v1 == var8_5) {
                    return var8_5;
                }
                ** GOTO lbl35
            }
            case 2: {
                tenantDomain = (String)$continuation.L$1;
                this = (ALBDomainServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl35:
                // 2 sources

                optimalDomain = (String)v1;
                $continuation.L$0 = tenantDomain;
                $continuation.L$1 = optimalDomain;
                $continuation.label = 3;
                v2 = this.getFallbackHostDomain((Continuation<? super String>)$continuation);
                if (v2 == var8_5) {
                    return var8_5;
                }
                ** GOTO lbl48
            }
            case 3: {
                optimalDomain = (String)$continuation.L$1;
                tenantDomain = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl48:
                // 2 sources

                fallbackHostDomain = (String)v2;
                if (tenantDomain == null) {
                    return new DomainHelper.OptimalAndFallbackDomain(optimalDomain, fallbackHostDomain);
                }
                return Intrinsics.areEqual((Object)tenantDomain, (Object)optimalDomain) == false ? new DomainHelper.OptimalAndFallbackDomain(tenantDomain, optimalDomain) : new DomainHelper.OptimalAndFallbackDomain(tenantDomain, fallbackHostDomain);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override
    @Nullable
    public Object getControlPlaneDomain(@NotNull Continuation<? super String> $completion) {
        return this.getOptimalHostDomain($completion);
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object getStaticDomainForTenant(@NotNull String var1_1, @NotNull Continuation<? super String> $completion) {
        if (!($completion instanceof getStaticDomainForTenant.1)) ** GOTO lbl-1000
        var7_3 = $completion;
        if ((var7_3.label & -2147483648) != 0) {
            var7_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ ALBDomainServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getStaticDomainForTenant(null, (Continuation<? super String>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var8_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = ingressDomain;
                $continuation.label = 1;
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Continuation)$continuation);
                if (v0 == var8_5) {
                    return var8_5;
                }
                ** GOTO lbl22
            }
            case 1: {
                ingressDomain = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                if (Intrinsics.areEqual((Object)(domainConfig = (DomainConfig)v0).getDomainSetUpOption(), (Object)"CLOUDFLARE") && StringsKt.isBlank((CharSequence)domainConfig.getPrimaryDomainName()) == false) {
                    return ingressDomain;
                }
                hubPrimaryDomainName = domainConfig.getHubPrimaryDomainName();
                if (StringsKt.isBlank((CharSequence)hubPrimaryDomainName) == false) {
                    return hubPrimaryDomainName;
                }
                fallbackDomainName = domainConfig.getFallbackDomainName();
                return StringsKt.contains$default((CharSequence)fallbackDomainName, (CharSequence)"cloudfront.net", (boolean)false, (int)2, null) != false ? fallbackDomainName : var1_1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

