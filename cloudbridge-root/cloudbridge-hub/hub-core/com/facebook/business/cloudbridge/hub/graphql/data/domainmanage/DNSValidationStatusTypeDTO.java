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
package com.facebook.business.cloudbridge.hub.graphql.data.domainmanage;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u0000 \u00062\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0006B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/domainmanage/DNSValidationStatusTypeDTO;", "", "(Ljava/lang/String;I)V", "PENDING_CONFIGURATION", "VALIDATED", "FAILED", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class DNSValidationStatusTypeDTO
extends Enum<DNSValidationStatusTypeDTO> {
    @NotNull
    public static final Companion Companion;
    public static final /* enum */ DNSValidationStatusTypeDTO PENDING_CONFIGURATION;
    public static final /* enum */ DNSValidationStatusTypeDTO VALIDATED;
    public static final /* enum */ DNSValidationStatusTypeDTO FAILED;
    private static final /* synthetic */ DNSValidationStatusTypeDTO[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static DNSValidationStatusTypeDTO[] values() {
        return (DNSValidationStatusTypeDTO[])$VALUES.clone();
    }

    public static DNSValidationStatusTypeDTO valueOf(String value) {
        return Enum.valueOf(DNSValidationStatusTypeDTO.class, value);
    }

    @NotNull
    public static EnumEntries<DNSValidationStatusTypeDTO> getEntries() {
        return $ENTRIES;
    }

    static {
        PENDING_CONFIGURATION = new DNSValidationStatusTypeDTO();
        VALIDATED = new DNSValidationStatusTypeDTO();
        FAILED = new DNSValidationStatusTypeDTO();
        $VALUES = dNSValidationStatusTypeDTOArray = new DNSValidationStatusTypeDTO[]{DNSValidationStatusTypeDTO.PENDING_CONFIGURATION, DNSValidationStatusTypeDTO.VALIDATED, DNSValidationStatusTypeDTO.FAILED};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
        Companion = new Companion(null);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/domainmanage/DNSValidationStatusTypeDTO$Companion;", "", "()V", "from", "Lcom/facebook/business/cloudbridge/hub/graphql/data/domainmanage/DNSValidationStatusTypeDTO;", "name", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    @SourceDebugExtension(value={"SMAP\nDNSValidationStatusTypeDTO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DNSValidationStatusTypeDTO.kt\ncom/facebook/business/cloudbridge/hub/graphql/data/domainmanage/DNSValidationStatusTypeDTO$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,13:1\n1#2:14\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final DNSValidationStatusTypeDTO from(@NotNull String name) {
            DNSValidationStatusTypeDTO dNSValidationStatusTypeDTO;
            DNSValidationStatusTypeDTO dNSValidationStatusTypeDTO2;
            block2: {
                Intrinsics.checkNotNullParameter((Object)name, (String)"name");
                DNSValidationStatusTypeDTO[] dNSValidationStatusTypeDTOArray = DNSValidationStatusTypeDTO.values();
                int n = dNSValidationStatusTypeDTOArray.length;
                for (int i = 0; i < n; ++i) {
                    DNSValidationStatusTypeDTO dNSValidationStatusTypeDTO3;
                    DNSValidationStatusTypeDTO it = dNSValidationStatusTypeDTO3 = dNSValidationStatusTypeDTOArray[i];
                    boolean bl = false;
                    if (!Intrinsics.areEqual((Object)it.name(), (Object)name)) continue;
                    dNSValidationStatusTypeDTO2 = dNSValidationStatusTypeDTO3;
                    break block2;
                }
                dNSValidationStatusTypeDTO2 = dNSValidationStatusTypeDTO = null;
            }
            if (dNSValidationStatusTypeDTO2 == null) {
                dNSValidationStatusTypeDTO = PENDING_CONFIGURATION;
            }
            return dNSValidationStatusTypeDTO;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

