/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.datamodels.tenant.Tenant
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DomainSetupTypeDTO
 *  kotlin.Metadata
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.domainmanagement;

import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DomainSetupTypeDTO;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u0000 \u00182\u00020\u0001:\u0002\u0018\u0019J\u000e\u0010\u0002\u001a\u00020\u0003H\u00a6@\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u0006H\u00a6@\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0007\u001a\u00020\u0003H\u00a6@\u00a2\u0006\u0002\u0010\u0004J\u0010\u0010\b\u001a\u0004\u0018\u00010\u0003H\u00a6@\u00a2\u0006\u0002\u0010\u0004J\u0018\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00a6@\u00a2\u0006\u0002\u0010\rJ\u000e\u0010\u000e\u001a\u00020\u0003H\u00a6@\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0003H\u00a6@\u00a2\u0006\u0002\u0010\u0011J\u001a\u0010\u0012\u001a\u0004\u0018\u00010\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00a6@\u00a2\u0006\u0002\u0010\rJ\u001a\u0010\u0013\u001a\u0004\u0018\u00010\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003H\u00a6@\u00a2\u0006\u0002\u0010\u0011J\u000e\u0010\u0015\u001a\u00020\u0016H\u00a6@\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0017\u001a\u00020\u0016H\u00a6@\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u001a"}, d2={"Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper;", "", "getControlPlaneDomain", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDomainSetupType", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DomainSetupTypeDTO;", "getFallbackHostDomain", "getInstanceDomain", "getOptimalAndFallbackDomain", "Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper$OptimalAndFallbackDomain;", "tenant", "Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;", "(Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getOptimalHostDomain", "getStaticDomainForTenant", "ingressDomain", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTenantDomain", "getTenantDomainFromId", "tenantId", "isCloudflareEnabled", "", "isDefaultDomainEnabled", "Companion", "OptimalAndFallbackDomain", "signals.cloudbridge.v2.libs.cb-domain-management.jar-java17"})
public interface DomainHelper {
    @NotNull
    public static final Companion Companion = com.facebook.business.cloudbridge.domainmanagement.DomainHelper$Companion.$$INSTANCE;
    @NotNull
    public static final String CERTIFICATE_BOUND_TO_LB_DOMAIN_STATUS = "CERTIFICATE_BOUND_TO_LB";
    @NotNull
    public static final String CERTIFICATE_BOUND_TO_LB_WITH_AUTO_RENEW_DOMAIN_STATUS = "CERTIFICATE_BOUND_TO_LB_WITH_AUTO_RENEW";

    @Nullable
    public Object getInstanceDomain(@NotNull Continuation<? super String> var1);

    @Nullable
    public Object isCloudflareEnabled(@NotNull Continuation<? super Boolean> var1);

    @Nullable
    public Object getDomainSetupType(@NotNull Continuation<? super DomainSetupTypeDTO> var1);

    @Nullable
    public Object isDefaultDomainEnabled(@NotNull Continuation<? super Boolean> var1);

    @Nullable
    public Object getOptimalHostDomain(@NotNull Continuation<? super String> var1);

    @Nullable
    public Object getFallbackHostDomain(@NotNull Continuation<? super String> var1);

    @Nullable
    public Object getTenantDomain(@Nullable Tenant var1, @NotNull Continuation<? super String> var2);

    @Nullable
    public Object getTenantDomainFromId(@Nullable String var1, @NotNull Continuation<? super String> var2);

    @Nullable
    public Object getOptimalAndFallbackDomain(@Nullable Tenant var1, @NotNull Continuation<? super OptimalAndFallbackDomain> var2);

    @Nullable
    public Object getControlPlaneDomain(@NotNull Continuation<? super String> var1);

    @Nullable
    public Object getStaticDomainForTenant(@NotNull String var1, @NotNull Continuation<? super String> var2);

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006"}, d2={"Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper$Companion;", "", "()V", "CERTIFICATE_BOUND_TO_LB_DOMAIN_STATUS", "", "CERTIFICATE_BOUND_TO_LB_WITH_AUTO_RENEW_DOMAIN_STATUS", "signals.cloudbridge.v2.libs.cb-domain-management.jar-java17"})
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE;
        @NotNull
        public static final String CERTIFICATE_BOUND_TO_LB_DOMAIN_STATUS = "CERTIFICATE_BOUND_TO_LB";
        @NotNull
        public static final String CERTIFICATE_BOUND_TO_LB_WITH_AUTO_RENEW_DOMAIN_STATUS = "CERTIFICATE_BOUND_TO_LB_WITH_AUTO_RENEW";

        private Companion() {
        }

        static {
            $$INSTANCE = new Companion();
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper$OptimalAndFallbackDomain;", "", "optimalDomain", "", "fallbackDomain", "(Ljava/lang/String;Ljava/lang/String;)V", "getFallbackDomain", "()Ljava/lang/String;", "getOptimalDomain", "signals.cloudbridge.v2.libs.cb-domain-management.jar-java17"})
    public static final class OptimalAndFallbackDomain {
        @NotNull
        private final String optimalDomain;
        @NotNull
        private final String fallbackDomain;

        public OptimalAndFallbackDomain(@NotNull String optimalDomain, @NotNull String fallbackDomain) {
            Intrinsics.checkNotNullParameter((Object)optimalDomain, (String)"optimalDomain");
            Intrinsics.checkNotNullParameter((Object)fallbackDomain, (String)"fallbackDomain");
            this.optimalDomain = optimalDomain;
            this.fallbackDomain = fallbackDomain;
        }

        @NotNull
        public final String getOptimalDomain() {
            return this.optimalDomain;
        }

        @NotNull
        public final String getFallbackDomain() {
            return this.fallbackDomain;
        }
    }
}

