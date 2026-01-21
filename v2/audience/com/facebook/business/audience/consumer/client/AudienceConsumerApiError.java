/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.audience.consumer.client;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u0012\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0013"}, d2={"Lcom/facebook/business/audience/consumer/client/AudienceConsumerApiError;", "", "code", "", "message", "", "(ILjava/lang/String;)V", "getCode", "()I", "getMessage", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "signals.cloudbridge.v2.audience.jar-java17"})
public final class AudienceConsumerApiError {
    private final int code;
    @NotNull
    private final String message;

    public AudienceConsumerApiError(int code, @NotNull String message) {
        Intrinsics.checkNotNullParameter((Object)message, (String)"message");
        this.code = code;
        this.message = message;
    }

    public final int getCode() {
        return this.code;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    public final int component1() {
        return this.code;
    }

    @NotNull
    public final String component2() {
        return this.message;
    }

    @NotNull
    public final AudienceConsumerApiError copy(int code, @NotNull String message) {
        Intrinsics.checkNotNullParameter((Object)message, (String)"message");
        return new AudienceConsumerApiError(code, message);
    }

    public static /* synthetic */ AudienceConsumerApiError copy$default(AudienceConsumerApiError audienceConsumerApiError, int n, String string, int n2, Object object) {
        if ((n2 & 1) != 0) {
            n = audienceConsumerApiError.code;
        }
        if ((n2 & 2) != 0) {
            string = audienceConsumerApiError.message;
        }
        return audienceConsumerApiError.copy(n, string);
    }

    @NotNull
    public String toString() {
        return "AudienceConsumerApiError(code=" + this.code + ", message=" + this.message + ")";
    }

    public int hashCode() {
        int result = Integer.hashCode(this.code);
        result = result * 31 + this.message.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AudienceConsumerApiError)) {
            return false;
        }
        AudienceConsumerApiError audienceConsumerApiError = (AudienceConsumerApiError)other;
        if (this.code != audienceConsumerApiError.code) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.message, (Object)audienceConsumerApiError.message);
    }
}

