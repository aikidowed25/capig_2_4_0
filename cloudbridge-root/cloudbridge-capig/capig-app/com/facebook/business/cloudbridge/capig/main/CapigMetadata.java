/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.main;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0005H\u00c6\u0003J1\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0017\u001a\u00020\u0005H\u00d6\u0001J\b\u0010\u0018\u001a\u00020\u0003H\u0016R\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r\u00a8\u0006\u0019"}, d2={"Lcom/facebook/business/cloudbridge/capig/main/CapigMetadata;", "", "host", "", "port", "", "appSecret", "pipelineWorkerPoolSize", "(Ljava/lang/String;ILjava/lang/String;I)V", "getAppSecret", "()Ljava/lang/String;", "getHost", "getPipelineWorkerPoolSize", "()I", "getPort", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-app.jar-java17"})
public final class CapigMetadata {
    @NotNull
    private final String host;
    private final int port;
    @NotNull
    private final String appSecret;
    private final int pipelineWorkerPoolSize;

    public CapigMetadata(@NotNull String host, int port, @NotNull String appSecret, int pipelineWorkerPoolSize) {
        Intrinsics.checkNotNullParameter((Object)host, (String)"host");
        Intrinsics.checkNotNullParameter((Object)appSecret, (String)"appSecret");
        this.host = host;
        this.port = port;
        this.appSecret = appSecret;
        this.pipelineWorkerPoolSize = pipelineWorkerPoolSize;
    }

    @NotNull
    public final String getHost() {
        return this.host;
    }

    public final int getPort() {
        return this.port;
    }

    @NotNull
    public final String getAppSecret() {
        return this.appSecret;
    }

    public final int getPipelineWorkerPoolSize() {
        return this.pipelineWorkerPoolSize;
    }

    @NotNull
    public String toString() {
        return "CapigMetadata(host='" + this.host + "', port='" + this.port + "', pipelineWorkerPoolSize='" + this.pipelineWorkerPoolSize + "')";
    }

    @NotNull
    public final String component1() {
        return this.host;
    }

    public final int component2() {
        return this.port;
    }

    @NotNull
    public final String component3() {
        return this.appSecret;
    }

    public final int component4() {
        return this.pipelineWorkerPoolSize;
    }

    @NotNull
    public final CapigMetadata copy(@NotNull String host, int port, @NotNull String appSecret, int pipelineWorkerPoolSize) {
        Intrinsics.checkNotNullParameter((Object)host, (String)"host");
        Intrinsics.checkNotNullParameter((Object)appSecret, (String)"appSecret");
        return new CapigMetadata(host, port, appSecret, pipelineWorkerPoolSize);
    }

    public static /* synthetic */ CapigMetadata copy$default(CapigMetadata capigMetadata, String string, int n, String string2, int n2, int n3, Object object) {
        if ((n3 & 1) != 0) {
            string = capigMetadata.host;
        }
        if ((n3 & 2) != 0) {
            n = capigMetadata.port;
        }
        if ((n3 & 4) != 0) {
            string2 = capigMetadata.appSecret;
        }
        if ((n3 & 8) != 0) {
            n2 = capigMetadata.pipelineWorkerPoolSize;
        }
        return capigMetadata.copy(string, n, string2, n2);
    }

    public int hashCode() {
        int result = this.host.hashCode();
        result = result * 31 + Integer.hashCode(this.port);
        result = result * 31 + this.appSecret.hashCode();
        result = result * 31 + Integer.hashCode(this.pipelineWorkerPoolSize);
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CapigMetadata)) {
            return false;
        }
        CapigMetadata capigMetadata = (CapigMetadata)other;
        if (!Intrinsics.areEqual((Object)this.host, (Object)capigMetadata.host)) {
            return false;
        }
        if (this.port != capigMetadata.port) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.appSecret, (Object)capigMetadata.appSecret)) {
            return false;
        }
        return this.pipelineWorkerPoolSize == capigMetadata.pipelineWorkerPoolSize;
    }
}

