/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.infra.solutions.updates.impl.gcp;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/gcp/GCPUpdateGlobals;", "", "()V", "BUILDTOPIC_CONFIG_ENDPOINT", "", "getBUILDTOPIC_CONFIG_ENDPOINT", "()Ljava/lang/String;", "signals.cloudbridge.v2.libs.infra-solutions.jar-java17"})
public final class GCPUpdateGlobals {
    @NotNull
    public static final GCPUpdateGlobals INSTANCE = new GCPUpdateGlobals();
    @NotNull
    private static final String BUILDTOPIC_CONFIG_ENDPOINT = "https://storage.googleapis.com/capig-prod-public-release/cb-release-topics.json";

    private GCPUpdateGlobals() {
    }

    @NotNull
    public final String getBUILDTOPIC_CONFIG_ENDPOINT() {
        return BUILDTOPIC_CONFIG_ENDPOINT;
    }
}

