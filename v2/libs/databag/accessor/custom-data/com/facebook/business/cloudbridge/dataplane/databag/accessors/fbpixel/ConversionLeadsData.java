/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  com.fasterxml.jackson.annotation.JsonValue
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.dataplane.databag.accessors.fbpixel;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0014B\u001d\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J!\u0010\r\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/fbpixel/ConversionLeadsData;", "", "leadEventSource", "", "eventSource", "Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/fbpixel/ConversionLeadsData$EventSource;", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/fbpixel/ConversionLeadsData$EventSource;)V", "getEventSource", "()Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/fbpixel/ConversionLeadsData$EventSource;", "getLeadEventSource", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "EventSource", "signals.cloudbridge.v2.libs.databag.accessor.custom-data.jar-java17"})
public final class ConversionLeadsData {
    @Nullable
    private final String leadEventSource;
    @Nullable
    private final EventSource eventSource;

    public ConversionLeadsData(@JsonProperty(value="lead_event_source") @Nullable String leadEventSource, @JsonProperty(value="event_source") @Nullable EventSource eventSource) {
        this.leadEventSource = leadEventSource;
        this.eventSource = eventSource;
    }

    public /* synthetic */ ConversionLeadsData(String string, EventSource eventSource, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            string = null;
        }
        if ((n & 2) != 0) {
            eventSource = null;
        }
        this(string, eventSource);
    }

    @Nullable
    public final String getLeadEventSource() {
        return this.leadEventSource;
    }

    @Nullable
    public final EventSource getEventSource() {
        return this.eventSource;
    }

    @Nullable
    public final String component1() {
        return this.leadEventSource;
    }

    @Nullable
    public final EventSource component2() {
        return this.eventSource;
    }

    @NotNull
    public final ConversionLeadsData copy(@JsonProperty(value="lead_event_source") @Nullable String leadEventSource, @JsonProperty(value="event_source") @Nullable EventSource eventSource) {
        return new ConversionLeadsData(leadEventSource, eventSource);
    }

    public static /* synthetic */ ConversionLeadsData copy$default(ConversionLeadsData conversionLeadsData, String string, EventSource eventSource, int n, Object object) {
        if ((n & 1) != 0) {
            string = conversionLeadsData.leadEventSource;
        }
        if ((n & 2) != 0) {
            eventSource = conversionLeadsData.eventSource;
        }
        return conversionLeadsData.copy(string, eventSource);
    }

    @NotNull
    public String toString() {
        return "ConversionLeadsData(leadEventSource=" + this.leadEventSource + ", eventSource=" + this.eventSource + ")";
    }

    public int hashCode() {
        int result = this.leadEventSource == null ? 0 : this.leadEventSource.hashCode();
        result = result * 31 + (this.eventSource == null ? 0 : this.eventSource.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConversionLeadsData)) {
            return false;
        }
        ConversionLeadsData conversionLeadsData = (ConversionLeadsData)other;
        if (!Intrinsics.areEqual((Object)this.leadEventSource, (Object)conversionLeadsData.leadEventSource)) {
            return false;
        }
        return this.eventSource == conversionLeadsData.eventSource;
    }

    public ConversionLeadsData() {
        this(null, null, 3, null);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\u0003H\u0016R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\b\u00a8\u0006\n"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/fbpixel/ConversionLeadsData$EventSource;", "", "eventSource", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getEventSource", "()Ljava/lang/String;", "toString", "CRM", "Companion", "signals.cloudbridge.v2.libs.databag.accessor.custom-data.jar-java17"})
    public static final class EventSource
    extends Enum<EventSource> {
        @NotNull
        public static final Companion Companion;
        @JsonValue
        @NotNull
        private final String eventSource;
        public static final /* enum */ EventSource CRM;
        private static final /* synthetic */ EventSource[] $VALUES;
        private static final /* synthetic */ EnumEntries $ENTRIES;

        private EventSource(String eventSource) {
            this.eventSource = eventSource;
        }

        @NotNull
        public final String getEventSource() {
            return this.eventSource;
        }

        @NotNull
        public String toString() {
            return this.eventSource;
        }

        public static EventSource[] values() {
            return (EventSource[])$VALUES.clone();
        }

        public static EventSource valueOf(String value) {
            return Enum.valueOf(EventSource.class, value);
        }

        @NotNull
        public static EnumEntries<EventSource> getEntries() {
            return $ENTRIES;
        }

        static {
            CRM = new EventSource("crm");
            $VALUES = eventSourceArray = new EventSource[]{EventSource.CRM};
            $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
            Companion = new Companion(null);
        }

        @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/fbpixel/ConversionLeadsData$EventSource$Companion;", "", "()V", "from", "Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/fbpixel/ConversionLeadsData$EventSource;", "type", "", "signals.cloudbridge.v2.libs.databag.accessor.custom-data.jar-java17"})
        @SourceDebugExtension(value={"SMAP\nConversionLeadsDataBagItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConversionLeadsDataBagItem.kt\ncom/facebook/business/cloudbridge/dataplane/databag/accessors/fbpixel/ConversionLeadsData$EventSource$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,26:1\n1#2:27\n*E\n"})
        public static final class Companion {
            private Companion() {
            }

            @Nullable
            public final EventSource from(@Nullable String type) {
                EventSource eventSource;
                block1: {
                    EventSource[] eventSourceArray = EventSource.values();
                    int n = eventSourceArray.length;
                    for (int i = 0; i < n; ++i) {
                        EventSource eventSource2;
                        EventSource it = eventSource2 = eventSourceArray[i];
                        boolean bl = false;
                        if (!Intrinsics.areEqual((Object)it.getEventSource(), (Object)type)) continue;
                        eventSource = eventSource2;
                        break block1;
                    }
                    eventSource = null;
                }
                return eventSource;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
                this();
            }
        }
    }
}

