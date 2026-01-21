/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionType
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionVersion
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionsManagerHelper
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.data;

import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionType;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionVersion;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionsManagerHelper;
import java.time.Instant;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000  2\u00020\u0001:\u0001 B=\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0002\u0010\nJ\r\u0010\u0014\u001a\u00060\u0003j\u0002`\u0004H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0006H\u00c6\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003JE\u0010\u0019\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006H\u00c6\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001d\u001a\u00020\u001eH\u00d6\u0001J\t\u0010\u001f\u001a\u00020\u0006H\u00d6\u0001R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\f\u00a8\u0006!"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/VersionDTO;", "", "solutionType", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionType;", "Lcom/facebook/business/cloudbridge/hub/graphql/data/SolutionTypeDTO;", "versionNumber", "", "releasedDate", "description", "installedTime", "(Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDescription", "()Ljava/lang/String;", "id", "getId", "getInstalledTime", "getReleasedDate", "getSolutionType", "()Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionType;", "getVersionNumber", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class VersionDTO {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final BuiltinSolutionType solutionType;
    @NotNull
    private final String versionNumber;
    @Nullable
    private final String releasedDate;
    @Nullable
    private final String description;
    @Nullable
    private final String installedTime;
    @NotNull
    private final String id;

    public VersionDTO(@NotNull BuiltinSolutionType solutionType, @NotNull String versionNumber, @Nullable String releasedDate, @Nullable String description, @Nullable String installedTime) {
        Intrinsics.checkNotNullParameter((Object)solutionType, (String)"solutionType");
        Intrinsics.checkNotNullParameter((Object)versionNumber, (String)"versionNumber");
        this.solutionType = solutionType;
        this.versionNumber = versionNumber;
        this.releasedDate = releasedDate;
        this.description = description;
        this.installedTime = installedTime;
        this.id = "Version:" + this.solutionType + "/" + this.versionNumber;
    }

    public /* synthetic */ VersionDTO(BuiltinSolutionType builtinSolutionType, String string, String string2, String string3, String string4, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 4) != 0) {
            string2 = null;
        }
        if ((n & 8) != 0) {
            string3 = null;
        }
        if ((n & 0x10) != 0) {
            string4 = null;
        }
        this(builtinSolutionType, string, string2, string3, string4);
    }

    @NotNull
    public final BuiltinSolutionType getSolutionType() {
        return this.solutionType;
    }

    @NotNull
    public final String getVersionNumber() {
        return this.versionNumber;
    }

    @Nullable
    public final String getReleasedDate() {
        return this.releasedDate;
    }

    @Nullable
    public final String getDescription() {
        return this.description;
    }

    @Nullable
    public final String getInstalledTime() {
        return this.installedTime;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final BuiltinSolutionType component1() {
        return this.solutionType;
    }

    @NotNull
    public final String component2() {
        return this.versionNumber;
    }

    @Nullable
    public final String component3() {
        return this.releasedDate;
    }

    @Nullable
    public final String component4() {
        return this.description;
    }

    @Nullable
    public final String component5() {
        return this.installedTime;
    }

    @NotNull
    public final VersionDTO copy(@NotNull BuiltinSolutionType solutionType, @NotNull String versionNumber, @Nullable String releasedDate, @Nullable String description, @Nullable String installedTime) {
        Intrinsics.checkNotNullParameter((Object)solutionType, (String)"solutionType");
        Intrinsics.checkNotNullParameter((Object)versionNumber, (String)"versionNumber");
        return new VersionDTO(solutionType, versionNumber, releasedDate, description, installedTime);
    }

    public static /* synthetic */ VersionDTO copy$default(VersionDTO versionDTO, BuiltinSolutionType builtinSolutionType, String string, String string2, String string3, String string4, int n, Object object) {
        if ((n & 1) != 0) {
            builtinSolutionType = versionDTO.solutionType;
        }
        if ((n & 2) != 0) {
            string = versionDTO.versionNumber;
        }
        if ((n & 4) != 0) {
            string2 = versionDTO.releasedDate;
        }
        if ((n & 8) != 0) {
            string3 = versionDTO.description;
        }
        if ((n & 0x10) != 0) {
            string4 = versionDTO.installedTime;
        }
        return versionDTO.copy(builtinSolutionType, string, string2, string3, string4);
    }

    @NotNull
    public String toString() {
        return "VersionDTO(solutionType=" + this.solutionType + ", versionNumber=" + this.versionNumber + ", releasedDate=" + this.releasedDate + ", description=" + this.description + ", installedTime=" + this.installedTime + ")";
    }

    public int hashCode() {
        int result2 = this.solutionType.hashCode();
        result2 = result2 * 31 + this.versionNumber.hashCode();
        result2 = result2 * 31 + (this.releasedDate == null ? 0 : this.releasedDate.hashCode());
        result2 = result2 * 31 + (this.description == null ? 0 : this.description.hashCode());
        result2 = result2 * 31 + (this.installedTime == null ? 0 : this.installedTime.hashCode());
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VersionDTO)) {
            return false;
        }
        VersionDTO versionDTO = (VersionDTO)other;
        if (this.solutionType != versionDTO.solutionType) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.versionNumber, (Object)versionDTO.versionNumber)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.releasedDate, (Object)versionDTO.releasedDate)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.description, (Object)versionDTO.description)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.installedTime, (Object)versionDTO.installedTime);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/VersionDTO$Companion;", "", "()V", "fromSolutionVersion", "Lcom/facebook/business/cloudbridge/hub/graphql/data/VersionDTO;", "version", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionVersion;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    @SourceDebugExtension(value={"SMAP\nVersionDTO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VersionDTO.kt\ncom/facebook/business/cloudbridge/hub/graphql/data/VersionDTO$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,26:1\n1#2:27\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        /*
         * WARNING - void declaration
         */
        @NotNull
        public final VersionDTO fromSolutionVersion(@NotNull BuiltinSolutionVersion version) {
            Object object;
            String string;
            String string2;
            String string3;
            BuiltinSolutionType builtinSolutionType;
            block3: {
                block2: {
                    void it;
                    Intrinsics.checkNotNullParameter((Object)version, (String)"version");
                    builtinSolutionType = version.getSolutionType();
                    string3 = version.getVersionNumber();
                    string2 = version.getReleasedDate();
                    string = version.getDescription();
                    object = version.getInstalledTime();
                    if (object == null) break block2;
                    Instant instant = object;
                    String string4 = string;
                    String string5 = string2;
                    String string6 = string3;
                    BuiltinSolutionType builtinSolutionType2 = builtinSolutionType;
                    boolean bl = false;
                    String string7 = BuiltinSolutionsManagerHelper.INSTANCE.toSolutionDisplayTime((Instant)it);
                    builtinSolutionType = builtinSolutionType2;
                    string3 = string6;
                    string2 = string5;
                    string = string4;
                    String string8 = string7;
                    object = string8;
                    if (string8 != null) break block3;
                }
                object = "";
            }
            Object object2 = object;
            String string9 = string;
            String string10 = string2;
            String string11 = string3;
            BuiltinSolutionType builtinSolutionType3 = builtinSolutionType;
            return new VersionDTO(builtinSolutionType3, string11, string10, string9, (String)object2);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

