/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.model;

import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.model.ZoneResult;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/model/ZoneResponse;", "", "success", "", "result", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/model/ZoneResult;", "(ZLcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/model/ZoneResult;)V", "getResult", "()Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/model/ZoneResult;", "getSuccess", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class ZoneResponse {
    private final boolean success;
    @Nullable
    private final ZoneResult result;

    public ZoneResponse(boolean success, @Nullable ZoneResult result2) {
        this.success = success;
        this.result = result2;
    }

    public /* synthetic */ ZoneResponse(boolean bl, ZoneResult zoneResult, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            bl = false;
        }
        if ((n & 2) != 0) {
            zoneResult = new ZoneResult(null, null, null, null, 15, null);
        }
        this(bl, zoneResult);
    }

    public final boolean getSuccess() {
        return this.success;
    }

    @Nullable
    public final ZoneResult getResult() {
        return this.result;
    }

    public final boolean component1() {
        return this.success;
    }

    @Nullable
    public final ZoneResult component2() {
        return this.result;
    }

    @NotNull
    public final ZoneResponse copy(boolean success, @Nullable ZoneResult result2) {
        return new ZoneResponse(success, result2);
    }

    public static /* synthetic */ ZoneResponse copy$default(ZoneResponse zoneResponse, boolean bl, ZoneResult zoneResult, int n, Object object) {
        if ((n & 1) != 0) {
            bl = zoneResponse.success;
        }
        if ((n & 2) != 0) {
            zoneResult = zoneResponse.result;
        }
        return zoneResponse.copy(bl, zoneResult);
    }

    @NotNull
    public String toString() {
        return "ZoneResponse(success=" + this.success + ", result=" + this.result + ")";
    }

    public int hashCode() {
        int result2 = Boolean.hashCode(this.success);
        result2 = result2 * 31 + (this.result == null ? 0 : this.result.hashCode());
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ZoneResponse)) {
            return false;
        }
        ZoneResponse zoneResponse = (ZoneResponse)other;
        if (this.success != zoneResponse.success) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.result, (Object)zoneResponse.result);
    }

    public ZoneResponse() {
        this(false, null, 3, null);
    }
}

