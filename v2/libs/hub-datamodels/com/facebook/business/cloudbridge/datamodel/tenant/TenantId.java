/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.apache.commons.lang3.RandomStringUtils
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.datamodel.tenant;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.lang3.RandomStringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0007\b\u0016\u00a2\u0006\u0002\u0010\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\u0002\u0010\u0005J\t\u0010\b\u001a\u00020\u0004H\u00c6\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0004H\u00c6\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0004H\u00d6\u0001R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\u0010"}, d2={"Lcom/facebook/business/cloudbridge/datamodel/tenant/TenantId;", "", "()V", "id", "", "(Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.hub-datamodels.jar-java17"})
public final class TenantId {
    @NotNull
    private final String id;

    public TenantId(@NotNull String id) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        this.id = id;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public TenantId() {
        String string = RandomStringUtils.secureStrong().nextAlphanumeric(8);
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"nextAlphanumeric(...)");
        this(string);
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final TenantId copy(@NotNull String id) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        return new TenantId(id);
    }

    public static /* synthetic */ TenantId copy$default(TenantId tenantId, String string, int n, Object object) {
        if ((n & 1) != 0) {
            string = tenantId.id;
        }
        return tenantId.copy(string);
    }

    @NotNull
    public String toString() {
        return "TenantId(id=" + this.id + ")";
    }

    public int hashCode() {
        return this.id.hashCode();
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TenantId)) {
            return false;
        }
        TenantId tenantId = (TenantId)other;
        return Intrinsics.areEqual((Object)this.id, (Object)tenantId.id);
    }
}

