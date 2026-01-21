/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.hub.web.diagnostic.repositories;

import com.facebook.business.cloudbridge.hub.web.diagnostic.HubSystemDiagnosticRule;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0002J\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a8\u0006\u0006"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/diagnostic/repositories/HubSystemDiagnosticRuleRepository;", "", "()V", "getRules", "", "Lcom/facebook/business/cloudbridge/hub/web/diagnostic/HubSystemDiagnosticRule;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class HubSystemDiagnosticRuleRepository {
    @Inject
    public HubSystemDiagnosticRuleRepository() {
    }

    @NotNull
    public final List<HubSystemDiagnosticRule> getRules() {
        return CollectionsKt.emptyList();
    }
}

