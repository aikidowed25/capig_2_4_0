/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.hub.k8s.certificates;

import com.facebook.business.cloudbridge.hub.k8s.certificates.NativelySupportedDomainsService;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/hub/k8s/certificates/NoOpNativelySupportedDomainsService;", "Lcom/facebook/business/cloudbridge/hub/k8s/certificates/NativelySupportedDomainsService;", "()V", "getAddedDomains", "", "", "getDefaultDomain", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class NoOpNativelySupportedDomainsService
implements NativelySupportedDomainsService {
    @Inject
    public NoOpNativelySupportedDomainsService() {
    }

    @Override
    @NotNull
    public String getDefaultDomain() {
        return "";
    }

    @Override
    @NotNull
    public List<String> getAddedDomains() {
        return CollectionsKt.emptyList();
    }
}

