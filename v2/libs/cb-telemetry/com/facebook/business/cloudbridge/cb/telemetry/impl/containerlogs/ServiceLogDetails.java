/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl.containerlogs;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/containerlogs/ServiceLogDetails;", "", "serviceName", "", "logGroupName", "(Ljava/lang/String;Ljava/lang/String;)V", "getLogGroupName", "()Ljava/lang/String;", "getServiceName", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
public final class ServiceLogDetails {
    @NotNull
    private final String serviceName;
    @NotNull
    private final String logGroupName;

    public ServiceLogDetails(@NotNull String serviceName, @NotNull String logGroupName) {
        Intrinsics.checkNotNullParameter((Object)serviceName, (String)"serviceName");
        Intrinsics.checkNotNullParameter((Object)logGroupName, (String)"logGroupName");
        this.serviceName = serviceName;
        this.logGroupName = logGroupName;
    }

    @NotNull
    public final String getServiceName() {
        return this.serviceName;
    }

    @NotNull
    public final String getLogGroupName() {
        return this.logGroupName;
    }

    @NotNull
    public final String component1() {
        return this.serviceName;
    }

    @NotNull
    public final String component2() {
        return this.logGroupName;
    }

    @NotNull
    public final ServiceLogDetails copy(@NotNull String serviceName, @NotNull String logGroupName) {
        Intrinsics.checkNotNullParameter((Object)serviceName, (String)"serviceName");
        Intrinsics.checkNotNullParameter((Object)logGroupName, (String)"logGroupName");
        return new ServiceLogDetails(serviceName, logGroupName);
    }

    public static /* synthetic */ ServiceLogDetails copy$default(ServiceLogDetails serviceLogDetails, String string, String string2, int n, Object object) {
        if ((n & 1) != 0) {
            string = serviceLogDetails.serviceName;
        }
        if ((n & 2) != 0) {
            string2 = serviceLogDetails.logGroupName;
        }
        return serviceLogDetails.copy(string, string2);
    }

    @NotNull
    public String toString() {
        return "ServiceLogDetails(serviceName=" + this.serviceName + ", logGroupName=" + this.logGroupName + ")";
    }

    public int hashCode() {
        int result = this.serviceName.hashCode();
        result = result * 31 + this.logGroupName.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ServiceLogDetails)) {
            return false;
        }
        ServiceLogDetails serviceLogDetails = (ServiceLogDetails)other;
        if (!Intrinsics.areEqual((Object)this.serviceName, (Object)serviceLogDetails.serviceName)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.logGroupName, (Object)serviceLogDetails.logGroupName);
    }
}

