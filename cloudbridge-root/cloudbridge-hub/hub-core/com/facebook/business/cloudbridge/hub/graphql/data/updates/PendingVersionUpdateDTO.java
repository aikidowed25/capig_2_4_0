/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionsManagerHelper
 *  com.facebook.business.cloudbridge.infra.solutions.updates.SolutionVersionUpdate
 *  com.facebook.business.cloudbridge.infra.solutions.updates.SolutionVersionUpdate$Status
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.data.updates;

import com.facebook.business.cloudbridge.hub.graphql.data.VersionDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.updates.FailedVersionUpdateDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.updates.SuccessfulVersionUpdateDTO;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionsManagerHelper;
import com.facebook.business.cloudbridge.infra.solutions.updates.SolutionVersionUpdate;
import java.time.Instant;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u0000 (2\u00020\u0001:\u0001(B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\tH\u00c6\u0003\u00a2\u0006\u0002\u0010\u000eJF\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\tH\u00c6\u0001\u00a2\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\u0016\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u0003J\t\u0010\"\u001a\u00020#H\u00d6\u0001J\u000e\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0003J\t\u0010'\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u00a2\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011\u00a8\u0006)"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/updates/PendingVersionUpdateDTO;", "", "id", "", "sourceVersion", "Lcom/facebook/business/cloudbridge/hub/graphql/data/VersionDTO;", "targetVersion", "startedAtTime", "messages", "", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/hub/graphql/data/VersionDTO;Lcom/facebook/business/cloudbridge/hub/graphql/data/VersionDTO;Ljava/lang/String;[Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getMessages", "()[Ljava/lang/String;", "[Ljava/lang/String;", "getSourceVersion", "()Lcom/facebook/business/cloudbridge/hub/graphql/data/VersionDTO;", "getStartedAtTime", "getTargetVersion", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/hub/graphql/data/VersionDTO;Lcom/facebook/business/cloudbridge/hub/graphql/data/VersionDTO;Ljava/lang/String;[Ljava/lang/String;)Lcom/facebook/business/cloudbridge/hub/graphql/data/updates/PendingVersionUpdateDTO;", "equals", "", "other", "failed", "Lcom/facebook/business/cloudbridge/hub/graphql/data/updates/FailedVersionUpdateDTO;", "failedAtTime", "errorMessage", "hashCode", "", "succeeded", "Lcom/facebook/business/cloudbridge/hub/graphql/data/updates/SuccessfulVersionUpdateDTO;", "completedAtTime", "toString", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class PendingVersionUpdateDTO {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final String id;
    @NotNull
    private final VersionDTO sourceVersion;
    @NotNull
    private final VersionDTO targetVersion;
    @NotNull
    private final String startedAtTime;
    @NotNull
    private final String[] messages;

    public PendingVersionUpdateDTO(@NotNull String id, @NotNull VersionDTO sourceVersion, @NotNull VersionDTO targetVersion, @NotNull String startedAtTime, @NotNull String[] messages) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)sourceVersion, (String)"sourceVersion");
        Intrinsics.checkNotNullParameter((Object)targetVersion, (String)"targetVersion");
        Intrinsics.checkNotNullParameter((Object)startedAtTime, (String)"startedAtTime");
        Intrinsics.checkNotNullParameter((Object)messages, (String)"messages");
        this.id = id;
        this.sourceVersion = sourceVersion;
        this.targetVersion = targetVersion;
        this.startedAtTime = startedAtTime;
        this.messages = messages;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final VersionDTO getSourceVersion() {
        return this.sourceVersion;
    }

    @NotNull
    public final VersionDTO getTargetVersion() {
        return this.targetVersion;
    }

    @NotNull
    public final String getStartedAtTime() {
        return this.startedAtTime;
    }

    @NotNull
    public final String[] getMessages() {
        return this.messages;
    }

    @NotNull
    public final SuccessfulVersionUpdateDTO succeeded(@NotNull String completedAtTime) {
        Intrinsics.checkNotNullParameter((Object)completedAtTime, (String)"completedAtTime");
        return new SuccessfulVersionUpdateDTO(this.id, this.sourceVersion, this.targetVersion, this.startedAtTime, completedAtTime);
    }

    @NotNull
    public final FailedVersionUpdateDTO failed(@NotNull String failedAtTime, @NotNull String errorMessage) {
        Intrinsics.checkNotNullParameter((Object)failedAtTime, (String)"failedAtTime");
        Intrinsics.checkNotNullParameter((Object)errorMessage, (String)"errorMessage");
        return new FailedVersionUpdateDTO(this.id, this.sourceVersion, this.targetVersion, this.startedAtTime, failedAtTime, errorMessage);
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final VersionDTO component2() {
        return this.sourceVersion;
    }

    @NotNull
    public final VersionDTO component3() {
        return this.targetVersion;
    }

    @NotNull
    public final String component4() {
        return this.startedAtTime;
    }

    @NotNull
    public final String[] component5() {
        return this.messages;
    }

    @NotNull
    public final PendingVersionUpdateDTO copy(@NotNull String id, @NotNull VersionDTO sourceVersion, @NotNull VersionDTO targetVersion, @NotNull String startedAtTime, @NotNull String[] messages) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)sourceVersion, (String)"sourceVersion");
        Intrinsics.checkNotNullParameter((Object)targetVersion, (String)"targetVersion");
        Intrinsics.checkNotNullParameter((Object)startedAtTime, (String)"startedAtTime");
        Intrinsics.checkNotNullParameter((Object)messages, (String)"messages");
        return new PendingVersionUpdateDTO(id, sourceVersion, targetVersion, startedAtTime, messages);
    }

    public static /* synthetic */ PendingVersionUpdateDTO copy$default(PendingVersionUpdateDTO pendingVersionUpdateDTO, String string, VersionDTO versionDTO, VersionDTO versionDTO2, String string2, String[] stringArray, int n, Object object) {
        if ((n & 1) != 0) {
            string = pendingVersionUpdateDTO.id;
        }
        if ((n & 2) != 0) {
            versionDTO = pendingVersionUpdateDTO.sourceVersion;
        }
        if ((n & 4) != 0) {
            versionDTO2 = pendingVersionUpdateDTO.targetVersion;
        }
        if ((n & 8) != 0) {
            string2 = pendingVersionUpdateDTO.startedAtTime;
        }
        if ((n & 0x10) != 0) {
            stringArray = pendingVersionUpdateDTO.messages;
        }
        return pendingVersionUpdateDTO.copy(string, versionDTO, versionDTO2, string2, stringArray);
    }

    @NotNull
    public String toString() {
        return "PendingVersionUpdateDTO(id=" + this.id + ", sourceVersion=" + this.sourceVersion + ", targetVersion=" + this.targetVersion + ", startedAtTime=" + this.startedAtTime + ", messages=" + Arrays.toString(this.messages) + ")";
    }

    public int hashCode() {
        int result2 = this.id.hashCode();
        result2 = result2 * 31 + this.sourceVersion.hashCode();
        result2 = result2 * 31 + this.targetVersion.hashCode();
        result2 = result2 * 31 + this.startedAtTime.hashCode();
        result2 = result2 * 31 + Arrays.hashCode(this.messages);
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PendingVersionUpdateDTO)) {
            return false;
        }
        PendingVersionUpdateDTO pendingVersionUpdateDTO = (PendingVersionUpdateDTO)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)pendingVersionUpdateDTO.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.sourceVersion, (Object)pendingVersionUpdateDTO.sourceVersion)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.targetVersion, (Object)pendingVersionUpdateDTO.targetVersion)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.startedAtTime, (Object)pendingVersionUpdateDTO.startedAtTime)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.messages, (Object)pendingVersionUpdateDTO.messages);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/updates/PendingVersionUpdateDTO$Companion;", "", "()V", "fromSolutionVersionUpdate", "Lcom/facebook/business/cloudbridge/hub/graphql/data/updates/PendingVersionUpdateDTO;", "versionUpdate", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionVersionUpdate;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    @SourceDebugExtension(value={"SMAP\nPendingVersionUpdateDTO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PendingVersionUpdateDTO.kt\ncom/facebook/business/cloudbridge/hub/graphql/data/updates/PendingVersionUpdateDTO$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,51:1\n1#2:52\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        /*
         * WARNING - void declaration
         */
        @Nullable
        public final PendingVersionUpdateDTO fromSolutionVersionUpdate(@Nullable SolutionVersionUpdate versionUpdate) {
            PendingVersionUpdateDTO pendingVersionUpdateDTO;
            block5: {
                block2: {
                    Object object;
                    VersionDTO versionDTO;
                    VersionDTO versionDTO2;
                    String string;
                    block4: {
                        block3: {
                            void it;
                            if (versionUpdate == null || versionUpdate.getStatus() != SolutionVersionUpdate.Status.PENDING) break block2;
                            string = versionUpdate.getId();
                            versionDTO2 = VersionDTO.Companion.fromSolutionVersion(versionUpdate.getSourceVersion());
                            versionDTO = VersionDTO.Companion.fromSolutionVersion(versionUpdate.getTargetVersion());
                            object = versionUpdate.getStartedAtTime();
                            if (object == null) break block3;
                            Instant instant = object;
                            VersionDTO versionDTO3 = versionDTO;
                            VersionDTO versionDTO4 = versionDTO2;
                            String string2 = string;
                            boolean bl = false;
                            String string3 = BuiltinSolutionsManagerHelper.INSTANCE.toSolutionDisplayTime((Instant)it);
                            string = string2;
                            versionDTO2 = versionDTO4;
                            versionDTO = versionDTO3;
                            String string4 = string3;
                            object = string4;
                            if (string4 != null) break block4;
                        }
                        object = "";
                    }
                    String[] stringArray = new String[]{versionUpdate.getMessage()};
                    String[] stringArray2 = stringArray;
                    Object object2 = object;
                    VersionDTO versionDTO5 = versionDTO;
                    VersionDTO versionDTO6 = versionDTO2;
                    String string5 = string;
                    pendingVersionUpdateDTO = new PendingVersionUpdateDTO(string5, versionDTO6, versionDTO5, (String)object2, stringArray2);
                    break block5;
                }
                pendingVersionUpdateDTO = null;
            }
            return pendingVersionUpdateDTO;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

