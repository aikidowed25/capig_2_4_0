/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.collections.SetsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  org.apache.commons.validator.routines.InetAddressValidator
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.capig.common.vertx;

import java.net.URI;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.apache.commons.validator.routines.InetAddressValidator;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000\u0016\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u001a\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0002\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b"}, d2={"extraRestrictedHosts", "", "", "getFirstValidIpAddress", "ipAddresses", "isUrlHostRestricted", "", "url", "signals.cloudbridge.v2.libs.common.v2-common-vertx.jar-java17"})
@SourceDebugExtension(value={"SMAP\nIpAddress.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IpAddress.kt\ncom/facebook/business/capig/common/vertx/IpAddressKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,33:1\n295#2,2:34\n*S KotlinDebug\n*F\n+ 1 IpAddress.kt\ncom/facebook/business/capig/common/vertx/IpAddressKt\n*L\n12#1:34,2\n*E\n"})
public final class IpAddressKt {
    @NotNull
    private static final Set<String> extraRestrictedHosts;

    @Nullable
    public static final String getFirstValidIpAddress(@Nullable String ipAddresses) {
        String string;
        String string2 = ipAddresses;
        if (string2 != null) {
            Object v1;
            block3: {
                String it = string2;
                boolean bl = false;
                InetAddressValidator validator = InetAddressValidator.getInstance();
                String[] stringArray = new String[]{","};
                List ipList = StringsKt.split$default((CharSequence)ipAddresses, (String[])stringArray, (boolean)false, (int)0, (int)6, null);
                Iterable $this$firstOrNull$iv = ipList;
                boolean $i$f$firstOrNull = false;
                for (Object element$iv : $this$firstOrNull$iv) {
                    String it2 = (String)element$iv;
                    boolean bl2 = false;
                    if (!validator.isValid(((Object)StringsKt.trim((CharSequence)it2)).toString())) continue;
                    v1 = element$iv;
                    break block3;
                }
                v1 = null;
            }
            String string3 = v1;
            string = string3 != null ? ((Object)StringsKt.trim((CharSequence)string3)).toString() : null;
        } else {
            string = null;
        }
        return string;
    }

    public static final boolean isUrlHostRestricted(@NotNull String url) {
        String host;
        Intrinsics.checkNotNullParameter((Object)url, (String)"url");
        String string = host = new URI(url).getHost();
        Intrinsics.checkNotNull((Object)string);
        String string2 = string.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"toLowerCase(...)");
        if (extraRestrictedHosts.contains(string2)) {
            return true;
        }
        InetAddressValidator validator = InetAddressValidator.getInstance();
        if (host != null && StringsKt.startsWith$default((String)host, (String)"[", (boolean)false, (int)2, null) && StringsKt.endsWith$default((String)host, (String)"]", (boolean)false, (int)2, null)) {
            String string3 = host;
            int n = 1;
            int n2 = host.length() - 1;
            String string4 = string3.substring(n, n2);
            Intrinsics.checkNotNullExpressionValue((Object)string4, (String)"substring(...)");
            host = string4;
        }
        return validator.isValid(host);
    }

    static {
        Object[] objectArray = new String[]{"localhost", "metadata.goog", "metadata.google.internal"};
        extraRestrictedHosts = SetsKt.setOf((Object[])objectArray);
    }
}

