/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionType
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionVersion
 *  com.facebook.business.cloudbridge.infra.solutions.updates.SolutionVersionUpdate
 *  com.facebook.business.cloudbridge.infra.solutions.updates.SolutionVersionUpdate$Status
 *  com.facebook.business.cloudbridge.infra.solutions.updates.SolutionVersions
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.data;

import com.facebook.business.cloudbridge.hub.graphql.data.VersionDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.VersionsDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.updates.FailedVersionUpdateDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.updates.PendingVersionUpdateDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.updates.PreviousVersionUpdateDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.updates.SuccessfulVersionUpdateDTO;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionType;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionVersion;
import com.facebook.business.cloudbridge.infra.solutions.updates.SolutionVersionUpdate;
import com.facebook.business.cloudbridge.infra.solutions.updates.SolutionVersions;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 *2\u00020\u0001:\u0001*BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u00a2\u0006\u0002\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003H\u00c6\u0003J\r\u0010\u001d\u001a\u00060\u0005j\u0002`\u0006H\u00c6\u0003J\t\u0010\u001e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001f\u001a\u00020\tH\u00c6\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u000bH\u00c6\u0003J\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u00c6\u0003\u00a2\u0006\u0002\u0010\u0017JV\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\f\b\u0002\u0010\u0004\u001a\u00060\u0005j\u0002`\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u00c6\u0001\u00a2\u0006\u0002\u0010#J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010'\u001a\u00020(H\u00d6\u0001J\t\u0010)\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u00a2\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0015\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b\u00a8\u0006+"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/SolutionVersionsDTO;", "", "id", "", "solutionType", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionType;", "Lcom/facebook/business/cloudbridge/hub/graphql/data/SolutionTypeDTO;", "solutionName", "allSolutionVersions", "Lcom/facebook/business/cloudbridge/hub/graphql/data/VersionsDTO;", "pendingVersionUpdate", "Lcom/facebook/business/cloudbridge/hub/graphql/data/updates/PendingVersionUpdateDTO;", "previousVersionUpdates", "", "Lcom/facebook/business/cloudbridge/hub/graphql/data/updates/PreviousVersionUpdateDTO;", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionType;Ljava/lang/String;Lcom/facebook/business/cloudbridge/hub/graphql/data/VersionsDTO;Lcom/facebook/business/cloudbridge/hub/graphql/data/updates/PendingVersionUpdateDTO;[Lcom/facebook/business/cloudbridge/hub/graphql/data/updates/PreviousVersionUpdateDTO;)V", "getAllSolutionVersions", "()Lcom/facebook/business/cloudbridge/hub/graphql/data/VersionsDTO;", "getId", "()Ljava/lang/String;", "getPendingVersionUpdate", "()Lcom/facebook/business/cloudbridge/hub/graphql/data/updates/PendingVersionUpdateDTO;", "getPreviousVersionUpdates", "()[Lcom/facebook/business/cloudbridge/hub/graphql/data/updates/PreviousVersionUpdateDTO;", "[Lcom/facebook/business/cloudbridge/hub/graphql/data/updates/PreviousVersionUpdateDTO;", "getSolutionName", "getSolutionType", "()Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionType;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionType;Ljava/lang/String;Lcom/facebook/business/cloudbridge/hub/graphql/data/VersionsDTO;Lcom/facebook/business/cloudbridge/hub/graphql/data/updates/PendingVersionUpdateDTO;[Lcom/facebook/business/cloudbridge/hub/graphql/data/updates/PreviousVersionUpdateDTO;)Lcom/facebook/business/cloudbridge/hub/graphql/data/SolutionVersionsDTO;", "equals", "", "other", "hashCode", "", "toString", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class SolutionVersionsDTO {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final String id;
    @NotNull
    private final BuiltinSolutionType solutionType;
    @NotNull
    private final String solutionName;
    @NotNull
    private final VersionsDTO allSolutionVersions;
    @Nullable
    private final PendingVersionUpdateDTO pendingVersionUpdate;
    @NotNull
    private final PreviousVersionUpdateDTO[] previousVersionUpdates;

    public SolutionVersionsDTO(@NotNull String id, @NotNull BuiltinSolutionType solutionType, @NotNull String solutionName, @NotNull VersionsDTO allSolutionVersions, @Nullable PendingVersionUpdateDTO pendingVersionUpdate, @NotNull PreviousVersionUpdateDTO[] previousVersionUpdates) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)solutionType, (String)"solutionType");
        Intrinsics.checkNotNullParameter((Object)solutionName, (String)"solutionName");
        Intrinsics.checkNotNullParameter((Object)allSolutionVersions, (String)"allSolutionVersions");
        Intrinsics.checkNotNullParameter((Object)previousVersionUpdates, (String)"previousVersionUpdates");
        this.id = id;
        this.solutionType = solutionType;
        this.solutionName = solutionName;
        this.allSolutionVersions = allSolutionVersions;
        this.pendingVersionUpdate = pendingVersionUpdate;
        this.previousVersionUpdates = previousVersionUpdates;
    }

    public /* synthetic */ SolutionVersionsDTO(String string, BuiltinSolutionType builtinSolutionType, String string2, VersionsDTO versionsDTO, PendingVersionUpdateDTO pendingVersionUpdateDTO, PreviousVersionUpdateDTO[] previousVersionUpdateDTOArray, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 0x10) != 0) {
            pendingVersionUpdateDTO = null;
        }
        if ((n & 0x20) != 0) {
            previousVersionUpdateDTOArray = new PreviousVersionUpdateDTO[]{};
        }
        this(string, builtinSolutionType, string2, versionsDTO, pendingVersionUpdateDTO, previousVersionUpdateDTOArray);
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final BuiltinSolutionType getSolutionType() {
        return this.solutionType;
    }

    @NotNull
    public final String getSolutionName() {
        return this.solutionName;
    }

    @NotNull
    public final VersionsDTO getAllSolutionVersions() {
        return this.allSolutionVersions;
    }

    @Nullable
    public final PendingVersionUpdateDTO getPendingVersionUpdate() {
        return this.pendingVersionUpdate;
    }

    @NotNull
    public final PreviousVersionUpdateDTO[] getPreviousVersionUpdates() {
        return this.previousVersionUpdates;
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final BuiltinSolutionType component2() {
        return this.solutionType;
    }

    @NotNull
    public final String component3() {
        return this.solutionName;
    }

    @NotNull
    public final VersionsDTO component4() {
        return this.allSolutionVersions;
    }

    @Nullable
    public final PendingVersionUpdateDTO component5() {
        return this.pendingVersionUpdate;
    }

    @NotNull
    public final PreviousVersionUpdateDTO[] component6() {
        return this.previousVersionUpdates;
    }

    @NotNull
    public final SolutionVersionsDTO copy(@NotNull String id, @NotNull BuiltinSolutionType solutionType, @NotNull String solutionName, @NotNull VersionsDTO allSolutionVersions, @Nullable PendingVersionUpdateDTO pendingVersionUpdate, @NotNull PreviousVersionUpdateDTO[] previousVersionUpdates) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)solutionType, (String)"solutionType");
        Intrinsics.checkNotNullParameter((Object)solutionName, (String)"solutionName");
        Intrinsics.checkNotNullParameter((Object)allSolutionVersions, (String)"allSolutionVersions");
        Intrinsics.checkNotNullParameter((Object)previousVersionUpdates, (String)"previousVersionUpdates");
        return new SolutionVersionsDTO(id, solutionType, solutionName, allSolutionVersions, pendingVersionUpdate, previousVersionUpdates);
    }

    public static /* synthetic */ SolutionVersionsDTO copy$default(SolutionVersionsDTO solutionVersionsDTO, String string, BuiltinSolutionType builtinSolutionType, String string2, VersionsDTO versionsDTO, PendingVersionUpdateDTO pendingVersionUpdateDTO, PreviousVersionUpdateDTO[] previousVersionUpdateDTOArray, int n, Object object) {
        if ((n & 1) != 0) {
            string = solutionVersionsDTO.id;
        }
        if ((n & 2) != 0) {
            builtinSolutionType = solutionVersionsDTO.solutionType;
        }
        if ((n & 4) != 0) {
            string2 = solutionVersionsDTO.solutionName;
        }
        if ((n & 8) != 0) {
            versionsDTO = solutionVersionsDTO.allSolutionVersions;
        }
        if ((n & 0x10) != 0) {
            pendingVersionUpdateDTO = solutionVersionsDTO.pendingVersionUpdate;
        }
        if ((n & 0x20) != 0) {
            previousVersionUpdateDTOArray = solutionVersionsDTO.previousVersionUpdates;
        }
        return solutionVersionsDTO.copy(string, builtinSolutionType, string2, versionsDTO, pendingVersionUpdateDTO, previousVersionUpdateDTOArray);
    }

    @NotNull
    public String toString() {
        return "SolutionVersionsDTO(id=" + this.id + ", solutionType=" + this.solutionType + ", solutionName=" + this.solutionName + ", allSolutionVersions=" + this.allSolutionVersions + ", pendingVersionUpdate=" + this.pendingVersionUpdate + ", previousVersionUpdates=" + Arrays.toString(this.previousVersionUpdates) + ")";
    }

    public int hashCode() {
        int result2 = this.id.hashCode();
        result2 = result2 * 31 + this.solutionType.hashCode();
        result2 = result2 * 31 + this.solutionName.hashCode();
        result2 = result2 * 31 + this.allSolutionVersions.hashCode();
        result2 = result2 * 31 + (this.pendingVersionUpdate == null ? 0 : this.pendingVersionUpdate.hashCode());
        result2 = result2 * 31 + Arrays.hashCode(this.previousVersionUpdates);
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SolutionVersionsDTO)) {
            return false;
        }
        SolutionVersionsDTO solutionVersionsDTO = (SolutionVersionsDTO)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)solutionVersionsDTO.id)) {
            return false;
        }
        if (this.solutionType != solutionVersionsDTO.solutionType) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.solutionName, (Object)solutionVersionsDTO.solutionName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.allSolutionVersions, (Object)solutionVersionsDTO.allSolutionVersions)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.pendingVersionUpdate, (Object)solutionVersionsDTO.pendingVersionUpdate)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.previousVersionUpdates, (Object)solutionVersionsDTO.previousVersionUpdates);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/SolutionVersionsDTO$Companion;", "", "()V", "fromSolutionVersions", "Lcom/facebook/business/cloudbridge/hub/graphql/data/SolutionVersionsDTO;", "versions", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionVersions;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    @SourceDebugExtension(value={"SMAP\nSolutionVersionsDTO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SolutionVersionsDTO.kt\ncom/facebook/business/cloudbridge/hub/graphql/data/SolutionVersionsDTO$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,52:1\n11102#2:53\n11437#2,3:54\n11420#2,9:59\n13346#2:68\n13347#2:70\n11429#2:71\n37#3,2:57\n37#3,2:72\n1#4:69\n*S KotlinDebug\n*F\n+ 1 SolutionVersionsDTO.kt\ncom/facebook/business/cloudbridge/hub/graphql/data/SolutionVersionsDTO$Companion\n*L\n32#1:53\n32#1:54,3\n39#1:59,9\n39#1:68\n39#1:70\n39#1:71\n33#1:57,2\n48#1:72,2\n39#1:69\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        /*
         * WARNING - void declaration
         */
        @NotNull
        public final SolutionVersionsDTO fromSolutionVersions(@NotNull SolutionVersions versions) {
            void $this$mapNotNullTo$iv$iv;
            void $this$mapNotNull$iv;
            Collection<VersionDTO> collection;
            void $this$mapTo$iv$iv;
            void $this$map$iv;
            Intrinsics.checkNotNullParameter((Object)versions, (String)"versions");
            BuiltinSolutionVersion[] builtinSolutionVersionArray = versions.getAllVersions();
            VersionDTO versionDTO = VersionDTO.Companion.fromSolutionVersion(versions.getCurrentVersion());
            Object object = versions.getSolutionType();
            String string = versions.getSolutionName();
            BuiltinSolutionType builtinSolutionType = versions.getSolutionType();
            String string2 = versions.getId();
            boolean $i$f$map = false;
            void var4_9 = $this$map$iv;
            Collection destination$iv$iv = new ArrayList(((void)$this$map$iv).length);
            boolean $i$f$mapTo = false;
            int n = ((void)$this$mapTo$iv$iv).length;
            for (int i = 0; i < n; ++i) {
                void it;
                void item$iv$iv;
                void var10_17 = item$iv$iv = $this$mapTo$iv$iv[i];
                collection = destination$iv$iv;
                boolean bl = false;
                collection.add(VersionDTO.Companion.fromSolutionVersion((BuiltinSolutionVersion)it));
            }
            collection = (List)destination$iv$iv;
            Object $this$toTypedArray$iv = (SolutionVersionUpdate[])collection;
            boolean $i$f$toTypedArray = false;
            SolutionVersionUpdate[] thisCollection$iv = $this$toTypedArray$iv;
            VersionDTO[] versionDTOArray = thisCollection$iv.toArray(new VersionDTO[0]);
            VersionDTO versionDTO2 = versionDTO;
            BuiltinSolutionType builtinSolutionType2 = object;
            $this$toTypedArray$iv = versions.getPreviousVersionUpdates();
            PendingVersionUpdateDTO pendingVersionUpdateDTO = PendingVersionUpdateDTO.Companion.fromSolutionVersionUpdate(versions.getPendingVersionUpdate());
            VersionsDTO versionsDTO = new VersionsDTO(builtinSolutionType2, versionDTO2, versionDTOArray);
            boolean $i$f$mapNotNull = false;
            thisCollection$iv = $this$mapNotNull$iv;
            destination$iv$iv = new ArrayList();
            boolean $i$f$mapNotNullTo = false;
            void $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
            boolean $i$f$forEach = false;
            int n2 = ((void)$this$forEach$iv$iv$iv).length;
            for (int i = 0; i < n2; ++i) {
                PreviousVersionUpdateDTO previousVersionUpdateDTO;
                void element$iv$iv$iv;
                void element$iv$iv = element$iv$iv$iv = $this$forEach$iv$iv$iv[i];
                boolean bl = false;
                void it = element$iv$iv;
                boolean bl2 = false;
                switch (WhenMappings.$EnumSwitchMapping$0[it.getStatus().ordinal()]) {
                    case 1: {
                        previousVersionUpdateDTO = SuccessfulVersionUpdateDTO.Companion.fromSolutionVersionUpdate((SolutionVersionUpdate)it);
                        break;
                    }
                    case 2: {
                        previousVersionUpdateDTO = FailedVersionUpdateDTO.Companion.fromSolutionVersionUpdate((SolutionVersionUpdate)it);
                        break;
                    }
                    default: {
                        previousVersionUpdateDTO = null;
                    }
                }
                if (previousVersionUpdateDTO == null) continue;
                PreviousVersionUpdateDTO it$iv$iv = previousVersionUpdateDTO;
                boolean bl3 = false;
                destination$iv$iv.add(it$iv$iv);
            }
            object = (List)destination$iv$iv;
            $this$toTypedArray$iv = (Collection)object;
            $i$f$toTypedArray = false;
            thisCollection$iv = $this$toTypedArray$iv;
            PreviousVersionUpdateDTO[] previousVersionUpdateDTOArray = thisCollection$iv.toArray(new PreviousVersionUpdateDTO[0]);
            PendingVersionUpdateDTO pendingVersionUpdateDTO2 = pendingVersionUpdateDTO;
            VersionsDTO versionsDTO2 = versionsDTO;
            String string3 = string;
            BuiltinSolutionType builtinSolutionType3 = builtinSolutionType;
            String string4 = string2;
            return new SolutionVersionsDTO(string4, builtinSolutionType3, string3, versionsDTO2, pendingVersionUpdateDTO2, previousVersionUpdateDTOArray);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }

        @Metadata(mv={1, 9, 0}, k=3, xi=48)
        public final class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] nArray = new int[SolutionVersionUpdate.Status.values().length];
                try {
                    nArray[SolutionVersionUpdate.Status.SUCCEEDED.ordinal()] = 1;
                }
                catch (NoSuchFieldError noSuchFieldError) {
                    // empty catch block
                }
                try {
                    nArray[SolutionVersionUpdate.Status.FAILED.ordinal()] = 2;
                }
                catch (NoSuchFieldError noSuchFieldError) {
                    // empty catch block
                }
                $EnumSwitchMapping$0 = nArray;
            }
        }
    }
}

