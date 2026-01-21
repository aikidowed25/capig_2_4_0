/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics;

import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.CapigNotificationDiagnosticRule;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0002J\u0014\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u0004H&\u00a8\u0006\u0006"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/CapigNotificationDiagnosticRuleRepository;", "T", "", "getRules", "", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/CapigNotificationDiagnosticRule;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public interface CapigNotificationDiagnosticRuleRepository<T> {
    @NotNull
    public List<CapigNotificationDiagnosticRule<T>> getRules();
}

