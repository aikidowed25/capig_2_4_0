/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.datamodels.tenant.Tenant
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DomainConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DomainSetupTypeDTO
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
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
package com.facebook.business.cloudbridge.domainmanagement.noop;

import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import com.facebook.business.cloudbridge.domainmanagement.DomainHelper;
import com.facebook.business.cloudbridge.domainmanagement.noop.NoOpDomainHelper;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DomainConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DomainSetupTypeDTO;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0007\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\tJ\u000e\u0010\n\u001a\u00020\u000bH\u0096@\u00a2\u0006\u0002\u0010\tJ\u000e\u0010\f\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\tJ\u0010\u0010\r\u001a\u0004\u0018\u00010\bH\u0096@\u00a2\u0006\u0002\u0010\tJ\u0018\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0096@\u00a2\u0006\u0002\u0010\u0012J\u000e\u0010\u0013\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\tJ\u0016\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\u0016J\u001a\u0010\u0017\u001a\u0004\u0018\u00010\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0096@\u00a2\u0006\u0002\u0010\u0012J\u001a\u0010\u0018\u001a\u0004\u0018\u00010\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\bH\u0096@\u00a2\u0006\u0002\u0010\u0016J\u000e\u0010\u001a\u001a\u00020\u001bH\u0096@\u00a2\u0006\u0002\u0010\tJ\u000e\u0010\u001c\u001a\u00020\u001bH\u0096@\u00a2\u0006\u0002\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u001d"}, d2={"Lcom/facebook/business/cloudbridge/domainmanagement/noop/NoOpDomainHelper;", "Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "(Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;)V", "getConfigDao", "()Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "getControlPlaneDomain", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDomainSetupType", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DomainSetupTypeDTO;", "getFallbackHostDomain", "getInstanceDomain", "getOptimalAndFallbackDomain", "Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper$OptimalAndFallbackDomain;", "tenant", "Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;", "(Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getOptimalHostDomain", "getStaticDomainForTenant", "ingressDomain", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTenantDomain", "getTenantDomainFromId", "tenantId", "isCloudflareEnabled", "", "isDefaultDomainEnabled", "signals.cloudbridge.v2.libs.cb-domain-management.jar-java17"})
public final class NoOpDomainHelper
implements DomainHelper {
    @NotNull
    private final ConfigDao configDao;

    @Inject
    public NoOpDomainHelper(@NotNull ConfigDao configDao) {
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        this.configDao = configDao;
    }

    @NotNull
    public final ConfigDao getConfigDao() {
        return this.configDao;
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
                final /* synthetic */ NoOpDomainHelper this$0;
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

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object getOptimalHostDomain(@NotNull Continuation<? super String> $completion) {
        if (!($completion instanceof getOptimalHostDomain.1)) ** GOTO lbl-1000
        var6_2 = $completion;
        if ((var6_2.label & -2147483648) != 0) {
            var6_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ NoOpDomainHelper this$0;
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
        var7_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Continuation)$continuation);
                if (v0 == var7_4) {
                    return var7_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (NoOpDomainHelper)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                domainConfig = (DomainConfig)v0;
                primaryDomain = domainConfig.getPrimaryDomainName();
                domainStatus = domainConfig.getDomainManageStatus();
                if (StringsKt.isBlank((CharSequence)primaryDomain) == false && Intrinsics.areEqual((Object)domainStatus, (Object)"CERTIFICATE_BOUND_TO_LB")) {
                    return primaryDomain;
                }
                $continuation.L$0 = null;
                $continuation.label = 2;
                v1 = this.getFallbackHostDomain((Continuation<? super String>)$continuation);
                if (v1 == var7_4) {
                    return var7_4;
                }
                ** GOTO lbl36
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl36:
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
        var3_2 = $completion;
        if ((var3_2.label & -2147483648) != 0) {
            var3_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ NoOpDomainHelper this$0;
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
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Continuation)$continuation);
                if (v0 == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                return ((DomainConfig)v0).getFallbackDomainName();
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override
    @Nullable
    public Object getTenantDomain(@Nullable Tenant tenant, @NotNull Continuation<? super String> $completion) {
        return null;
    }

    @Override
    @Nullable
    public Object getTenantDomainFromId(@Nullable String tenantId, @NotNull Continuation<? super String> $completion) {
        return null;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object getOptimalAndFallbackDomain(@Nullable Tenant var1_1, @NotNull Continuation<? super DomainHelper.OptimalAndFallbackDomain> $completion) {
        if (!($completion instanceof getOptimalAndFallbackDomain.1)) ** GOTO lbl-1000
        var5_3 = $completion;
        if ((var5_3.label & -2147483648) != 0) {
            var5_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ NoOpDomainHelper this$0;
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
                v0 = this.getOptimalHostDomain((Continuation<? super String>)$continuation);
                if (v0 == var8_5) {
                    return var8_5;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (NoOpDomainHelper)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                var3_6 = (String)v0;
                $continuation.L$0 = var3_6;
                $continuation.label = 2;
                v1 = this.getFallbackHostDomain((Continuation<? super String>)$continuation);
                if (v1 == var8_5) {
                    return var8_5;
                }
                ** GOTO lbl33
            }
            case 2: {
                var3_6 = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl33:
                // 2 sources

                var6_7 = (String)v1;
                var7_8 = var3_6;
                return new DomainHelper.OptimalAndFallbackDomain(var7_8, var6_7);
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

