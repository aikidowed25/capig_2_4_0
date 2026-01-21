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
import com.facebook.business.cloudbridge.hub.graphql.data.updates.PreviousVersionUpdateDTO;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionsManagerHelper;
import com.facebook.business.cloudbridge.infra.solutions.updates.SolutionVersionUpdate;
import java.time.Instant;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J;\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u00d6\u0003J\t\u0010\u001b\u001a\u00020\u001cH\u00d6\u0001J\t\u0010\u001d\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0007\u001a\u00020\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0014\u0010\u0006\u001a\u00020\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000e\u00a8\u0006\u001f"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/updates/SuccessfulVersionUpdateDTO;", "Lcom/facebook/business/cloudbridge/hub/graphql/data/updates/PreviousVersionUpdateDTO;", "id", "", "sourceVersion", "Lcom/facebook/business/cloudbridge/hub/graphql/data/VersionDTO;", "targetVersion", "startedAtTime", "completedAtTime", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/hub/graphql/data/VersionDTO;Lcom/facebook/business/cloudbridge/hub/graphql/data/VersionDTO;Ljava/lang/String;Ljava/lang/String;)V", "getCompletedAtTime", "()Ljava/lang/String;", "getId", "getSourceVersion", "()Lcom/facebook/business/cloudbridge/hub/graphql/data/VersionDTO;", "getStartedAtTime", "getTargetVersion", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class SuccessfulVersionUpdateDTO
extends PreviousVersionUpdateDTO {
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
    private final String completedAtTime;

    public SuccessfulVersionUpdateDTO(@NotNull String id, @NotNull VersionDTO sourceVersion, @NotNull VersionDTO targetVersion, @NotNull String startedAtTime, @NotNull String completedAtTime) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)sourceVersion, (String)"sourceVersion");
        Intrinsics.checkNotNullParameter((Object)targetVersion, (String)"targetVersion");
        Intrinsics.checkNotNullParameter((Object)startedAtTime, (String)"startedAtTime");
        Intrinsics.checkNotNullParameter((Object)completedAtTime, (String)"completedAtTime");
        super(null);
        this.id = id;
        this.sourceVersion = sourceVersion;
        this.targetVersion = targetVersion;
        this.startedAtTime = startedAtTime;
        this.completedAtTime = completedAtTime;
    }

    @Override
    @NotNull
    public String getId() {
        return this.id;
    }

    @Override
    @NotNull
    public VersionDTO getSourceVersion() {
        return this.sourceVersion;
    }

    @Override
    @NotNull
    public VersionDTO getTargetVersion() {
        return this.targetVersion;
    }

    @Override
    @NotNull
    public String getStartedAtTime() {
        return this.startedAtTime;
    }

    @NotNull
    public final String getCompletedAtTime() {
        return this.completedAtTime;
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
    public final String component5() {
        return this.completedAtTime;
    }

    @NotNull
    public final SuccessfulVersionUpdateDTO copy(@NotNull String id, @NotNull VersionDTO sourceVersion, @NotNull VersionDTO targetVersion, @NotNull String startedAtTime, @NotNull String completedAtTime) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)sourceVersion, (String)"sourceVersion");
        Intrinsics.checkNotNullParameter((Object)targetVersion, (String)"targetVersion");
        Intrinsics.checkNotNullParameter((Object)startedAtTime, (String)"startedAtTime");
        Intrinsics.checkNotNullParameter((Object)completedAtTime, (String)"completedAtTime");
        return new SuccessfulVersionUpdateDTO(id, sourceVersion, targetVersion, startedAtTime, completedAtTime);
    }

    public static /* synthetic */ SuccessfulVersionUpdateDTO copy$default(SuccessfulVersionUpdateDTO successfulVersionUpdateDTO, String string, VersionDTO versionDTO, VersionDTO versionDTO2, String string2, String string3, int n, Object object) {
        if ((n & 1) != 0) {
            string = successfulVersionUpdateDTO.id;
        }
        if ((n & 2) != 0) {
            versionDTO = successfulVersionUpdateDTO.sourceVersion;
        }
        if ((n & 4) != 0) {
            versionDTO2 = successfulVersionUpdateDTO.targetVersion;
        }
        if ((n & 8) != 0) {
            string2 = successfulVersionUpdateDTO.startedAtTime;
        }
        if ((n & 0x10) != 0) {
            string3 = successfulVersionUpdateDTO.completedAtTime;
        }
        return successfulVersionUpdateDTO.copy(string, versionDTO, versionDTO2, string2, string3);
    }

    @NotNull
    public String toString() {
        return "SuccessfulVersionUpdateDTO(id=" + this.id + ", sourceVersion=" + this.sourceVersion + ", targetVersion=" + this.targetVersion + ", startedAtTime=" + this.startedAtTime + ", completedAtTime=" + this.completedAtTime + ")";
    }

    public int hashCode() {
        int result2 = this.id.hashCode();
        result2 = result2 * 31 + this.sourceVersion.hashCode();
        result2 = result2 * 31 + this.targetVersion.hashCode();
        result2 = result2 * 31 + this.startedAtTime.hashCode();
        result2 = result2 * 31 + this.completedAtTime.hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SuccessfulVersionUpdateDTO)) {
            return false;
        }
        SuccessfulVersionUpdateDTO successfulVersionUpdateDTO = (SuccessfulVersionUpdateDTO)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)successfulVersionUpdateDTO.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.sourceVersion, (Object)successfulVersionUpdateDTO.sourceVersion)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.targetVersion, (Object)successfulVersionUpdateDTO.targetVersion)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.startedAtTime, (Object)successfulVersionUpdateDTO.startedAtTime)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.completedAtTime, (Object)successfulVersionUpdateDTO.completedAtTime);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/updates/SuccessfulVersionUpdateDTO$Companion;", "", "()V", "fromSolutionVersionUpdate", "Lcom/facebook/business/cloudbridge/hub/graphql/data/updates/SuccessfulVersionUpdateDTO;", "updateStatus", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionVersionUpdate;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    @SourceDebugExtension(value={"SMAP\nPreviousVersionUpdateDTO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreviousVersionUpdateDTO.kt\ncom/facebook/business/cloudbridge/hub/graphql/data/updates/SuccessfulVersionUpdateDTO$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,75:1\n1#2:76\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        @Nullable
        public final SuccessfulVersionUpdateDTO fromSolutionVersionUpdate(@NotNull SolutionVersionUpdate updateStatus) {
            SuccessfulVersionUpdateDTO successfulVersionUpdateDTO;
            block9: {
                block4: {
                    Object object;
                    Object object2;
                    VersionDTO versionDTO;
                    VersionDTO versionDTO2;
                    String string;
                    block8: {
                        block7: {
                            Object object3;
                            Instant it;
                            String string2;
                            VersionDTO versionDTO3;
                            VersionDTO versionDTO4;
                            block6: {
                                block5: {
                                    Intrinsics.checkNotNullParameter((Object)updateStatus, (String)"updateStatus");
                                    if (updateStatus.getStatus() != SolutionVersionUpdate.Status.SUCCEEDED) break block4;
                                    string = updateStatus.getId();
                                    versionDTO2 = VersionDTO.Companion.fromSolutionVersion(updateStatus.getSourceVersion());
                                    versionDTO = VersionDTO.Companion.fromSolutionVersion(updateStatus.getTargetVersion());
                                    object2 = updateStatus.getStartedAtTime();
                                    if (object2 == null) break block5;
                                    Instant instant = object2;
                                    versionDTO4 = versionDTO;
                                    versionDTO3 = versionDTO2;
                                    string2 = string;
                                    boolean bl = false;
                                    object3 = BuiltinSolutionsManagerHelper.INSTANCE.toSolutionDisplayTime(it);
                                    string = string2;
                                    versionDTO2 = versionDTO3;
                                    versionDTO = versionDTO4;
                                    Object object4 = object3;
                                    object2 = object4;
                                    if (object4 != null) break block6;
                                }
                                object2 = "";
                            }
                            if ((object = updateStatus.getCompletedAtTime()) == null) break block7;
                            it = object;
                            object3 = object2;
                            versionDTO4 = versionDTO;
                            versionDTO3 = versionDTO2;
                            string2 = string;
                            boolean bl = false;
                            String string3 = BuiltinSolutionsManagerHelper.INSTANCE.toSolutionDisplayTime(it);
                            string = string2;
                            versionDTO2 = versionDTO3;
                            versionDTO = versionDTO4;
                            object2 = object3;
                            String string4 = string3;
                            object = string4;
                            if (string4 != null) break block8;
                        }
                        object = "";
                    }
                    Object object5 = object;
                    Object object6 = object2;
                    VersionDTO versionDTO5 = versionDTO;
                    VersionDTO versionDTO6 = versionDTO2;
                    String string5 = string;
                    successfulVersionUpdateDTO = new SuccessfulVersionUpdateDTO(string5, versionDTO6, versionDTO5, (String)object6, (String)object5);
                    break block9;
                }
                successfulVersionUpdateDTO = null;
            }
            return successfulVersionUpdateDTO;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

