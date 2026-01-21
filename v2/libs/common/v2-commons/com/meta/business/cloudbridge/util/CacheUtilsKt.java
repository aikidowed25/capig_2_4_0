/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.github.benmanes.caffeine.cache.Caffeine
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.time.Duration
 *  kotlin.time.DurationKt
 *  kotlin.time.DurationUnit
 */
package com.meta.business.cloudbridge.util;

import com.github.benmanes.caffeine.cache.Caffeine;
import java.time.Duration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001ad\u0010\u0000\u001aB\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002 \u0003* \u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0018\u00010\u00010\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u0007\u0010\b\u0082\u0002\u0007\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006\t"}, d2={"defaultCache", "Lcom/github/benmanes/caffeine/cache/Caffeine;", "", "kotlin.jvm.PlatformType", "refreshTTL", "Lkotlin/time/Duration;", "expireTTL", "defaultCache-QTBD994", "(JJ)Lcom/github/benmanes/caffeine/cache/Caffeine;", "signals.cloudbridge.v2.libs.common.v2-commons.jar-java17"})
public final class CacheUtilsKt {
    public static final Caffeine<Object, Object> defaultCache-QTBD994(long refreshTTL, long expireTTL) {
        Caffeine caffeine = Caffeine.newBuilder();
        long l = refreshTTL;
        int n = kotlin.time.Duration.getNanosecondsComponent-impl((long)l);
        long l2 = kotlin.time.Duration.getInWholeSeconds-impl((long)l);
        Duration duration = Duration.ofSeconds(l2, n);
        Intrinsics.checkNotNullExpressionValue((Object)duration, (String)"toComponents-impl(...)");
        Caffeine caffeine2 = caffeine.refreshAfterWrite(duration);
        l = expireTTL;
        n = kotlin.time.Duration.getNanosecondsComponent-impl((long)l);
        l2 = kotlin.time.Duration.getInWholeSeconds-impl((long)l);
        Duration duration2 = Duration.ofSeconds(l2, n);
        Intrinsics.checkNotNullExpressionValue((Object)duration2, (String)"toComponents-impl(...)");
        return caffeine2.expireAfterWrite(duration2);
    }

    public static /* synthetic */ Caffeine defaultCache-QTBD994$default(long l, long l2, int n, Object object) {
        if ((n & 1) != 0) {
            l = DurationKt.toDuration((int)10, (DurationUnit)DurationUnit.MINUTES);
        }
        if ((n & 2) != 0) {
            l2 = DurationKt.toDuration((int)15, (DurationUnit)DurationUnit.MINUTES);
        }
        return CacheUtilsKt.defaultCache-QTBD994(l, l2);
    }
}

