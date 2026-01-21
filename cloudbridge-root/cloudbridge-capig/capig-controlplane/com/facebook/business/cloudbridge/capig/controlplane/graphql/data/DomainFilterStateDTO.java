/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u0000 \u00062\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0006B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/DomainFilterStateDTO;", "", "(Ljava/lang/String;I)V", "PUBLISH", "DROP", "MIXED", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class DomainFilterStateDTO
extends Enum<DomainFilterStateDTO> {
    @NotNull
    public static final Companion Companion;
    public static final /* enum */ DomainFilterStateDTO PUBLISH;
    public static final /* enum */ DomainFilterStateDTO DROP;
    public static final /* enum */ DomainFilterStateDTO MIXED;
    private static final /* synthetic */ DomainFilterStateDTO[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static DomainFilterStateDTO[] values() {
        return (DomainFilterStateDTO[])$VALUES.clone();
    }

    public static DomainFilterStateDTO valueOf(String value) {
        return Enum.valueOf(DomainFilterStateDTO.class, value);
    }

    @NotNull
    public static EnumEntries<DomainFilterStateDTO> getEntries() {
        return $ENTRIES;
    }

    static {
        PUBLISH = new DomainFilterStateDTO();
        DROP = new DomainFilterStateDTO();
        MIXED = new DomainFilterStateDTO();
        $VALUES = domainFilterStateDTOArray = new DomainFilterStateDTO[]{DomainFilterStateDTO.PUBLISH, DomainFilterStateDTO.DROP, DomainFilterStateDTO.MIXED};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
        Companion = new Companion(null);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/DomainFilterStateDTO$Companion;", "", "()V", "from", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/DomainFilterStateDTO;", "name", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
    @SourceDebugExtension(value={"SMAP\nDomainFilterStateDTO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DomainFilterStateDTO.kt\ncom/facebook/business/cloudbridge/capig/controlplane/graphql/data/DomainFilterStateDTO$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,18:1\n1#2:19\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        @Nullable
        public final DomainFilterStateDTO from(@NotNull String name) {
            DomainFilterStateDTO domainFilterStateDTO;
            block1: {
                Intrinsics.checkNotNullParameter((Object)name, (String)"name");
                DomainFilterStateDTO[] domainFilterStateDTOArray = DomainFilterStateDTO.values();
                int n = domainFilterStateDTOArray.length;
                for (int i = 0; i < n; ++i) {
                    DomainFilterStateDTO domainFilterStateDTO2;
                    DomainFilterStateDTO it = domainFilterStateDTO2 = domainFilterStateDTOArray[i];
                    boolean bl = false;
                    if (!Intrinsics.areEqual((Object)it.name(), (Object)name)) continue;
                    domainFilterStateDTO = domainFilterStateDTO2;
                    break block1;
                }
                domainFilterStateDTO = null;
            }
            return domainFilterStateDTO;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

