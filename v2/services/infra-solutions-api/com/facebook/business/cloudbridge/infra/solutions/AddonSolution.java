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
 */
package com.facebook.business.cloudbridge.infra.solutions;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/AddonSolution;", "", "solutionId", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getSolutionId", "()Ljava/lang/String;", "SGWSDK", "Companion", "signals.cloudbridge.v2.services.infra-solutions-api.jar-java17"})
public final class AddonSolution
extends Enum<AddonSolution> {
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final String solutionId;
    public static final /* enum */ AddonSolution SGWSDK;
    private static final /* synthetic */ AddonSolution[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    private AddonSolution(String solutionId) {
        this.solutionId = solutionId;
    }

    @NotNull
    public final String getSolutionId() {
        return this.solutionId;
    }

    public static AddonSolution[] values() {
        return (AddonSolution[])$VALUES.clone();
    }

    public static AddonSolution valueOf(String value) {
        return Enum.valueOf(AddonSolution.class, value);
    }

    @NotNull
    public static EnumEntries<AddonSolution> getEntries() {
        return $ENTRIES;
    }

    static {
        SGWSDK = new AddonSolution("sgwsdk");
        $VALUES = addonSolutionArray = new AddonSolution[]{AddonSolution.SGWSDK};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
        Companion = new Companion(null);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/AddonSolution$Companion;", "", "()V", "parse", "Lcom/facebook/business/cloudbridge/infra/solutions/AddonSolution;", "solutionId", "", "signals.cloudbridge.v2.services.infra-solutions-api.jar-java17"})
    @SourceDebugExtension(value={"SMAP\nAddonSolutions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddonSolutions.kt\ncom/facebook/business/cloudbridge/infra/solutions/AddonSolution$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,20:1\n1310#2,2:21\n*S KotlinDebug\n*F\n+ 1 AddonSolutions.kt\ncom/facebook/business/cloudbridge/infra/solutions/AddonSolution$Companion\n*L\n15#1:21,2\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final AddonSolution parse(@NotNull String solutionId) {
            AddonSolution addonSolution;
            block2: {
                Intrinsics.checkNotNullParameter((Object)solutionId, (String)"solutionId");
                AddonSolution[] $this$firstOrNull$iv = AddonSolution.values();
                boolean $i$f$firstOrNull = false;
                int n = $this$firstOrNull$iv.length;
                for (int i = 0; i < n; ++i) {
                    AddonSolution element$iv;
                    AddonSolution it = element$iv = $this$firstOrNull$iv[i];
                    boolean bl = false;
                    if (!StringsKt.equals((String)it.getSolutionId(), (String)solutionId, (boolean)true)) continue;
                    addonSolution = element$iv;
                    break block2;
                }
                addonSolution = null;
            }
            if (addonSolution == null) {
                throw new IllegalArgumentException("No addon solution matches solutionId " + solutionId);
            }
            return addonSolution;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

