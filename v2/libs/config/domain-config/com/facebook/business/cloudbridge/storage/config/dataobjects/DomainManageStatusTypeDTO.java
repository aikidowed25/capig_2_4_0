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
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b\u00a8\u0006\n"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DomainManageStatusTypeDTO;", "", "(Ljava/lang/String;I)V", "DOMAIN_NOT_SELECTED", "DOMAIN_SELECTED", "DNS_VALIDATED", "CERTIFICATE_ISSUED", "CERTIFICATE_BOUND_TO_LB", "CERTIFICATE_BOUND_TO_LB_WITH_AUTO_RENEW", "Companion", "signals.cloudbridge.v2.libs.config.domain-config.jar-java17"})
public final class DomainManageStatusTypeDTO
extends Enum<DomainManageStatusTypeDTO> {
    @NotNull
    public static final Companion Companion;
    public static final /* enum */ DomainManageStatusTypeDTO DOMAIN_NOT_SELECTED;
    public static final /* enum */ DomainManageStatusTypeDTO DOMAIN_SELECTED;
    public static final /* enum */ DomainManageStatusTypeDTO DNS_VALIDATED;
    public static final /* enum */ DomainManageStatusTypeDTO CERTIFICATE_ISSUED;
    public static final /* enum */ DomainManageStatusTypeDTO CERTIFICATE_BOUND_TO_LB;
    public static final /* enum */ DomainManageStatusTypeDTO CERTIFICATE_BOUND_TO_LB_WITH_AUTO_RENEW;
    private static final /* synthetic */ DomainManageStatusTypeDTO[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static DomainManageStatusTypeDTO[] values() {
        return (DomainManageStatusTypeDTO[])$VALUES.clone();
    }

    public static DomainManageStatusTypeDTO valueOf(String value) {
        return Enum.valueOf(DomainManageStatusTypeDTO.class, value);
    }

    @NotNull
    public static EnumEntries<DomainManageStatusTypeDTO> getEntries() {
        return $ENTRIES;
    }

    static {
        DOMAIN_NOT_SELECTED = new DomainManageStatusTypeDTO();
        DOMAIN_SELECTED = new DomainManageStatusTypeDTO();
        DNS_VALIDATED = new DomainManageStatusTypeDTO();
        CERTIFICATE_ISSUED = new DomainManageStatusTypeDTO();
        CERTIFICATE_BOUND_TO_LB = new DomainManageStatusTypeDTO();
        CERTIFICATE_BOUND_TO_LB_WITH_AUTO_RENEW = new DomainManageStatusTypeDTO();
        $VALUES = domainManageStatusTypeDTOArray = new DomainManageStatusTypeDTO[]{DomainManageStatusTypeDTO.DOMAIN_NOT_SELECTED, DomainManageStatusTypeDTO.DOMAIN_SELECTED, DomainManageStatusTypeDTO.DNS_VALIDATED, DomainManageStatusTypeDTO.CERTIFICATE_ISSUED, DomainManageStatusTypeDTO.CERTIFICATE_BOUND_TO_LB, DomainManageStatusTypeDTO.CERTIFICATE_BOUND_TO_LB_WITH_AUTO_RENEW};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
        Companion = new Companion(null);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DomainManageStatusTypeDTO$Companion;", "", "()V", "from", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DomainManageStatusTypeDTO;", "name", "", "signals.cloudbridge.v2.libs.config.domain-config.jar-java17"})
    @SourceDebugExtension(value={"SMAP\nDomainManageStatusTypeDTO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DomainManageStatusTypeDTO.kt\ncom/facebook/business/cloudbridge/storage/config/dataobjects/DomainManageStatusTypeDTO$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,15:1\n1#2:16\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        @Nullable
        public final DomainManageStatusTypeDTO from(@NotNull String name) {
            Object v0;
            block1: {
                Intrinsics.checkNotNullParameter((Object)name, (String)"name");
                Iterable iterable = (Iterable)DomainManageStatusTypeDTO.getEntries();
                for (Object t : iterable) {
                    DomainManageStatusTypeDTO it = (DomainManageStatusTypeDTO)((Object)t);
                    boolean bl = false;
                    if (!Intrinsics.areEqual((Object)it.name(), (Object)name)) continue;
                    v0 = t;
                    break block1;
                }
                v0 = null;
            }
            return v0;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

