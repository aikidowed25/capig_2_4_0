/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.datamodels.tenant.Tenant
 *  com.facebook.business.cloudbridge.diagnostic.DiagnosticResultStatus
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.notification.Notification
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSeverity
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.web.diagnostic.rules.tenant;

import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import com.facebook.business.cloudbridge.diagnostic.DiagnosticResultStatus;
import com.facebook.business.cloudbridge.domainmanagement.DomainHelper;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.hub.k8s.certificates.DomainHandler;
import com.facebook.business.cloudbridge.hub.web.diagnostic.HubTenantDiagnosticRule;
import com.facebook.business.cloudbridge.hub.web.diagnostic.rules.tenant.HubTenant1PDomainSetupRule;
import com.facebook.business.cloudbridge.notification.Notification;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSeverity;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0016H\u0096@\u00a2\u0006\u0002\u0010\u0019R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00108TX\u0094\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012\u00a8\u0006\u001a"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/diagnostic/rules/tenant/HubTenant1PDomainSetupRule;", "Lcom/facebook/business/cloudbridge/hub/web/diagnostic/HubTenantDiagnosticRule;", "domainHandler", "Lcom/facebook/business/cloudbridge/hub/k8s/certificates/DomainHandler;", "domainHelper", "Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper;", "flags", "Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;", "(Lcom/facebook/business/cloudbridge/hub/k8s/certificates/DomainHandler;Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper;Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;)V", "getDomainHandler", "()Lcom/facebook/business/cloudbridge/hub/k8s/certificates/DomainHandler;", "getDomainHelper", "()Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper;", "getFlags", "()Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;", "severity", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSeverity;", "getSeverity", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSeverity;", "getNotification", "Lcom/facebook/business/cloudbridge/notification/Notification;", "tenant", "Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;", "run", "Lcom/facebook/business/cloudbridge/diagnostic/DiagnosticResultStatus;", "(Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
@SourceDebugExtension(value={"SMAP\nHubTenant1PDomainSetupRule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HubTenant1PDomainSetupRule.kt\ncom/facebook/business/cloudbridge/hub/web/diagnostic/rules/tenant/HubTenant1PDomainSetupRule\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,57:1\n1#2:58\n*E\n"})
public final class HubTenant1PDomainSetupRule
extends HubTenantDiagnosticRule {
    @NotNull
    private final DomainHandler domainHandler;
    @NotNull
    private final DomainHelper domainHelper;
    @NotNull
    private final CloudbridgeFlags flags;

    @Inject
    public HubTenant1PDomainSetupRule(@NotNull DomainHandler domainHandler, @NotNull DomainHelper domainHelper, @NotNull CloudbridgeFlags flags) {
        Intrinsics.checkNotNullParameter((Object)domainHandler, (String)"domainHandler");
        Intrinsics.checkNotNullParameter((Object)domainHelper, (String)"domainHelper");
        Intrinsics.checkNotNullParameter((Object)flags, (String)"flags");
        this.domainHandler = domainHandler;
        this.domainHelper = domainHelper;
        this.flags = flags;
    }

    @NotNull
    public final DomainHandler getDomainHandler() {
        return this.domainHandler;
    }

    @NotNull
    public final DomainHelper getDomainHelper() {
        return this.domainHelper;
    }

    @NotNull
    public final CloudbridgeFlags getFlags() {
        return this.flags;
    }

    @Override
    @NotNull
    protected NotificationSeverity getSeverity() {
        return NotificationSeverity.WARNING;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object run(@NotNull Tenant var1_1, @NotNull Continuation<? super DiagnosticResultStatus> $completion) {
        if (!($completion instanceof run.1)) ** GOTO lbl-1000
        var10_3 = $completion;
        if ((var10_3.label & -2147483648) != 0) {
            var10_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                int I$0;
                /* synthetic */ Object result;
                final /* synthetic */ HubTenant1PDomainSetupRule this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.run(null, (Continuation<? super DiagnosticResultStatus>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var11_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = Reflection.getOrCreateKotlinClass(this.getClass()).getSimpleName();
                if (v0 == null) ** GOTO lbl-1000
                it = v0;
                $i$a$-let-HubTenant1PDomainSetupRule$run$diagnosticEnabled$1 = false;
                $continuation.L$0 = this;
                $continuation.L$1 = tenant;
                $continuation.L$2 = it;
                $continuation.label = 1;
                v1 = this.flags.get("diagnostic", (Continuation)$continuation);
                if (v1 == var11_5) {
                    return var11_5;
                }
                ** GOTO lbl31
            }
            case 1: {
                $i$a$-let-HubTenant1PDomainSetupRule$run$diagnosticEnabled$1 = false;
                it = (String)$continuation.L$2;
                tenant = (Tenant)$continuation.L$1;
                this = (HubTenant1PDomainSetupRule)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl31:
                // 2 sources

                v2 = ((CloudbridgeFlagSet)v1).getBool(it);
                v0 = v2;
                if (v2 != null) {
                    v3 = v0.booleanValue();
                } else lbl-1000:
                // 2 sources

                {
                    v3 = diagnosticEnabled = false;
                }
                if (!diagnosticEnabled) {
                    return DiagnosticResultStatus.SKIP;
                }
                $continuation.L$0 = this;
                $continuation.L$1 = tenant;
                $continuation.L$2 = null;
                $continuation.label = 2;
                v4 = this.domainHelper.getInstanceDomain((Continuation)$continuation);
                if (v4 == var11_5) {
                    return var11_5;
                }
                ** GOTO lbl53
            }
            case 2: {
                tenant = (Tenant)$continuation.L$1;
                this = (HubTenant1PDomainSetupRule)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl53:
                // 2 sources

                v5 = hasAgencyDomain = v4 != null;
                if (!hasAgencyDomain) {
                    return DiagnosticResultStatus.SKIP;
                }
                var6_11 = tenant.getIngressDomains();
                has1PDomain = (var6_11 == null || var6_11.isEmpty() != false) == false ? 1 : 0;
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.I$0 = has1PDomain;
                $continuation.label = 3;
                v6 = this.domainHandler.isTenantDomainActive(tenant, (Continuation<? super Boolean>)$continuation);
                if (v6 == var11_5) {
                    return var11_5;
                }
                ** GOTO lbl70
            }
            case 3: {
                has1PDomain = $continuation.I$0;
                ResultKt.throwOnFailure((Object)$result);
                v6 = $result;
lbl70:
                // 2 sources

                v7 = (Boolean)v6;
                if (v7 == null) {
                    return DiagnosticResultStatus.SKIP;
                }
                is1PDomainActive = v7;
                return has1PDomain != 0 && is1PDomainActive != false ? DiagnosticResultStatus.PASS : DiagnosticResultStatus.FAIL;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override
    @NotNull
    public Notification getNotification(@NotNull Tenant tenant) {
        Intrinsics.checkNotNullParameter((Object)tenant, (String)"tenant");
        Notification notification = super.getNotification(tenant);
        notification.setAdditionalData(MapsKt.mapOf((Pair)TuplesKt.to((Object)"tenant_name", (Object)tenant.getName())));
        return notification;
    }
}

