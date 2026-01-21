/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.web.error.IllegalArgumentSGException
 *  com.facebook.business.cloudbridge.commons.web.error.NotFoundSGException
 *  com.facebook.business.cloudbridge.controlplane.account.tenant.TenantStatus
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.datamodels.tenant.Tenant
 *  graphql.schema.DataFetchingEnvironment
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.controlplane.account.tenant;

import com.facebook.business.cloudbridge.commons.web.error.IllegalArgumentSGException;
import com.facebook.business.cloudbridge.commons.web.error.NotFoundSGException;
import com.facebook.business.cloudbridge.controlplane.account.tenant.TenantHelper;
import com.facebook.business.cloudbridge.controlplane.account.tenant.TenantStatus;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import graphql.schema.DataFetchingEnvironment;
import java.io.Serializable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0086@\u00a2\u0006\u0002\u0010\tJ \u0010\n\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0086@\u00a2\u0006\u0002\u0010\tJ\u001e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\bH\u0086@\u00a2\u0006\u0002\u0010\u000eJ\u000e\u0010\u000f\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\r\u00a8\u0006\u0010"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/tenant/TenantHelper;", "", "()V", "getActiveTenantFromDB", "Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;", "tenantId", "", "tenantDbDao", "Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTenantFromDB", "getTenantFromEnv", "env", "Lgraphql/schema/DataFetchingEnvironment;", "(Lgraphql/schema/DataFetchingEnvironment;Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTenantIdFromEnv", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
public final class TenantHelper {
    @NotNull
    public static final TenantHelper INSTANCE = new TenantHelper();

    private TenantHelper() {
    }

    @NotNull
    public final String getTenantIdFromEnv(@NotNull DataFetchingEnvironment env) {
        Intrinsics.checkNotNullParameter((Object)env, (String)"env");
        String string = (String)env.getGraphQlContext().get((Object)"tenantId");
        if (string == null && (string = (String)env.getArgument("tenantId")) == null) {
            Object v;
            Map input;
            TenantHelper $this$getTenantIdFromEnv_u24lambda_u240 = this;
            boolean bl = false;
            Map map = input = (Map)env.getArgument("input");
            Object object = v = map != null ? map.get("tenantId") : null;
            String string2 = v instanceof String ? (String)v : null;
            string = string2;
            if (string2 == null) {
                throw new IllegalArgumentSGException("tenantId is missing from GraphQL context and arguments", null, 2, null);
            }
        }
        return string;
    }

    @Nullable
    public final Object getTenantFromEnv(@NotNull DataFetchingEnvironment env, @NotNull TenantDbDao tenantDbDao, @NotNull Continuation<? super Tenant> $completion) {
        String tenantId = this.getTenantIdFromEnv(env);
        return this.getActiveTenantFromDB(tenantId, tenantDbDao, $completion);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getTenantFromDB(@Nullable String var1_1, @NotNull TenantDbDao var2_2, @NotNull Continuation<? super Tenant> $completion) {
        if (!($completion instanceof getTenantFromDB.1)) ** GOTO lbl-1000
        var6_4 = $completion;
        if ((var6_4.label & -2147483648) != 0) {
            var6_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ TenantHelper this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getTenantFromDB(null, null, (Continuation<? super Tenant>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var7_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var4_7 = tenantId;
                if (var4_7 == null || StringsKt.isBlank((CharSequence)var4_7) != false) {
                    throw new IllegalArgumentSGException("tenantId cannot be null or blank", null, 2, null);
                }
                $continuation.L$0 = tenantId;
                $continuation.label = 1;
                v0 = tenantDbDao.getById((Serializable)tenantId, (Continuation)$continuation);
                if (v0 == var7_6) {
                    return var7_6;
                }
                ** GOTO lbl25
            }
            case 1: {
                tenantId = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl25:
                // 2 sources

                v1 = (Tenant)v0;
                if (v1 == null) {
                    throw new NotFoundSGException("No tenant found for id: " + tenantId, null, 2, null);
                }
                return v1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getActiveTenantFromDB(@Nullable String var1_1, @NotNull TenantDbDao var2_2, @NotNull Continuation<? super Tenant> $completion) {
        if (!($completion instanceof getActiveTenantFromDB.1)) ** GOTO lbl-1000
        var6_4 = $completion;
        if ((var6_4.label & -2147483648) != 0) {
            var6_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ TenantHelper this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getActiveTenantFromDB(null, null, (Continuation<? super Tenant>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var7_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.getTenantFromDB((String)tenantId, (TenantDbDao)tenantDbDao, (Continuation<? super Tenant>)$continuation);
                if (v0 == var7_6) {
                    return var7_6;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                if ((tenant = (Tenant)v0).getStatus() != TenantStatus.ACTIVE.status) {
                    throw new IllegalStateException("Tenant " + tenant + " is not active");
                }
                return tenant;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

