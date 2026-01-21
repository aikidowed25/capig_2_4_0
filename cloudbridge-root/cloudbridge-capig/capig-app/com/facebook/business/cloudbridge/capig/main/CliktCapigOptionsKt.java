/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.Charsets
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.capig.main;

import com.facebook.business.cloudbridge.capig.main.CapigMetadata;
import java.util.Base64;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000\u0018\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0002\u001a \u0010\u0006\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00072\u0006\u0010\b\u001a\u00020\u0001H\u0002\u001a\u0016\u0010\t\u001a\u00020\n*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0007\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"CAPIG_HOST_DEFAULT", "", "CAPIG_PORT_DEFAULT", "DEFAULT_CONVERSIONS_API_GATEWAY_PIPELINE_WORKER_POOL_SIZE", "decodeBase64", "encoded", "getRequired", "", "key", "toCapigMetadata", "Lcom/facebook/business/cloudbridge/capig/main/CapigMetadata;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-app.jar-java17"})
@SourceDebugExtension(value={"SMAP\nCliktCapigOptions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CliktCapigOptions.kt\ncom/facebook/business/cloudbridge/capig/main/CliktCapigOptionsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,71:1\n1#2:72\n*E\n"})
public final class CliktCapigOptionsKt {
    @NotNull
    public static final String CAPIG_HOST_DEFAULT = "0.0.0.0";
    @NotNull
    public static final String CAPIG_PORT_DEFAULT = "8080";
    @NotNull
    public static final String DEFAULT_CONVERSIONS_API_GATEWAY_PIPELINE_WORKER_POOL_SIZE = "4";

    private static final String getRequired(Map<String, String> $this$getRequired, String key) {
        String string = $this$getRequired.get(key);
        if (string == null) {
            boolean bl = false;
            String string2 = "missing required env key " + key;
            throw new IllegalArgumentException(string2.toString());
        }
        return string;
    }

    private static final String decodeBase64(String encoded) {
        byte[] byArray = Base64.getDecoder().decode(encoded);
        Intrinsics.checkNotNullExpressionValue((Object)byArray, (String)"decode(...)");
        byte[] byArray2 = byArray;
        return ((Object)StringsKt.trim((CharSequence)new String(byArray2, Charsets.UTF_8))).toString();
    }

    @NotNull
    public static final CapigMetadata toCapigMetadata(@NotNull Map<String, String> $this$toCapigMetadata) {
        Intrinsics.checkNotNullParameter($this$toCapigMetadata, (String)"<this>");
        return new CapigMetadata($this$toCapigMetadata.getOrDefault("CAPIG_HOST_OVERRIDE", CAPIG_HOST_DEFAULT), Integer.parseInt($this$toCapigMetadata.getOrDefault("CAPIG_PORT_OVERRIDE", CAPIG_PORT_DEFAULT)), CliktCapigOptionsKt.decodeBase64(CliktCapigOptionsKt.getRequired($this$toCapigMetadata, "APP_SECRET")), Integer.parseInt($this$toCapigMetadata.getOrDefault("CONVERSIONS_API_GATEWAY_PIPELINE_WORKER_POOL_SIZE", DEFAULT_CONVERSIONS_API_GATEWAY_PIPELINE_WORKER_POOL_SIZE)));
    }
}

