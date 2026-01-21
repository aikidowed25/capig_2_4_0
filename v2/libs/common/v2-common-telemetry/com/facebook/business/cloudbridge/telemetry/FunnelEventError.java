/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.telemetry;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\b\u0016\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u00a2\u0006\u0002\u0010\u0005B\u001d\b\u0016\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007\u00a2\u0006\u0002\u0010\tB\u001d\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0002\u0010\fJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\bH\u00c6\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\bH\u00c6\u0003J!\u0010\u0012\u001a\u00020\u00002\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\bH\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001J\t\u0010\u0018\u001a\u00020\bH\u00d6\u0001R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e\u00a8\u0006\u0019"}, d2={"Lcom/facebook/business/cloudbridge/telemetry/FunnelEventError;", "", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "(Ljava/lang/Exception;)V", "map", "", "", "(Ljava/util/Map;)V", "type", "message", "(Ljava/lang/String;Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "getType", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.common.v2-common-telemetry.jar-java17"})
public final class FunnelEventError {
    @Nullable
    private final String type;
    @Nullable
    private final String message;

    public FunnelEventError(@JsonProperty(value="type") @Nullable String type, @JsonProperty(value="message") @Nullable String message) {
        this.type = type;
        this.message = message;
    }

    public /* synthetic */ FunnelEventError(String string, String string2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            string = null;
        }
        if ((n & 2) != 0) {
            string2 = null;
        }
        this(string, string2);
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    @Nullable
    public final String getMessage() {
        return this.message;
    }

    public FunnelEventError(@NotNull Exception e) {
        Intrinsics.checkNotNullParameter((Object)e, (String)"e");
        this(e.getClass().getSimpleName(), e.getMessage());
    }

    public FunnelEventError(@NotNull Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, (String)"map");
        this(map.get("type"), map.get("message"));
    }

    @Nullable
    public final String component1() {
        return this.type;
    }

    @Nullable
    public final String component2() {
        return this.message;
    }

    @NotNull
    public final FunnelEventError copy(@JsonProperty(value="type") @Nullable String type, @JsonProperty(value="message") @Nullable String message) {
        return new FunnelEventError(type, message);
    }

    public static /* synthetic */ FunnelEventError copy$default(FunnelEventError funnelEventError, String string, String string2, int n, Object object) {
        if ((n & 1) != 0) {
            string = funnelEventError.type;
        }
        if ((n & 2) != 0) {
            string2 = funnelEventError.message;
        }
        return funnelEventError.copy(string, string2);
    }

    @NotNull
    public String toString() {
        return "FunnelEventError(type=" + this.type + ", message=" + this.message + ")";
    }

    public int hashCode() {
        int result = this.type == null ? 0 : this.type.hashCode();
        result = result * 31 + (this.message == null ? 0 : this.message.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FunnelEventError)) {
            return false;
        }
        FunnelEventError funnelEventError = (FunnelEventError)other;
        if (!Intrinsics.areEqual((Object)this.type, (Object)funnelEventError.type)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.message, (Object)funnelEventError.message);
    }

    public FunnelEventError() {
        this(null, null, 3, null);
    }
}

