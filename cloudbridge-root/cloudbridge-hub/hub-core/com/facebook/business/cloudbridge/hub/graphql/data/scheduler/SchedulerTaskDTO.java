/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.data.scheduler;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\bH\u00c6\u0003J\t\u0010\u0018\u001a\u00020\bH\u00c6\u0003JE\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bH\u00c6\u0001J\u0013\u0010\u001a\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001c\u001a\u00020\u001dH\u00d6\u0001J\t\u0010\u001e\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\t\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f\u00a8\u0006\u001f"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/scheduler/SchedulerTaskDTO;", "", "name", "", "app", "endpoint", "schedule", "enabled", "", "modified", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V", "getApp", "()Ljava/lang/String;", "getEnabled", "()Z", "getEndpoint", "getModified", "getName", "getSchedule", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class SchedulerTaskDTO {
    @NotNull
    private final String name;
    @NotNull
    private final String app;
    @NotNull
    private final String endpoint;
    @NotNull
    private final String schedule;
    private final boolean enabled;
    private final boolean modified;

    public SchedulerTaskDTO(@NotNull String name, @NotNull String app, @NotNull String endpoint, @NotNull String schedule, boolean enabled, boolean modified) {
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)app, (String)"app");
        Intrinsics.checkNotNullParameter((Object)endpoint, (String)"endpoint");
        Intrinsics.checkNotNullParameter((Object)schedule, (String)"schedule");
        this.name = name;
        this.app = app;
        this.endpoint = endpoint;
        this.schedule = schedule;
        this.enabled = enabled;
        this.modified = modified;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getApp() {
        return this.app;
    }

    @NotNull
    public final String getEndpoint() {
        return this.endpoint;
    }

    @NotNull
    public final String getSchedule() {
        return this.schedule;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final boolean getModified() {
        return this.modified;
    }

    @NotNull
    public final String component1() {
        return this.name;
    }

    @NotNull
    public final String component2() {
        return this.app;
    }

    @NotNull
    public final String component3() {
        return this.endpoint;
    }

    @NotNull
    public final String component4() {
        return this.schedule;
    }

    public final boolean component5() {
        return this.enabled;
    }

    public final boolean component6() {
        return this.modified;
    }

    @NotNull
    public final SchedulerTaskDTO copy(@NotNull String name, @NotNull String app, @NotNull String endpoint, @NotNull String schedule, boolean enabled, boolean modified) {
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)app, (String)"app");
        Intrinsics.checkNotNullParameter((Object)endpoint, (String)"endpoint");
        Intrinsics.checkNotNullParameter((Object)schedule, (String)"schedule");
        return new SchedulerTaskDTO(name, app, endpoint, schedule, enabled, modified);
    }

    public static /* synthetic */ SchedulerTaskDTO copy$default(SchedulerTaskDTO schedulerTaskDTO, String string, String string2, String string3, String string4, boolean bl, boolean bl2, int n, Object object) {
        if ((n & 1) != 0) {
            string = schedulerTaskDTO.name;
        }
        if ((n & 2) != 0) {
            string2 = schedulerTaskDTO.app;
        }
        if ((n & 4) != 0) {
            string3 = schedulerTaskDTO.endpoint;
        }
        if ((n & 8) != 0) {
            string4 = schedulerTaskDTO.schedule;
        }
        if ((n & 0x10) != 0) {
            bl = schedulerTaskDTO.enabled;
        }
        if ((n & 0x20) != 0) {
            bl2 = schedulerTaskDTO.modified;
        }
        return schedulerTaskDTO.copy(string, string2, string3, string4, bl, bl2);
    }

    @NotNull
    public String toString() {
        return "SchedulerTaskDTO(name=" + this.name + ", app=" + this.app + ", endpoint=" + this.endpoint + ", schedule=" + this.schedule + ", enabled=" + this.enabled + ", modified=" + this.modified + ")";
    }

    public int hashCode() {
        int result2 = this.name.hashCode();
        result2 = result2 * 31 + this.app.hashCode();
        result2 = result2 * 31 + this.endpoint.hashCode();
        result2 = result2 * 31 + this.schedule.hashCode();
        result2 = result2 * 31 + Boolean.hashCode(this.enabled);
        result2 = result2 * 31 + Boolean.hashCode(this.modified);
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SchedulerTaskDTO)) {
            return false;
        }
        SchedulerTaskDTO schedulerTaskDTO = (SchedulerTaskDTO)other;
        if (!Intrinsics.areEqual((Object)this.name, (Object)schedulerTaskDTO.name)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.app, (Object)schedulerTaskDTO.app)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.endpoint, (Object)schedulerTaskDTO.endpoint)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.schedule, (Object)schedulerTaskDTO.schedule)) {
            return false;
        }
        if (this.enabled != schedulerTaskDTO.enabled) {
            return false;
        }
        return this.modified == schedulerTaskDTO.modified;
    }
}

