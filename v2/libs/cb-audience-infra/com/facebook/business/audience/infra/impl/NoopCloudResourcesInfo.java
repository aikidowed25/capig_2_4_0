/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.audience.infra.CloudResourcesInfo
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.NotImplementedError
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.audience.infra.impl;

import com.facebook.business.audience.infra.CloudResourcesInfo;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0006\u001a\u00020\u0004H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0016\u00a8\u0006\t"}, d2={"Lcom/facebook/business/audience/infra/impl/NoopCloudResourcesInfo;", "Lcom/facebook/business/audience/infra/CloudResourcesInfo;", "()V", "getAudienceDeliveryStreamName", "", "getDatabaseLocation", "getDatabaseName", "getTableLocation", "tableName", "signals.cloudbridge.v2.libs.cb-audience-infra.jar-java17"})
public final class NoopCloudResourcesInfo
implements CloudResourcesInfo {
    @Inject
    public NoopCloudResourcesInfo() {
    }

    @NotNull
    public String getAudienceDeliveryStreamName() {
        throw new NotImplementedError("Method not implemented");
    }

    @NotNull
    public String getDatabaseName() {
        throw new NotImplementedError("Method not implemented");
    }

    @NotNull
    public String getDatabaseLocation() {
        throw new NotImplementedError("Method not implemented");
    }

    @NotNull
    public String getTableLocation(@NotNull String tableName) {
        Intrinsics.checkNotNullParameter((Object)tableName, (String)"tableName");
        throw new NotImplementedError("Method not implemented");
    }
}

