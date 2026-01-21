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
package com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.model;

import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.model.SetupDomainStatusTypes;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.model.SetupDomainStep;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0007H\u00c6\u0003J'\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u00c6\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001a\u001a\u00020\u001bH\u00d6\u0001J\t\u0010\u001c\u001a\u00020\u0007H\u00d6\u0001R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012\u00a8\u0006\u001d"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/model/SetupDomainStepStatus;", "", "name", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/model/SetupDomainStep;", "status", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/model/SetupDomainStatusTypes;", "message", "", "(Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/model/SetupDomainStep;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/model/SetupDomainStatusTypes;Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "setMessage", "(Ljava/lang/String;)V", "getName", "()Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/model/SetupDomainStep;", "getStatus", "()Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/model/SetupDomainStatusTypes;", "setStatus", "(Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/model/SetupDomainStatusTypes;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class SetupDomainStepStatus {
    @NotNull
    private final SetupDomainStep name;
    @NotNull
    private SetupDomainStatusTypes status;
    @NotNull
    private String message;

    public SetupDomainStepStatus(@NotNull SetupDomainStep name, @NotNull SetupDomainStatusTypes status2, @NotNull String message) {
        Intrinsics.checkNotNullParameter((Object)((Object)name), (String)"name");
        Intrinsics.checkNotNullParameter((Object)((Object)status2), (String)"status");
        Intrinsics.checkNotNullParameter((Object)message, (String)"message");
        this.name = name;
        this.status = status2;
        this.message = message;
    }

    public /* synthetic */ SetupDomainStepStatus(SetupDomainStep setupDomainStep, SetupDomainStatusTypes setupDomainStatusTypes, String string, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 2) != 0) {
            setupDomainStatusTypes = SetupDomainStatusTypes.NOT_STARTED;
        }
        if ((n & 4) != 0) {
            string = "";
        }
        this(setupDomainStep, setupDomainStatusTypes, string);
    }

    @NotNull
    public final SetupDomainStep getName() {
        return this.name;
    }

    @NotNull
    public final SetupDomainStatusTypes getStatus() {
        return this.status;
    }

    public final void setStatus(@NotNull SetupDomainStatusTypes setupDomainStatusTypes) {
        Intrinsics.checkNotNullParameter((Object)((Object)setupDomainStatusTypes), (String)"<set-?>");
        this.status = setupDomainStatusTypes;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    public final void setMessage(@NotNull String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"<set-?>");
        this.message = string;
    }

    @NotNull
    public final SetupDomainStep component1() {
        return this.name;
    }

    @NotNull
    public final SetupDomainStatusTypes component2() {
        return this.status;
    }

    @NotNull
    public final String component3() {
        return this.message;
    }

    @NotNull
    public final SetupDomainStepStatus copy(@NotNull SetupDomainStep name, @NotNull SetupDomainStatusTypes status2, @NotNull String message) {
        Intrinsics.checkNotNullParameter((Object)((Object)name), (String)"name");
        Intrinsics.checkNotNullParameter((Object)((Object)status2), (String)"status");
        Intrinsics.checkNotNullParameter((Object)message, (String)"message");
        return new SetupDomainStepStatus(name, status2, message);
    }

    public static /* synthetic */ SetupDomainStepStatus copy$default(SetupDomainStepStatus setupDomainStepStatus, SetupDomainStep setupDomainStep, SetupDomainStatusTypes setupDomainStatusTypes, String string, int n, Object object) {
        if ((n & 1) != 0) {
            setupDomainStep = setupDomainStepStatus.name;
        }
        if ((n & 2) != 0) {
            setupDomainStatusTypes = setupDomainStepStatus.status;
        }
        if ((n & 4) != 0) {
            string = setupDomainStepStatus.message;
        }
        return setupDomainStepStatus.copy(setupDomainStep, setupDomainStatusTypes, string);
    }

    @NotNull
    public String toString() {
        return "SetupDomainStepStatus(name=" + this.name + ", status=" + this.status + ", message=" + this.message + ")";
    }

    public int hashCode() {
        int result2 = this.name.hashCode();
        result2 = result2 * 31 + this.status.hashCode();
        result2 = result2 * 31 + this.message.hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SetupDomainStepStatus)) {
            return false;
        }
        SetupDomainStepStatus setupDomainStepStatus = (SetupDomainStepStatus)other;
        if (this.name != setupDomainStepStatus.name) {
            return false;
        }
        if (this.status != setupDomainStepStatus.status) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.message, (Object)setupDomainStepStatus.message);
    }
}

