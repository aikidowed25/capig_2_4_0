/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.datamodel.tenant.TenantUsage
 *  com.facebook.business.cloudbridge.datamodel.tenant.TenantUsageByTraffic
 *  com.facebook.business.cloudbridge.datamodels.tenant.Tenant
 *  com.facebook.business.cloudbridge.datamodels.tenant.TenantIngressDomain
 *  com.facebook.business.cloudbridge.storage.config.TenantAwareConfigDao
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.controlplane.account.tenant;

import com.facebook.business.cloudbridge.controlplane.account.tenant.TenantManager;
import com.facebook.business.cloudbridge.controlplane.account.tenant.TenantUsageConfig;
import com.facebook.business.cloudbridge.controlplane.account.tenant.TenantUsageUtils;
import com.facebook.business.cloudbridge.datamodel.tenant.TenantUsage;
import com.facebook.business.cloudbridge.datamodel.tenant.TenantUsageByTraffic;
import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import com.facebook.business.cloudbridge.datamodels.tenant.TenantIngressDomain;
import com.facebook.business.cloudbridge.storage.config.TenantAwareConfigDao;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0082@\u00a2\u0006\u0002\u0010\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010\u000bJ\u0016\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\nH\u0082@\u00a2\u0006\u0002\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/tenant/TenantUsageUtils;", "", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/TenantAwareConfigDao;", "tenantManager", "Lcom/facebook/business/cloudbridge/controlplane/account/tenant/TenantManager;", "(Lcom/facebook/business/cloudbridge/storage/config/TenantAwareConfigDao;Lcom/facebook/business/cloudbridge/controlplane/account/tenant/TenantManager;)V", "checkIfSubdomainIsSetup", "", "tenantId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTenantUsage", "Lcom/facebook/business/cloudbridge/datamodel/tenant/TenantUsage;", "getTotalPipelineSourceUsage", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
public final class TenantUsageUtils {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final TenantAwareConfigDao configDao;
    @NotNull
    private final TenantManager tenantManager;
    public static final int tenantUsageDurationInHours = 24;

    @Inject
    public TenantUsageUtils(@NotNull TenantAwareConfigDao configDao, @NotNull TenantManager tenantManager) {
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)tenantManager, (String)"tenantManager");
        this.configDao = configDao;
        this.tenantManager = tenantManager;
    }

    @Nullable
    public final Object getTenantUsage(@NotNull String tenantId, @NotNull Continuation<? super TenantUsage> $completion) {
        return this.getTotalPipelineSourceUsage(tenantId, $completion);
    }

    /*
     * Unable to fully structure code
     */
    private final Object getTotalPipelineSourceUsage(String var1_1, Continuation<? super TenantUsage> $completion) {
        if (!($completion instanceof getTotalPipelineSourceUsage.1)) ** GOTO lbl-1000
        var14_3 = $completion;
        if ((var14_3.label & -2147483648) != 0) {
            var14_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ TenantUsageUtils this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return TenantUsageUtils.access$getTotalPipelineSourceUsage(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var15_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.label = 1;
                v0 = this.configDao.forTenant(tenantId).readConfig(Reflection.getOrCreateKotlinClass(TenantUsageConfig.class), (Continuation)$continuation);
                if (v0 == var15_5) {
                    return var15_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                tenantId = (String)$continuation.L$1;
                this = (TenantUsageUtils)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                tenantUsageConfig = (TenantUsageConfig)v0;
                $continuation.L$0 = tenantUsageConfig;
                $continuation.L$1 = null;
                $continuation.label = 2;
                v1 = this.checkIfSubdomainIsSetup(tenantId, (Continuation<? super Boolean>)$continuation);
                if (v1 == var15_5) {
                    return var15_5;
                }
                ** GOTO lbl36
            }
            case 2: {
                tenantUsageConfig = (TenantUsageConfig)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl36:
                // 2 sources

                isSubdomainSetup = (Boolean)v1;
                var5_8 = tenantUsageConfig.getSourceIds();
                var6_9 = tenantUsageConfig.getTotalDataSources();
                var7_10 = tenantUsageConfig.getTotalActivePipelineCount();
                var8_11 = tenantUsageConfig.getTotalPipelineCount();
                var10_12 = tenantUsageConfig.getEventReceivedCount();
                var12_13 = tenantUsageConfig.getTotalActiveSourceCount();
                var9_14 = new TenantUsageByTraffic(var12_13, var10_12, false, 0, null, 28, null);
                return new TenantUsage(var6_9, var5_8, 0, 0, var9_14, var7_10, var8_11, isSubdomainSetup != false, 12, null);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object checkIfSubdomainIsSetup(String var1_1, Continuation<? super Boolean> $completion) {
        if (!($completion instanceof checkIfSubdomainIsSetup.1)) ** GOTO lbl-1000
        var7_3 = $completion;
        if ((var7_3.label & -2147483648) != 0) {
            var7_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ TenantUsageUtils this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return TenantUsageUtils.access$checkIfSubdomainIsSetup(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var8_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.tenantManager.getRawTenant((String)tenantId, (Continuation<? super Tenant>)$continuation);
                ** if (v0 != var8_5) goto lbl18
lbl17:
                // 1 sources

                return var8_5;
lbl18:
                // 1 sources

                ** GOTO lbl24
            }
            case 1: {
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl24:
                    // 2 sources

                    tenant = (Tenant)v0;
                    var5_8 = tenant.getIngressDomains();
                    Intrinsics.checkNotNullExpressionValue((Object)var5_8, (String)"getIngressDomains(...)");
                    v1 = (TenantIngressDomain)CollectionsKt.firstOrNull((List)var5_8);
                    var4_9 = v1 != null ? v1.getIngressDomain() : null;
                    var3_7 = (var4_9 == null || StringsKt.isBlank((CharSequence)var4_9) != false) == false;
                }
                catch (Exception var4_10) {
                    var3_7 = false;
                }
                return Boxing.boxBoolean((boolean)(var3_7 != false));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ Object access$getTotalPipelineSourceUsage(TenantUsageUtils $this, String tenantId, Continuation $completion) {
        return $this.getTotalPipelineSourceUsage(tenantId, (Continuation<? super TenantUsage>)$completion);
    }

    public static final /* synthetic */ Object access$checkIfSubdomainIsSetup(TenantUsageUtils $this, String tenantId, Continuation $completion) {
        return $this.checkIfSubdomainIsSetup(tenantId, (Continuation<? super Boolean>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/tenant/TenantUsageUtils$Companion;", "", "()V", "tenantUsageDurationInHours", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

