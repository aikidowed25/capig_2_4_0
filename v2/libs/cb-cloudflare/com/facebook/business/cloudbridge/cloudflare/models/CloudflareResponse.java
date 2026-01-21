/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  okhttp3.Response
 *  okhttp3.ResponseBody
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.cloudflare.models;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u0012\u001a\u00020\u0005H\u00d6\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/cloudflare/models/CloudflareResponse;", "", "statusCode", "", "body", "", "(ILjava/lang/String;)V", "getBody", "()Ljava/lang/String;", "getStatusCode", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "Companion", "signals.cloudbridge.v2.libs.cb-cloudflare.jar-java17"})
public final class CloudflareResponse {
    @NotNull
    public static final Companion Companion = new Companion(null);
    private final int statusCode;
    @Nullable
    private final String body;

    public CloudflareResponse(int statusCode, @Nullable String body) {
        this.statusCode = statusCode;
        this.body = body;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    @Nullable
    public final String getBody() {
        return this.body;
    }

    public final int component1() {
        return this.statusCode;
    }

    @Nullable
    public final String component2() {
        return this.body;
    }

    @NotNull
    public final CloudflareResponse copy(int statusCode, @Nullable String body) {
        return new CloudflareResponse(statusCode, body);
    }

    public static /* synthetic */ CloudflareResponse copy$default(CloudflareResponse cloudflareResponse, int n, String string, int n2, Object object) {
        if ((n2 & 1) != 0) {
            n = cloudflareResponse.statusCode;
        }
        if ((n2 & 2) != 0) {
            string = cloudflareResponse.body;
        }
        return cloudflareResponse.copy(n, string);
    }

    @NotNull
    public String toString() {
        return "CloudflareResponse(statusCode=" + this.statusCode + ", body=" + this.body + ")";
    }

    public int hashCode() {
        int result = Integer.hashCode(this.statusCode);
        result = result * 31 + (this.body == null ? 0 : this.body.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CloudflareResponse)) {
            return false;
        }
        CloudflareResponse cloudflareResponse = (CloudflareResponse)other;
        if (this.statusCode != cloudflareResponse.statusCode) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.body, (Object)cloudflareResponse.body);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/cloudflare/models/CloudflareResponse$Companion;", "", "()V", "fromResponse", "Lcom/facebook/business/cloudbridge/cloudflare/models/CloudflareResponse;", "response", "Lokhttp3/Response;", "signals.cloudbridge.v2.libs.cb-cloudflare.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final CloudflareResponse fromResponse(@NotNull Response response) {
            Intrinsics.checkNotNullParameter((Object)response, (String)"response");
            ResponseBody responseBody = response.body();
            return new CloudflareResponse(response.code(), responseBody != null ? responseBody.string() : null);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

