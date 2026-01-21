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
package com.facebook.business.audience.consumer.client;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J5\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0017\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u0018\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f\u00a8\u0006\u0019"}, d2={"Lcom/facebook/business/audience/consumer/client/DfcaApiError;", "", "code", "", "message", "", "type", "fbtrace_id", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCode", "()I", "getFbtrace_id", "()Ljava/lang/String;", "getMessage", "getType", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "signals.cloudbridge.v2.audience.jar-java17"})
public final class DfcaApiError {
    private final int code;
    @NotNull
    private final String message;
    @Nullable
    private final String type;
    @Nullable
    private final String fbtrace_id;

    public DfcaApiError(int code, @NotNull String message, @Nullable String type, @Nullable String fbtrace_id) {
        Intrinsics.checkNotNullParameter((Object)message, (String)"message");
        this.code = code;
        this.message = message;
        this.type = type;
        this.fbtrace_id = fbtrace_id;
    }

    public /* synthetic */ DfcaApiError(int n, String string, String string2, String string3, int n2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n2 & 4) != 0) {
            string2 = null;
        }
        if ((n2 & 8) != 0) {
            string3 = null;
        }
        this(n, string, string2, string3);
    }

    public final int getCode() {
        return this.code;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    @Nullable
    public final String getFbtrace_id() {
        return this.fbtrace_id;
    }

    public final int component1() {
        return this.code;
    }

    @NotNull
    public final String component2() {
        return this.message;
    }

    @Nullable
    public final String component3() {
        return this.type;
    }

    @Nullable
    public final String component4() {
        return this.fbtrace_id;
    }

    @NotNull
    public final DfcaApiError copy(int code, @NotNull String message, @Nullable String type, @Nullable String fbtrace_id) {
        Intrinsics.checkNotNullParameter((Object)message, (String)"message");
        return new DfcaApiError(code, message, type, fbtrace_id);
    }

    public static /* synthetic */ DfcaApiError copy$default(DfcaApiError dfcaApiError, int n, String string, String string2, String string3, int n2, Object object) {
        if ((n2 & 1) != 0) {
            n = dfcaApiError.code;
        }
        if ((n2 & 2) != 0) {
            string = dfcaApiError.message;
        }
        if ((n2 & 4) != 0) {
            string2 = dfcaApiError.type;
        }
        if ((n2 & 8) != 0) {
            string3 = dfcaApiError.fbtrace_id;
        }
        return dfcaApiError.copy(n, string, string2, string3);
    }

    @NotNull
    public String toString() {
        return "DfcaApiError(code=" + this.code + ", message=" + this.message + ", type=" + this.type + ", fbtrace_id=" + this.fbtrace_id + ")";
    }

    public int hashCode() {
        int result = Integer.hashCode(this.code);
        result = result * 31 + this.message.hashCode();
        result = result * 31 + (this.type == null ? 0 : this.type.hashCode());
        result = result * 31 + (this.fbtrace_id == null ? 0 : this.fbtrace_id.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DfcaApiError)) {
            return false;
        }
        DfcaApiError dfcaApiError = (DfcaApiError)other;
        if (this.code != dfcaApiError.code) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.message, (Object)dfcaApiError.message)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.type, (Object)dfcaApiError.type)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.fbtrace_id, (Object)dfcaApiError.fbtrace_id);
    }
}

