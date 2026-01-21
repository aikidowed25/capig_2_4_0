/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.data.autoscalelimits;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0002\u0010\u000bJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0011J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0011J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\tH\u00c6\u0003JT\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tH\u00c6\u0001\u00a2\u0006\u0002\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\"\u001a\u00020\u0003H\u00d6\u0001J\t\u0010#\u001a\u00020\tH\u00d6\u0001R\u0013\u0010\n\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016\u00a8\u0006$"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/autoscalelimits/EKSAutoscaleLimitsDTO;", "", "minimumInstances", "", "maximumInstances", "currentInstances", "", "statusCode", "message", "", "clusterName", "(Ljava/lang/Integer;Ljava/lang/Integer;[IILjava/lang/String;Ljava/lang/String;)V", "getClusterName", "()Ljava/lang/String;", "getCurrentInstances", "()[I", "getMaximumInstances", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMessage", "getMinimumInstances", "getStatusCode", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;[IILjava/lang/String;Ljava/lang/String;)Lcom/facebook/business/cloudbridge/hub/graphql/data/autoscalelimits/EKSAutoscaleLimitsDTO;", "equals", "", "other", "hashCode", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class EKSAutoscaleLimitsDTO {
    @Nullable
    private final Integer minimumInstances;
    @Nullable
    private final Integer maximumInstances;
    @Nullable
    private final int[] currentInstances;
    private final int statusCode;
    @Nullable
    private final String message;
    @Nullable
    private final String clusterName;

    public EKSAutoscaleLimitsDTO(@Nullable Integer minimumInstances, @Nullable Integer maximumInstances, @Nullable int[] currentInstances, int statusCode, @Nullable String message, @Nullable String clusterName) {
        this.minimumInstances = minimumInstances;
        this.maximumInstances = maximumInstances;
        this.currentInstances = currentInstances;
        this.statusCode = statusCode;
        this.message = message;
        this.clusterName = clusterName;
    }

    @Nullable
    public final Integer getMinimumInstances() {
        return this.minimumInstances;
    }

    @Nullable
    public final Integer getMaximumInstances() {
        return this.maximumInstances;
    }

    @Nullable
    public final int[] getCurrentInstances() {
        return this.currentInstances;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    @Nullable
    public final String getMessage() {
        return this.message;
    }

    @Nullable
    public final String getClusterName() {
        return this.clusterName;
    }

    @Nullable
    public final Integer component1() {
        return this.minimumInstances;
    }

    @Nullable
    public final Integer component2() {
        return this.maximumInstances;
    }

    @Nullable
    public final int[] component3() {
        return this.currentInstances;
    }

    public final int component4() {
        return this.statusCode;
    }

    @Nullable
    public final String component5() {
        return this.message;
    }

    @Nullable
    public final String component6() {
        return this.clusterName;
    }

    @NotNull
    public final EKSAutoscaleLimitsDTO copy(@Nullable Integer minimumInstances, @Nullable Integer maximumInstances, @Nullable int[] currentInstances, int statusCode, @Nullable String message, @Nullable String clusterName) {
        return new EKSAutoscaleLimitsDTO(minimumInstances, maximumInstances, currentInstances, statusCode, message, clusterName);
    }

    public static /* synthetic */ EKSAutoscaleLimitsDTO copy$default(EKSAutoscaleLimitsDTO eKSAutoscaleLimitsDTO, Integer n, Integer n2, int[] nArray, int n3, String string, String string2, int n4, Object object) {
        if ((n4 & 1) != 0) {
            n = eKSAutoscaleLimitsDTO.minimumInstances;
        }
        if ((n4 & 2) != 0) {
            n2 = eKSAutoscaleLimitsDTO.maximumInstances;
        }
        if ((n4 & 4) != 0) {
            nArray = eKSAutoscaleLimitsDTO.currentInstances;
        }
        if ((n4 & 8) != 0) {
            n3 = eKSAutoscaleLimitsDTO.statusCode;
        }
        if ((n4 & 0x10) != 0) {
            string = eKSAutoscaleLimitsDTO.message;
        }
        if ((n4 & 0x20) != 0) {
            string2 = eKSAutoscaleLimitsDTO.clusterName;
        }
        return eKSAutoscaleLimitsDTO.copy(n, n2, nArray, n3, string, string2);
    }

    @NotNull
    public String toString() {
        return "EKSAutoscaleLimitsDTO(minimumInstances=" + this.minimumInstances + ", maximumInstances=" + this.maximumInstances + ", currentInstances=" + Arrays.toString(this.currentInstances) + ", statusCode=" + this.statusCode + ", message=" + this.message + ", clusterName=" + this.clusterName + ")";
    }

    public int hashCode() {
        int result2 = this.minimumInstances == null ? 0 : ((Object)this.minimumInstances).hashCode();
        result2 = result2 * 31 + (this.maximumInstances == null ? 0 : ((Object)this.maximumInstances).hashCode());
        result2 = result2 * 31 + (this.currentInstances == null ? 0 : Arrays.hashCode(this.currentInstances));
        result2 = result2 * 31 + Integer.hashCode(this.statusCode);
        result2 = result2 * 31 + (this.message == null ? 0 : this.message.hashCode());
        result2 = result2 * 31 + (this.clusterName == null ? 0 : this.clusterName.hashCode());
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EKSAutoscaleLimitsDTO)) {
            return false;
        }
        EKSAutoscaleLimitsDTO eKSAutoscaleLimitsDTO = (EKSAutoscaleLimitsDTO)other;
        if (!Intrinsics.areEqual((Object)this.minimumInstances, (Object)eKSAutoscaleLimitsDTO.minimumInstances)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.maximumInstances, (Object)eKSAutoscaleLimitsDTO.maximumInstances)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.currentInstances, (Object)eKSAutoscaleLimitsDTO.currentInstances)) {
            return false;
        }
        if (this.statusCode != eKSAutoscaleLimitsDTO.statusCode) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.message, (Object)eKSAutoscaleLimitsDTO.message)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.clusterName, (Object)eKSAutoscaleLimitsDTO.clusterName);
    }
}

