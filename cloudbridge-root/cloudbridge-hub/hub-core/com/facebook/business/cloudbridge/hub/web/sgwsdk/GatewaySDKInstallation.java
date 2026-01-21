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
package com.facebook.business.cloudbridge.hub.web.sgwsdk;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0014B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/sgwsdk/GatewaySDKInstallation;", "", "result", "Lcom/facebook/business/cloudbridge/hub/web/sgwsdk/GatewaySDKInstallation$InstallationResult;", "message", "", "(Lcom/facebook/business/cloudbridge/hub/web/sgwsdk/GatewaySDKInstallation$InstallationResult;Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "getResult", "()Lcom/facebook/business/cloudbridge/hub/web/sgwsdk/GatewaySDKInstallation$InstallationResult;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "InstallationResult", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class GatewaySDKInstallation {
    @NotNull
    private final InstallationResult result;
    @NotNull
    private final String message;

    public GatewaySDKInstallation(@NotNull InstallationResult result2, @NotNull String message) {
        Intrinsics.checkNotNullParameter((Object)((Object)result2), (String)"result");
        Intrinsics.checkNotNullParameter((Object)message, (String)"message");
        this.result = result2;
        this.message = message;
    }

    public /* synthetic */ GatewaySDKInstallation(InstallationResult installationResult, String string, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 2) != 0) {
            string = "";
        }
        this(installationResult, string);
    }

    @NotNull
    public final InstallationResult getResult() {
        return this.result;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    public final InstallationResult component1() {
        return this.result;
    }

    @NotNull
    public final String component2() {
        return this.message;
    }

    @NotNull
    public final GatewaySDKInstallation copy(@NotNull InstallationResult result2, @NotNull String message) {
        Intrinsics.checkNotNullParameter((Object)((Object)result2), (String)"result");
        Intrinsics.checkNotNullParameter((Object)message, (String)"message");
        return new GatewaySDKInstallation(result2, message);
    }

    public static /* synthetic */ GatewaySDKInstallation copy$default(GatewaySDKInstallation gatewaySDKInstallation, InstallationResult installationResult, String string, int n, Object object) {
        if ((n & 1) != 0) {
            installationResult = gatewaySDKInstallation.result;
        }
        if ((n & 2) != 0) {
            string = gatewaySDKInstallation.message;
        }
        return gatewaySDKInstallation.copy(installationResult, string);
    }

    @NotNull
    public String toString() {
        return "GatewaySDKInstallation(result=" + this.result + ", message=" + this.message + ")";
    }

    public int hashCode() {
        int result2 = this.result.hashCode();
        result2 = result2 * 31 + this.message.hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GatewaySDKInstallation)) {
            return false;
        }
        GatewaySDKInstallation gatewaySDKInstallation = (GatewaySDKInstallation)other;
        if (this.result != gatewaySDKInstallation.result) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.message, (Object)gatewaySDKInstallation.message);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006\u00a8\u0006\b"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/sgwsdk/GatewaySDKInstallation$InstallationResult;", "", "(Ljava/lang/String;I)V", "ERROR", "RUNNING", "TIMEOUT", "COMPLETE", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class InstallationResult
    extends Enum<InstallationResult> {
        @NotNull
        public static final Companion Companion;
        public static final /* enum */ InstallationResult ERROR;
        public static final /* enum */ InstallationResult RUNNING;
        public static final /* enum */ InstallationResult TIMEOUT;
        public static final /* enum */ InstallationResult COMPLETE;
        private static final /* synthetic */ InstallationResult[] $VALUES;
        private static final /* synthetic */ EnumEntries $ENTRIES;

        public static InstallationResult[] values() {
            return (InstallationResult[])$VALUES.clone();
        }

        public static InstallationResult valueOf(String value) {
            return Enum.valueOf(InstallationResult.class, value);
        }

        @NotNull
        public static EnumEntries<InstallationResult> getEntries() {
            return $ENTRIES;
        }

        static {
            ERROR = new InstallationResult();
            RUNNING = new InstallationResult();
            TIMEOUT = new InstallationResult();
            COMPLETE = new InstallationResult();
            $VALUES = installationResultArray = new InstallationResult[]{InstallationResult.ERROR, InstallationResult.RUNNING, InstallationResult.TIMEOUT, InstallationResult.COMPLETE};
            $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
            Companion = new Companion(null);
        }

        @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/sgwsdk/GatewaySDKInstallation$InstallationResult$Companion;", "", "()V", "parse", "Lcom/facebook/business/cloudbridge/hub/web/sgwsdk/GatewaySDKInstallation$InstallationResult;", "value", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
        @SourceDebugExtension(value={"SMAP\nGatewaySDKInstallation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GatewaySDKInstallation.kt\ncom/facebook/business/cloudbridge/hub/web/sgwsdk/GatewaySDKInstallation$InstallationResult$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,21:1\n1310#2,2:22\n*S KotlinDebug\n*F\n+ 1 GatewaySDKInstallation.kt\ncom/facebook/business/cloudbridge/hub/web/sgwsdk/GatewaySDKInstallation$InstallationResult$Companion\n*L\n16#1:22,2\n*E\n"})
        public static final class Companion {
            private Companion() {
            }

            @NotNull
            public final InstallationResult parse(@NotNull String value) {
                InstallationResult installationResult;
                InstallationResult installationResult2;
                block2: {
                    Intrinsics.checkNotNullParameter((Object)value, (String)"value");
                    InstallationResult[] $this$firstOrNull$iv = InstallationResult.values();
                    boolean $i$f$firstOrNull = false;
                    int n = $this$firstOrNull$iv.length;
                    for (int i = 0; i < n; ++i) {
                        InstallationResult element$iv;
                        InstallationResult it = element$iv = $this$firstOrNull$iv[i];
                        boolean bl = false;
                        if (!StringsKt.equals((String)it.name(), (String)value, (boolean)true)) continue;
                        installationResult2 = element$iv;
                        break block2;
                    }
                    installationResult2 = installationResult = null;
                }
                if (installationResult2 == null) {
                    installationResult = ERROR;
                }
                return installationResult;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
                this();
            }
        }
    }
}

