/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.commons.web;

import java.net.InetAddress;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/commons/web/CIDR;", "", "network", "", "networkMask", "([B[B)V", "matches", "", "address", "Ljava/net/InetAddress;", "Companion", "signals.cloudbridge.v2.libs.common.v2-commons.jar-java17"})
public final class CIDR {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final byte[] network;
    @NotNull
    private final byte[] networkMask;

    public CIDR(@NotNull byte[] network, @NotNull byte[] networkMask) {
        Intrinsics.checkNotNullParameter((Object)network, (String)"network");
        Intrinsics.checkNotNullParameter((Object)networkMask, (String)"networkMask");
        this.network = network;
        this.networkMask = networkMask;
    }

    public final boolean matches(@NotNull InetAddress address) {
        Intrinsics.checkNotNullParameter((Object)address, (String)"address");
        if (address.getAddress().length != this.network.length) {
            return false;
        }
        int n = address.getAddress().length;
        int n2 = 0;
        while (n2 < n) {
            int i = n2++;
            boolean bl = false;
            if ((byte)(address.getAddress()[i] & this.networkMask[i]) == (byte)(this.network[i] & this.networkMask[i])) continue;
            return false;
        }
        return true;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/commons/web/CIDR$Companion;", "", "()V", "create", "Lcom/facebook/business/cloudbridge/commons/web/CIDR;", "str", "", "signals.cloudbridge.v2.libs.common.v2-commons.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final CIDR create(@NotNull String str) {
            Intrinsics.checkNotNullParameter((Object)str, (String)"str");
            String[] stringArray = new String[]{"/"};
            List split = StringsKt.split$default((CharSequence)str, (String[])stringArray, (boolean)false, (int)0, (int)6, null);
            byte[] address = InetAddress.getByName((String)split.get(0)).getAddress();
            int maskLen = Integer.parseInt((String)split.get(1));
            byte[] mask = new byte[address.length];
            int n = 0;
            while (n < maskLen) {
                int it = n++;
                boolean bl = false;
                int byteIdx = it / 8;
                int bitIdx = 7 - it % 8;
                mask[byteIdx] = (byte)(mask[byteIdx] | (byte)Math.pow(2.0, bitIdx));
            }
            Intrinsics.checkNotNull((Object)address);
            return new CIDR(address, mask);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

