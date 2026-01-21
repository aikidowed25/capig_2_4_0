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
package com.facebook.business.cloudbridge.capig.controlplane.graphql.data;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.SystemDiagnosticLevelDTO;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\tH\u00c6\u0003JI\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\tH\u00c6\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001d\u001a\u00020\u001eH\u00d6\u0001J\t\u0010\u001f\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f\u00a8\u0006 "}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/SystemDiagnosticDTO;", "", "id", "", "title", "description", "thresholdDescription", "value", "level", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/SystemDiagnosticLevelDTO;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/SystemDiagnosticLevelDTO;)V", "getDescription", "()Ljava/lang/String;", "getId", "getLevel", "()Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/SystemDiagnosticLevelDTO;", "getThresholdDescription", "getTitle", "getValue", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class SystemDiagnosticDTO {
    @NotNull
    private final String id;
    @NotNull
    private final String title;
    @Nullable
    private final String description;
    @Nullable
    private final String thresholdDescription;
    @NotNull
    private final String value;
    @NotNull
    private final SystemDiagnosticLevelDTO level;

    public SystemDiagnosticDTO(@NotNull String id, @NotNull String title, @Nullable String description, @Nullable String thresholdDescription, @NotNull String value, @NotNull SystemDiagnosticLevelDTO level) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)title, (String)"title");
        Intrinsics.checkNotNullParameter((Object)value, (String)"value");
        Intrinsics.checkNotNullParameter((Object)((Object)level), (String)"level");
        this.id = id;
        this.title = title;
        this.description = description;
        this.thresholdDescription = thresholdDescription;
        this.value = value;
        this.level = level;
    }

    public /* synthetic */ SystemDiagnosticDTO(String string, String string2, String string3, String string4, String string5, SystemDiagnosticLevelDTO systemDiagnosticLevelDTO, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 4) != 0) {
            string3 = null;
        }
        if ((n & 8) != 0) {
            string4 = null;
        }
        this(string, string2, string3, string4, string5, systemDiagnosticLevelDTO);
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final String getDescription() {
        return this.description;
    }

    @Nullable
    public final String getThresholdDescription() {
        return this.thresholdDescription;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    @NotNull
    public final SystemDiagnosticLevelDTO getLevel() {
        return this.level;
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final String component2() {
        return this.title;
    }

    @Nullable
    public final String component3() {
        return this.description;
    }

    @Nullable
    public final String component4() {
        return this.thresholdDescription;
    }

    @NotNull
    public final String component5() {
        return this.value;
    }

    @NotNull
    public final SystemDiagnosticLevelDTO component6() {
        return this.level;
    }

    @NotNull
    public final SystemDiagnosticDTO copy(@NotNull String id, @NotNull String title, @Nullable String description, @Nullable String thresholdDescription, @NotNull String value, @NotNull SystemDiagnosticLevelDTO level) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)title, (String)"title");
        Intrinsics.checkNotNullParameter((Object)value, (String)"value");
        Intrinsics.checkNotNullParameter((Object)((Object)level), (String)"level");
        return new SystemDiagnosticDTO(id, title, description, thresholdDescription, value, level);
    }

    public static /* synthetic */ SystemDiagnosticDTO copy$default(SystemDiagnosticDTO systemDiagnosticDTO, String string, String string2, String string3, String string4, String string5, SystemDiagnosticLevelDTO systemDiagnosticLevelDTO, int n, Object object) {
        if ((n & 1) != 0) {
            string = systemDiagnosticDTO.id;
        }
        if ((n & 2) != 0) {
            string2 = systemDiagnosticDTO.title;
        }
        if ((n & 4) != 0) {
            string3 = systemDiagnosticDTO.description;
        }
        if ((n & 8) != 0) {
            string4 = systemDiagnosticDTO.thresholdDescription;
        }
        if ((n & 0x10) != 0) {
            string5 = systemDiagnosticDTO.value;
        }
        if ((n & 0x20) != 0) {
            systemDiagnosticLevelDTO = systemDiagnosticDTO.level;
        }
        return systemDiagnosticDTO.copy(string, string2, string3, string4, string5, systemDiagnosticLevelDTO);
    }

    @NotNull
    public String toString() {
        return "SystemDiagnosticDTO(id=" + this.id + ", title=" + this.title + ", description=" + this.description + ", thresholdDescription=" + this.thresholdDescription + ", value=" + this.value + ", level=" + this.level + ")";
    }

    public int hashCode() {
        int result = this.id.hashCode();
        result = result * 31 + this.title.hashCode();
        result = result * 31 + (this.description == null ? 0 : this.description.hashCode());
        result = result * 31 + (this.thresholdDescription == null ? 0 : this.thresholdDescription.hashCode());
        result = result * 31 + this.value.hashCode();
        result = result * 31 + this.level.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SystemDiagnosticDTO)) {
            return false;
        }
        SystemDiagnosticDTO systemDiagnosticDTO = (SystemDiagnosticDTO)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)systemDiagnosticDTO.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.title, (Object)systemDiagnosticDTO.title)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.description, (Object)systemDiagnosticDTO.description)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.thresholdDescription, (Object)systemDiagnosticDTO.thresholdDescription)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.value, (Object)systemDiagnosticDTO.value)) {
            return false;
        }
        return this.level == systemDiagnosticDTO.level;
    }
}

