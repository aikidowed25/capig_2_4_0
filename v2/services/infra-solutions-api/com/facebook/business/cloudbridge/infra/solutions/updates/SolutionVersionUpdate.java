/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.infra.solutions.updates;

import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionVersion;
import java.time.Instant;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001'BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u001c\u001a\u00020\u0007H\u00c6\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\nH\u00c6\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\nH\u00c6\u0003J\t\u0010\u001f\u001a\u00020\u0005H\u00c6\u0003JS\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\f\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010$\u001a\u00020%H\u00d6\u0001J\t\u0010&\u001a\u00020\u0005H\u00d6\u0001R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\f\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\b\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014\u00a8\u0006("}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionVersionUpdate;", "", "status", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionVersionUpdate$Status;", "id", "", "sourceVersion", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionVersion;", "targetVersion", "startedAtTime", "Ljava/time/Instant;", "completedAtTime", "message", "(Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionVersionUpdate$Status;Ljava/lang/String;Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionVersion;Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionVersion;Ljava/time/Instant;Ljava/time/Instant;Ljava/lang/String;)V", "getCompletedAtTime", "()Ljava/time/Instant;", "getId", "()Ljava/lang/String;", "getMessage", "getSourceVersion", "()Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionVersion;", "getStartedAtTime", "getStatus", "()Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionVersionUpdate$Status;", "getTargetVersion", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "Status", "signals.cloudbridge.v2.services.infra-solutions-api.jar-java17"})
public final class SolutionVersionUpdate {
    @NotNull
    private final Status status;
    @NotNull
    private final String id;
    @NotNull
    private final BuiltinSolutionVersion sourceVersion;
    @NotNull
    private final BuiltinSolutionVersion targetVersion;
    @Nullable
    private final Instant startedAtTime;
    @Nullable
    private final Instant completedAtTime;
    @NotNull
    private final String message;

