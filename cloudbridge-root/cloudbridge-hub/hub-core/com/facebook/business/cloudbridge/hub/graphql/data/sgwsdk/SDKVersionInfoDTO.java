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
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.data.sgwsdk;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0014B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/sgwsdk/SDKVersionInfoDTO;", "", "state", "Lcom/facebook/business/cloudbridge/hub/graphql/data/sgwsdk/SDKVersionInfoDTO$STATE;", "version", "", "(Lcom/facebook/business/cloudbridge/hub/graphql/data/sgwsdk/SDKVersionInfoDTO$STATE;Ljava/lang/String;)V", "getState", "()Lcom/facebook/business/cloudbridge/hub/graphql/data/sgwsdk/SDKVersionInfoDTO$STATE;", "getVersion", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "STATE", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class SDKVersionInfoDTO {
    @NotNull
    private final STATE state;
    @NotNull
    private final String version;

    public SDKVersionInfoDTO(@NotNull STATE state, @NotNull String version) {
        Intrinsics.checkNotNullParameter((Object)((Object)state), (String)"state");
        Intrinsics.checkNotNullParameter((Object)version, (String)"version");
        this.state = state;
        this.version = version;
    }

    public /* synthetic */ SDKVersionInfoDTO(STATE sTATE, String string, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            sTATE = STATE.DISABLED;
        }
        if ((n & 2) != 0) {
            string = "0.0.0";
        }
        this(sTATE, string);
    }

    @NotNull
    public final STATE getState() {
        return this.state;
    }

    @NotNull
    public final String getVersion() {
        return this.version;
    }

    @NotNull
    public final STATE component1() {
        return this.state;
    }

    @NotNull
    public final String component2() {
        return this.version;
    }

    @NotNull
    public final SDKVersionInfoDTO copy(@NotNull STATE state, @NotNull String version) {
        Intrinsics.checkNotNullParameter((Object)((Object)state), (String)"state");
        Intrinsics.checkNotNullParameter((Object)version, (String)"version");
        return new SDKVersionInfoDTO(state, version);
    }

    public static /* synthetic */ SDKVersionInfoDTO copy$default(SDKVersionInfoDTO sDKVersionInfoDTO, STATE sTATE, String string, int n, Object object) {
        if ((n & 1) != 0) {
            sTATE = sDKVersionInfoDTO.state;
        }
        if ((n & 2) != 0) {
            string = sDKVersionInfoDTO.version;
        }
        return sDKVersionInfoDTO.copy(sTATE, string);
    }

    @NotNull
    public String toString() {
        return "SDKVersionInfoDTO(state=" + this.state + ", version=" + this.version + ")";
    }

    public int hashCode() {
        int result2 = this.state.hashCode();
        result2 = result2 * 31 + this.version.hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDKVersionInfoDTO)) {
            return false;
        }
        SDKVersionInfoDTO sDKVersionInfoDTO = (SDKVersionInfoDTO)other;
        if (this.state != sDKVersionInfoDTO.state) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.version, (Object)sDKVersionInfoDTO.version);
    }

    public SDKVersionInfoDTO() {
        this(null, null, 3, null);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u0000 \u00062\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0006B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/sgwsdk/SDKVersionInfoDTO$STATE;", "", "(Ljava/lang/String;I)V", "DISABLED", "NOT_INSTALLED", "INSTALLED", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class STATE
    extends Enum<STATE> {
        @NotNull
        public static final Companion Companion;
        public static final /* enum */ STATE DISABLED;
        public static final /* enum */ STATE NOT_INSTALLED;
        public static final /* enum */ STATE INSTALLED;
        private static final /* synthetic */ STATE[] $VALUES;
        private static final /* synthetic */ EnumEntries $ENTRIES;

        public static STATE[] values() {
            return (STATE[])$VALUES.clone();
        }

        public static STATE valueOf(String value) {
            return Enum.valueOf(STATE.class, value);
        }

        @NotNull
        public static EnumEntries<STATE> getEntries() {
            return $ENTRIES;
        }

        static {
            DISABLED = new STATE();
            NOT_INSTALLED = new STATE();
            INSTALLED = new STATE();
            $VALUES = sTATEArray = new STATE[]{STATE.DISABLED, STATE.NOT_INSTALLED, STATE.INSTALLED};
            $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
            Companion = new Companion(null);
        }

        @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/sgwsdk/SDKVersionInfoDTO$STATE$Companion;", "", "()V", "parse", "Lcom/facebook/business/cloudbridge/hub/graphql/data/sgwsdk/SDKVersionInfoDTO$STATE;", "value", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
        @SourceDebugExtension(value={"SMAP\nSDKVersionInfoDTO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SDKVersionInfoDTO.kt\ncom/facebook/business/cloudbridge/hub/graphql/data/sgwsdk/SDKVersionInfoDTO$STATE$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,27:1\n1310#2,2:28\n*S KotlinDebug\n*F\n+ 1 SDKVersionInfoDTO.kt\ncom/facebook/business/cloudbridge/hub/graphql/data/sgwsdk/SDKVersionInfoDTO$STATE$Companion\n*L\n22#1:28,2\n*E\n"})
        public static final class Companion {
            private Companion() {
            }

            @NotNull
            public final STATE parse(@NotNull String value) {
                STATE sTATE;
                STATE sTATE2;
                block2: {
                    Intrinsics.checkNotNullParameter((Object)value, (String)"value");
                    STATE[] $this$firstOrNull$iv = STATE.values();
                    boolean $i$f$firstOrNull = false;
                    int n = $this$firstOrNull$iv.length;
                    for (int i = 0; i < n; ++i) {
                        STATE element$iv;
                        STATE it = element$iv = $this$firstOrNull$iv[i];
                        boolean bl = false;
                        if (!StringsKt.equals((String)it.name(), (String)value, (boolean)true)) continue;
                        sTATE2 = element$iv;
                        break block2;
                    }
                    sTATE2 = sTATE = null;
                }
                if (sTATE2 == null) {
                    sTATE = DISABLED;
                }
                return sTATE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
                this();
            }
        }
    }
}

