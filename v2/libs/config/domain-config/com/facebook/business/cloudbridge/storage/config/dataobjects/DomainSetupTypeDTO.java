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
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006\u00a8\u0006\b"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DomainSetupTypeDTO;", "", "(Ljava/lang/String;I)V", "CLOUDFLARE", "ACM", "GCP_LB", "EMPTY", "Companion", "signals.cloudbridge.v2.libs.config.domain-config.jar-java17"})
public final class DomainSetupTypeDTO
extends Enum<DomainSetupTypeDTO> {
    @NotNull
    public static final Companion Companion;
    public static final /* enum */ DomainSetupTypeDTO CLOUDFLARE;
    public static final /* enum */ DomainSetupTypeDTO ACM;
    public static final /* enum */ DomainSetupTypeDTO GCP_LB;
    public static final /* enum */ DomainSetupTypeDTO EMPTY;
    private static final /* synthetic */ DomainSetupTypeDTO[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static DomainSetupTypeDTO[] values() {
        return (DomainSetupTypeDTO[])$VALUES.clone();
    }

    public static DomainSetupTypeDTO valueOf(String value) {
        return Enum.valueOf(DomainSetupTypeDTO.class, value);
    }

    @NotNull
    public static EnumEntries<DomainSetupTypeDTO> getEntries() {
        return $ENTRIES;
    }

    static {
        CLOUDFLARE = new DomainSetupTypeDTO();
        ACM = new DomainSetupTypeDTO();
        GCP_LB = new DomainSetupTypeDTO();
        EMPTY = new DomainSetupTypeDTO();
        $VALUES = domainSetupTypeDTOArray = new DomainSetupTypeDTO[]{DomainSetupTypeDTO.CLOUDFLARE, DomainSetupTypeDTO.ACM, DomainSetupTypeDTO.GCP_LB, DomainSetupTypeDTO.EMPTY};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
        Companion = new Companion(null);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DomainSetupTypeDTO$Companion;", "", "()V", "from", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DomainSetupTypeDTO;", "name", "", "signals.cloudbridge.v2.libs.config.domain-config.jar-java17"})
    @SourceDebugExtension(value={"SMAP\nDomainSetupTypeDTO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DomainSetupTypeDTO.kt\ncom/facebook/business/cloudbridge/storage/config/dataobjects/DomainSetupTypeDTO$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,13:1\n1#2:14\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final DomainSetupTypeDTO from(@NotNull String name) {
            DomainSetupTypeDTO domainSetupTypeDTO;
            Object v0;
            block2: {
                Intrinsics.checkNotNullParameter((Object)name, (String)"name");
                Iterable iterable = (Iterable)DomainSetupTypeDTO.getEntries();
                for (Object t : iterable) {
                    DomainSetupTypeDTO it = (DomainSetupTypeDTO)((Object)t);
                    boolean bl = false;
                    if (!Intrinsics.areEqual((Object)it.name(), (Object)name)) continue;
                    v0 = t;
                    break block2;
                }
                v0 = null;
            }
            if ((domainSetupTypeDTO = (DomainSetupTypeDTO)v0) == null) {
                domainSetupTypeDTO = EMPTY;
            }
            return domainSetupTypeDTO;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