    public SolutionVersionUpdate(@NotNull Status status, @NotNull String id, @NotNull BuiltinSolutionVersion sourceVersion, @NotNull BuiltinSolutionVersion targetVersion, @Nullable Instant startedAtTime, @Nullable Instant completedAtTime, @NotNull String message) {
        Intrinsics.checkNotNullParameter((Object)((Object)status), (String)"status");
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)sourceVersion, (String)"sourceVersion");
        Intrinsics.checkNotNullParameter((Object)targetVersion, (String)"targetVersion");
        Intrinsics.checkNotNullParameter((Object)message, (String)"message");
        this.status = status;
        this.id = id;
        this.sourceVersion = sourceVersion;
        this.targetVersion = targetVersion;
        this.startedAtTime = startedAtTime;
        this.completedAtTime = completedAtTime;
        this.message = message;
    }

    public /* synthetic */ SolutionVersionUpdate(Status status, String string, BuiltinSolutionVersion builtinSolutionVersion, BuiltinSolutionVersion builtinSolutionVersion2, Instant instant, Instant instant2, String string2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 0x20) != 0) {
            instant2 = null;
        }
        if ((n & 0x40) != 0) {
            string2 = "";
        }
        this(status, string, builtinSolutionVersion, builtinSolutionVersion2, instant, instant2, string2);
    }

    @NotNull
    public final Status getStatus() {
        return this.status;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final BuiltinSolutionVersion getSourceVersion() {
        return this.sourceVersion;
    }

    @NotNull
    public final BuiltinSolutionVersion getTargetVersion() {
        return this.targetVersion;
    }

    @Nullable
    public final Instant getStartedAtTime() {
        return this.startedAtTime;
    }

    @Nullable
    public final Instant getCompletedAtTime() {
        return this.completedAtTime;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    public final Status component1() {
        return this.status;
    }

    @NotNull
    public final String component2() {
        return this.id;
    }

    @NotNull
    public final BuiltinSolutionVersion component3() {
        return this.sourceVersion;
    }

    @NotNull
    public final BuiltinSolutionVersion component4() {
        return this.targetVersion;
    }

    @Nullable
    public final Instant component5() {
        return this.startedAtTime;
    }

    @Nullable
    public final Instant component6() {
        return this.completedAtTime;
    }

    @NotNull
    public final String component7() {
        return this.message;
    }

    @NotNull
    public final SolutionVersionUpdate copy(@NotNull Status status, @NotNull String id, @NotNull BuiltinSolutionVersion sourceVersion, @NotNull BuiltinSolutionVersion targetVersion, @Nullable Instant startedAtTime, @Nullable Instant completedAtTime, @NotNull String message) {
        Intrinsics.checkNotNullParameter((Object)((Object)status), (String)"status");
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)sourceVersion, (String)"sourceVersion");
        Intrinsics.checkNotNullParameter((Object)targetVersion, (String)"targetVersion");
        Intrinsics.checkNotNullParameter((Object)message, (String)"message");
        return new SolutionVersionUpdate(status, id, sourceVersion, targetVersion, startedAtTime, completedAtTime, message);
    }

    public static /* synthetic */ SolutionVersionUpdate copy$default(SolutionVersionUpdate solutionVersionUpdate, Status status, String string, BuiltinSolutionVersion builtinSolutionVersion, BuiltinSolutionVersion builtinSolutionVersion2, Instant instant, Instant instant2, String string2, int n, Object object) {
        if ((n & 1) != 0) {
            status = solutionVersionUpdate.status;
        }
        if ((n & 2) != 0) {
            string = solutionVersionUpdate.id;
        }
        if ((n & 4) != 0) {
            builtinSolutionVersion = solutionVersionUpdate.sourceVersion;
        }
        if ((n & 8) != 0) {
            builtinSolutionVersion2 = solutionVersionUpdate.targetVersion;
        }
        if ((n & 0x10) != 0) {
            instant = solutionVersionUpdate.startedAtTime;
        }
        if ((n & 0x20) != 0) {
            instant2 = solutionVersionUpdate.completedAtTime;
        }
        if ((n & 0x40) != 0) {
            string2 = solutionVersionUpdate.message;
        }
        return solutionVersionUpdate.copy(status, string, builtinSolutionVersion, builtinSolutionVersion2, instant, instant2, string2);
    }

    @NotNull
    public String toString() {
        return "SolutionVersionUpdate(status=" + this.status + ", id=" + this.id + ", sourceVersion=" + this.sourceVersion + ", targetVersion=" + this.targetVersion + ", startedAtTime=" + this.startedAtTime + ", completedAtTime=" + this.completedAtTime + ", message=" + this.message + ")";
    }

    public int hashCode() {
        int result = this.status.hashCode();
        result = result * 31 + this.id.hashCode();
        result = result * 31 + this.sourceVersion.hashCode();
        result = result * 31 + this.targetVersion.hashCode();
        result = result * 31 + (this.startedAtTime == null ? 0 : this.startedAtTime.hashCode());
        result = result * 31 + (this.completedAtTime == null ? 0 : this.completedAtTime.hashCode());
        result = result * 31 + this.message.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SolutionVersionUpdate)) {
            return false;
        }
        SolutionVersionUpdate solutionVersionUpdate = (SolutionVersionUpdate)other;
        if (this.status != solutionVersionUpdate.status) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.id, (Object)solutionVersionUpdate.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.sourceVersion, (Object)solutionVersionUpdate.sourceVersion)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.targetVersion, (Object)solutionVersionUpdate.targetVersion)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.startedAtTime, (Object)solutionVersionUpdate.startedAtTime)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.completedAtTime, (Object)solutionVersionUpdate.completedAtTime)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.message, (Object)solutionVersionUpdate.message);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005\u00a8\u0006\u0006"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionVersionUpdate$Status;", "", "(Ljava/lang/String;I)V", "PENDING", "SUCCEEDED", "FAILED", "signals.cloudbridge.v2.services.infra-solutions-api.jar-java17"})
    public static final class Status
    extends Enum<Status> {
        public static final /* enum */ Status PENDING = new Status();
        public static final /* enum */ Status SUCCEEDED = new Status();
        public static final /* enum */ Status FAILED = new Status();
        private static final /* synthetic */ Status[] $VALUES;
        private static final /* synthetic */ EnumEntries $ENTRIES;

        public static Status[] values() {
            return (Status[])$VALUES.clone();
        }

        public static Status valueOf(String value) {
            return Enum.valueOf(Status.class, value);
        }

        @NotNull
        public static EnumEntries<Status> getEntries() {
            return $ENTRIES;
        }

        static {
            $VALUES = statusArray = new Status[]{Status.PENDING, Status.SUCCEEDED, Status.FAILED};
            $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
        }
    }
}

