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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u0000 \u00062\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0006B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/EventFilterStateDTO;", "", "(Ljava/lang/String;I)V", "PUBLISH", "DROP", "MIXED", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class EventFilterStateDTO
extends Enum<EventFilterStateDTO> {
    @NotNull
    public static final Companion Companion;
    public static final /* enum */ EventFilterStateDTO PUBLISH;
    public static final /* enum */ EventFilterStateDTO DROP;
    public static final /* enum */ EventFilterStateDTO MIXED;
    private static final /* synthetic */ EventFilterStateDTO[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static EventFilterStateDTO[] values() {
        return (EventFilterStateDTO[])$VALUES.clone();
    }

    public static EventFilterStateDTO valueOf(String value) {
        return Enum.valueOf(EventFilterStateDTO.class, value);
    }

    @NotNull
    public static EnumEntries<EventFilterStateDTO> getEntries() {
        return $ENTRIES;
    }

    static {
        PUBLISH = new EventFilterStateDTO();
        DROP = new EventFilterStateDTO();
        MIXED = new EventFilterStateDTO();
        $VALUES = eventFilterStateDTOArray = new EventFilterStateDTO[]{EventFilterStateDTO.PUBLISH, EventFilterStateDTO.DROP, EventFilterStateDTO.MIXED};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
        Companion = new Companion(null);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/EventFilterStateDTO$Companion;", "", "()V", "from", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/EventFilterStateDTO;", "name", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
    @SourceDebugExtension(value={"SMAP\nEventFilterStateDTO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventFilterStateDTO.kt\ncom/facebook/business/cloudbridge/capig/controlplane/graphql/data/EventFilterStateDTO$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,18:1\n1#2:19\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        @Nullable
        public final EventFilterStateDTO from(@NotNull String name) {
            EventFilterStateDTO eventFilterStateDTO;
            block1: {
                Intrinsics.checkNotNullParameter((Object)name, (String)"name");
                EventFilterStateDTO[] eventFilterStateDTOArray = EventFilterStateDTO.values();
                int n = eventFilterStateDTOArray.length;
                for (int i = 0; i < n; ++i) {
                    EventFilterStateDTO eventFilterStateDTO2;
                    EventFilterStateDTO it = eventFilterStateDTO2 = eventFilterStateDTOArray[i];
                    boolean bl = false;
                    if (!Intrinsics.areEqual((Object)it.name(), (Object)name)) continue;
                    eventFilterStateDTO = eventFilterStateDTO2;
                    break block1;
                }
                eventFilterStateDTO = null;
            }
            return eventFilterStateDTO;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

