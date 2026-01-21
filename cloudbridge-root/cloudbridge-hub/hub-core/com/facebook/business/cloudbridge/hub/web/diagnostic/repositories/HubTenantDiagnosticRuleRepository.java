/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.hub.web.diagnostic.repositories;

import com.facebook.business.cloudbridge.hub.web.diagnostic.HubTenantDiagnosticRule;
import com.facebook.business.cloudbridge.hub.web.diagnostic.rules.tenant.HubTenant1PDomainSetupRule;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/diagnostic/repositories/HubTenantDiagnosticRuleRepository;", "", "hubTenant1PDomainSetupRule", "Lcom/facebook/business/cloudbridge/hub/web/diagnostic/rules/tenant/HubTenant1PDomainSetupRule;", "(Lcom/facebook/business/cloudbridge/hub/web/diagnostic/rules/tenant/HubTenant1PDomainSetupRule;)V", "getRules", "", "Lcom/facebook/business/cloudbridge/hub/web/diagnostic/HubTenantDiagnosticRule;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class HubTenantDiagnosticRuleRepository {
    @NotNull
    private final HubTenant1PDomainSetupRule hubTenant1PDomainSetupRule;

    @Inject
    public HubTenantDiagnosticRuleRepository(@NotNull HubTenant1PDomainSetupRule hubTenant1PDomainSetupRule) {
        Intrinsics.checkNotNullParameter((Object)hubTenant1PDomainSetupRule, (String)"hubTenant1PDomainSetupRule");
        this.hubTenant1PDomainSetupRule = hubTenant1PDomainSetupRule;
    }

    @NotNull
    public final List<HubTenantDiagnosticRule> getRules() {
        return CollectionsKt.listOf((Object)this.hubTenant1PDomainSetupRule);
    }
}

