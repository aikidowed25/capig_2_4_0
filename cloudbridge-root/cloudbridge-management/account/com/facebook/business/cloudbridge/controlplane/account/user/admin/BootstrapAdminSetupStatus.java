/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.controlplane.account.user.admin;

import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001J\t\u0010\u0012\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0013"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/user/admin/BootstrapAdminSetupStatus;", "", "completed", "", "setupUrl", "", "(ZLjava/lang/String;)V", "getCompleted", "()Z", "getSetupUrl", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
public final class BootstrapAdminSetupStatus {
    private final boolean completed;
    @NotNull
    private final String setupUrl;

    public BootstrapAdminSetupStatus(@JsonProperty(value="completed") boolean completed, @JsonProperty(value="setupUrl") @NotNull String setupUrl) {
        Intrinsics.checkNotNullParameter((Object)setupUrl, (String)"setupUrl");
        this.completed = completed;
        this.setupUrl = setupUrl;
    }

    public final boolean getCompleted() {
        return this.completed;
    }

    @NotNull
    public final String getSetupUrl() {
        return this.setupUrl;
    }

    public final boolean component1() {
        return this.completed;
    }

    @NotNull
    public final String component2() {
        return this.setupUrl;
    }

    @NotNull
    public final BootstrapAdminSetupStatus copy(@JsonProperty(value="completed") boolean completed, @JsonProperty(value="setupUrl") @NotNull String setupUrl) {
        Intrinsics.checkNotNullParameter((Object)setupUrl, (String)"setupUrl");
        return new BootstrapAdminSetupStatus(completed, setupUrl);
    }

    public static /* synthetic */ BootstrapAdminSetupStatus copy$default(BootstrapAdminSetupStatus bootstrapAdminSetupStatus, boolean bl, String string, int n, Object object) {
        if ((n & 1) != 0) {
            bl = bootstrapAdminSetupStatus.completed;
        }
        if ((n & 2) != 0) {
            string = bootstrapAdminSetupStatus.setupUrl;
        }
        return bootstrapAdminSetupStatus.copy(bl, string);
    }

    @NotNull
    public String toString() {
        return "BootstrapAdminSetupStatus(completed=" + this.completed + ", setupUrl=" + this.setupUrl + ")";
    }

    public int hashCode() {
        int result = Boolean.hashCode(this.completed);
        result = result * 31 + this.setupUrl.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BootstrapAdminSetupStatus)) {
            return false;
        }
        BootstrapAdminSetupStatus bootstrapAdminSetupStatus = (BootstrapAdminSetupStatus)other;
        if (this.completed != bootstrapAdminSetupStatus.completed) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.setupUrl, (Object)bootstrapAdminSetupStatus.setupUrl);
    }
}

