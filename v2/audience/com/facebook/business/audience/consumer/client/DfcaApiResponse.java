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

import com.facebook.business.audience.consumer.client.DfcaApiError;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001d\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00018\u0000\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0006J\u0010\u0010\f\u001a\u0004\u0018\u00018\u0000H\u00c6\u0003\u00a2\u0006\u0002\u0010\nJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J,\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00018\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001\u00a2\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002H\u00d6\u0003J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0003\u001a\u0004\u0018\u00018\u0000\u00a2\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0017"}, d2={"Lcom/facebook/business/audience/consumer/client/DfcaApiResponse;", "T", "", "success", "error", "Lcom/facebook/business/audience/consumer/client/DfcaApiError;", "(Ljava/lang/Object;Lcom/facebook/business/audience/consumer/client/DfcaApiError;)V", "getError", "()Lcom/facebook/business/audience/consumer/client/DfcaApiError;", "getSuccess", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "component2", "copy", "(Ljava/lang/Object;Lcom/facebook/business/audience/consumer/client/DfcaApiError;)Lcom/facebook/business/audience/consumer/client/DfcaApiResponse;", "equals", "", "other", "hashCode", "", "toString", "", "signals.cloudbridge.v2.audience.jar-java17"})
public final class DfcaApiResponse<T> {
    @Nullable
    private final T success;
    @Nullable
    private final DfcaApiError error;

    public DfcaApiResponse(@Nullable T success, @Nullable DfcaApiError error) {
        this.success = success;
        this.error = error;
    }

    public /* synthetic */ DfcaApiResponse(Object object, DfcaApiError dfcaApiError, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            object = null;
        }
        if ((n & 2) != 0) {
            dfcaApiError = null;
        }
        this(object, dfcaApiError);
    }

    @Nullable
    public final T getSuccess() {
        return this.success;
    }

    @Nullable
    public final DfcaApiError getError() {
        return this.error;
    }

    @Nullable
    public final T component1() {
        return this.success;
    }

    @Nullable
    public final DfcaApiError component2() {
        return this.error;
    }

    @NotNull
    public final DfcaApiResponse<T> copy(@Nullable T success, @Nullable DfcaApiError error) {
        return new DfcaApiResponse<T>(success, error);
    }

    public static /* synthetic */ DfcaApiResponse copy$default(DfcaApiResponse dfcaApiResponse, Object object, DfcaApiError dfcaApiError, int n, Object object2) {
        if ((n & 1) != 0) {
            object = dfcaApiResponse.success;
        }
        if ((n & 2) != 0) {
            dfcaApiError = dfcaApiResponse.error;
        }
        return dfcaApiResponse.copy(object, dfcaApiError);
    }

    @NotNull
    public String toString() {
        return "DfcaApiResponse(success=" + this.success + ", error=" + this.error + ")";
    }

    public int hashCode() {
        int result = this.success == null ? 0 : this.success.hashCode();
        result = result * 31 + (this.error == null ? 0 : this.error.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DfcaApiResponse)) {
            return false;
        }
        DfcaApiResponse dfcaApiResponse = (DfcaApiResponse)other;
        if (!Intrinsics.areEqual(this.success, dfcaApiResponse.success)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.error, (Object)dfcaApiResponse.error);
    }

    public DfcaApiResponse() {
        this(null, null, 3, null);
    }
}

