/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.Charsets
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.infra.core;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.MessageDigest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\b\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/BucketIndex;", "", "()V", "get", "", "minBucketIndex", "maxBucketIndex", "identifier", "", "signals.cloudbridge.v2.services.infra-core-api.jar-java17"})
public final class BucketIndex {
    @NotNull
    public static final BucketIndex INSTANCE = new BucketIndex();

    private BucketIndex() {
    }

    public final int get(int minBucketIndex, int maxBucketIndex, @NotNull String identifier) {
        Intrinsics.checkNotNullParameter((Object)identifier, (String)"identifier");
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        String string = identifier;
        byte[] byArray = string.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue((Object)byArray, (String)"getBytes(...)");
        byte[] hashBytes = digest.digest(byArray);
        int firstIntOfHash = ByteBuffer.wrap(hashBytes).order(ByteOrder.LITTLE_ENDIAN).asIntBuffer().get(0);
        int numBuckets = maxBucketIndex - minBucketIndex + 1;
        return Math.floorMod(firstIntOfHash, numBuckets) + minBucketIndex;
    }
}

