/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.datamodels.tenant.Tenant
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.openbridge;

import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0002\u0010\tJ\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0012\u001a\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u0005R\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0010\u0010\f\u001a\u0004\u0018\u00010\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010\u00a8\u0006\u0013"}, d2={"Lcom/facebook/business/cloudbridge/openbridge/CreateOBModel;", "", "tenant", "Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;", "owningInstanceId", "", "domain", "isSideLoading", "", "(Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;Ljava/lang/String;Ljava/lang/String;Z)V", "getDomain", "()Ljava/lang/String;", "fallbackDomain", "()Z", "getOwningInstanceId", "getTenant", "()Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;", "getFallbackDomain", "setFallbackDomain", "signals.cloudbridge.v2.libs.common.openbridge-client.jar-java17"})
public final class CreateOBModel {
    @NotNull
    private final Tenant tenant;
    @NotNull
    private final String owningInstanceId;
    @NotNull
    private final String domain;
    private final boolean isSideLoading;
    @Nullable
    private String fallbackDomain;

    public CreateOBModel(@NotNull Tenant tenant, @NotNull String owningInstanceId, @NotNull String domain, boolean isSideLoading) {
        Intrinsics.checkNotNullParameter((Object)tenant, (String)"tenant");
        Intrinsics.checkNotNullParameter((Object)owningInstanceId, (String)"owningInstanceId");
        Intrinsics.checkNotNullParameter((Object)domain, (String)"domain");
        this.tenant = tenant;
        this.owningInstanceId = owningInstanceId;
        this.domain = domain;
        this.isSideLoading = isSideLoading;
    }

    @NotNull
    public final Tenant getTenant() {
        return this.tenant;
    }

    @NotNull
    public final String getOwningInstanceId() {
        return this.owningInstanceId;
    }

    @NotNull
    public final String getDomain() {
        return this.domain;
    }

    public final boolean isSideLoading() {
        return this.isSideLoading;
    }

    @NotNull
    public final CreateOBModel setFallbackDomain(@Nullable String fallbackDomain) {
        this.fallbackDomain = fallbackDomain;
        return this;
    }

    @Nullable
    public final String getFallbackDomain() {
        return this.fallbackDomain;
    }
}

