/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.extension.service.meters.Meters
 *  com.facebook.business.capig.extension.service.meters.MetersTimer
 *  com.github.benmanes.caffeine.cache.Caffeine
 *  com.github.benmanes.caffeine.cache.LoadingCache
 *  com.github.benmanes.caffeine.cache.RemovalCause
 *  io.micrometer.core.instrument.Clock
 *  io.micrometer.core.instrument.Counter
 *  io.micrometer.core.instrument.Meter
 *  javax.inject.Inject
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.metrics.impl;

import com.facebook.business.capig.extension.service.meters.Meters;
import com.facebook.business.capig.extension.service.meters.MetersTimer;
import com.facebook.business.cloudbridge.metrics.impl.CloudbridgeMetricInfo;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.github.benmanes.caffeine.cache.LoadingCache;
import com.github.benmanes.caffeine.cache.RemovalCause;
import io.micrometer.core.instrument.Clock;
import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.Meter;
import java.time.Duration;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Singleton
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0014B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0006\u0010\f\u001a\u00020\rJ\u0016\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u0016\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012RN\u0010\u0005\u001aB\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00070\u0007\u0012\f\u0012\n \b*\u0004\u0018\u00010\t0\t \b* \u0012\f\u0012\n \b*\u0004\u0018\u00010\u00070\u0007\u0012\f\u0012\n \b*\u0004\u0018\u00010\t0\t\u0018\u00010\u00060\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000RN\u0010\n\u001aB\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00070\u0007\u0012\f\u0012\n \b*\u0004\u0018\u00010\u000b0\u000b \b* \u0012\f\u0012\n \b*\u0004\u0018\u00010\u00070\u0007\u0012\f\u0012\n \b*\u0004\u0018\u00010\u000b0\u000b\u0018\u00010\u00060\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/cloudbridge/metrics/impl/CachingCloudbridgeMetricsMeters;", "", "meters", "Lcom/facebook/business/capig/extension/service/meters/Meters;", "(Lcom/facebook/business/capig/extension/service/meters/Meters;)V", "counterCache", "Lcom/github/benmanes/caffeine/cache/LoadingCache;", "Lcom/facebook/business/cloudbridge/metrics/impl/CachingCloudbridgeMetricsMeters$Key;", "kotlin.jvm.PlatformType", "Lio/micrometer/core/instrument/Counter;", "timerCache", "Lcom/facebook/business/capig/extension/service/meters/MetersTimer;", "clock", "Lio/micrometer/core/instrument/Clock;", "counter", "meterName", "", "metricInfo", "Lcom/facebook/business/cloudbridge/metrics/impl/CloudbridgeMetricInfo;", "timer", "Key", "signals.cloudbridge.v2.libs.cb-metrics.jar-java17"})
public final class CachingCloudbridgeMetricsMeters {
    @NotNull
    private final Meters meters;
    private final LoadingCache<Key, MetersTimer> timerCache;
    private final LoadingCache<Key, Counter> counterCache;

    @Inject
    public CachingCloudbridgeMetricsMeters(@NotNull Meters meters) {
        Intrinsics.checkNotNullParameter((Object)meters, (String)"meters");
        this.meters = meters;
        this.timerCache = Caffeine.newBuilder().expireAfterAccess(Duration.ofHours(2L)).evictionListener((arg_0, arg_1, arg_2) -> CachingCloudbridgeMetricsMeters.timerCache$lambda$0((Function3)new Function3<Key, MetersTimer, RemovalCause, Unit>(this){
            final /* synthetic */ CachingCloudbridgeMetricsMeters this$0;
            {
                this.this$0 = $receiver;
                super(3);
            }

            public final void invoke(Key key, MetersTimer value, RemovalCause removalCause) {
                block0: {
                    MetersTimer metersTimer = value;
                    if (metersTimer == null) break block0;
                    MetersTimer metersTimer2 = metersTimer;
                    CachingCloudbridgeMetricsMeters cachingCloudbridgeMetricsMeters = this.this$0;
                    MetersTimer it = metersTimer2;
                    boolean bl = false;
                    CachingCloudbridgeMetricsMeters.access$getMeters$p(cachingCloudbridgeMetricsMeters).remove((Meter)it.getTimer());
                }
            }
        }, arg_0, arg_1, arg_2)).build(arg_0 -> CachingCloudbridgeMetricsMeters.timerCache$lambda$1((Function1)new Function1<Key, MetersTimer>(this){
            final /* synthetic */ CachingCloudbridgeMetricsMeters this$0;
            {
                this.this$0 = $receiver;
                super(1);
            }

            public final MetersTimer invoke(Key key) {
                String[] stringArray = new String[]{"name", key.getName(), "context", key.getContext()};
                return CachingCloudbridgeMetricsMeters.access$getMeters$p(this.this$0).timer(key.getMeterName(), stringArray);
            }
        }, arg_0));
        this.counterCache = Caffeine.newBuilder().expireAfterAccess(Duration.ofHours(2L)).evictionListener((arg_0, arg_1, arg_2) -> CachingCloudbridgeMetricsMeters.counterCache$lambda$2((Function3)new Function3<Key, Counter, RemovalCause, Unit>(this){
            final /* synthetic */ CachingCloudbridgeMetricsMeters this$0;
            {
                this.this$0 = $receiver;
                super(3);
            }

            public final void invoke(Key key, Counter value, RemovalCause removalCause) {
                block0: {
                    Counter counter = value;
                    if (counter == null) break block0;
                    Counter counter2 = counter;
                    CachingCloudbridgeMetricsMeters cachingCloudbridgeMetricsMeters = this.this$0;
                    Counter it = counter2;
                    boolean bl = false;
                    CachingCloudbridgeMetricsMeters.access$getMeters$p(cachingCloudbridgeMetricsMeters).remove((Meter)it);
                }
            }
        }, arg_0, arg_1, arg_2)).build(arg_0 -> CachingCloudbridgeMetricsMeters.counterCache$lambda$3((Function1)new Function1<Key, Counter>(this){
            final /* synthetic */ CachingCloudbridgeMetricsMeters this$0;
            {
                this.this$0 = $receiver;
                super(1);
            }

            public final Counter invoke(Key key) {
                String[] stringArray = new String[]{"name", key.getName(), "context", key.getContext()};
                return CachingCloudbridgeMetricsMeters.access$getMeters$p(this.this$0).counter(key.getMeterName(), stringArray);
            }
        }, arg_0));
    }

    @NotNull
    public final Counter counter(@NotNull String meterName, @NotNull CloudbridgeMetricInfo metricInfo) {
        Intrinsics.checkNotNullParameter((Object)meterName, (String)"meterName");
        Intrinsics.checkNotNullParameter((Object)metricInfo, (String)"metricInfo");
        Object object = this.counterCache.get((Object)new Key(meterName, metricInfo));
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (Counter)object;
    }

    @NotNull
    public final MetersTimer timer(@NotNull String meterName, @NotNull CloudbridgeMetricInfo metricInfo) {
        Intrinsics.checkNotNullParameter((Object)meterName, (String)"meterName");
        Intrinsics.checkNotNullParameter((Object)metricInfo, (String)"metricInfo");
        Object object = this.timerCache.get((Object)new Key(meterName, metricInfo));
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (MetersTimer)object;
    }

    @NotNull
    public final Clock clock() {
        return this.meters.clock();
    }

    private static final void timerCache$lambda$0(Function3 $tmp0, Object p0, Object p1, RemovalCause p2) {
        $tmp0.invoke(p0, p1, (Object)p2);
    }

    private static final MetersTimer timerCache$lambda$1(Function1 $tmp0, Object p0) {
        return (MetersTimer)$tmp0.invoke(p0);
    }

    private static final void counterCache$lambda$2(Function3 $tmp0, Object p0, Object p1, RemovalCause p2) {
        $tmp0.invoke(p0, p1, (Object)p2);
    }

    private static final Counter counterCache$lambda$3(Function1 $tmp0, Object p0) {
        return (Counter)$tmp0.invoke(p0);
    }

    public static final /* synthetic */ Meters access$getMeters$p(CachingCloudbridgeMetricsMeters $this) {
        return $this.meters;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001J\t\u0010\u0017\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0007\u001a\u00020\u00038F\u00a2\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\tR\u0011\u0010\r\u001a\u00020\u00038F\u00a2\u0006\u0006\u001a\u0004\b\u000e\u0010\t\u00a8\u0006\u0018"}, d2={"Lcom/facebook/business/cloudbridge/metrics/impl/CachingCloudbridgeMetricsMeters$Key;", "", "meterName", "", "info", "Lcom/facebook/business/cloudbridge/metrics/impl/CloudbridgeMetricInfo;", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/metrics/impl/CloudbridgeMetricInfo;)V", "context", "getContext", "()Ljava/lang/String;", "getInfo", "()Lcom/facebook/business/cloudbridge/metrics/impl/CloudbridgeMetricInfo;", "getMeterName", "name", "getName", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.cb-metrics.jar-java17"})
    private static final class Key {
        @NotNull
        private final String meterName;
        @NotNull
        private final CloudbridgeMetricInfo info;

        public Key(@NotNull String meterName, @NotNull CloudbridgeMetricInfo info) {
            Intrinsics.checkNotNullParameter((Object)meterName, (String)"meterName");
            Intrinsics.checkNotNullParameter((Object)info, (String)"info");
            this.meterName = meterName;
            this.info = info;
        }

        @NotNull
        public final String getMeterName() {
            return this.meterName;
        }

        @NotNull
        public final CloudbridgeMetricInfo getInfo() {
            return this.info;
        }

        @NotNull
        public final String getName() {
            return this.info.getName();
        }

        @NotNull
        public final String getContext() {
            String string = this.info.getContext();
            if (string == null) {
                string = "instance";
            }
            return string;
        }

        @NotNull
        public final String component1() {
            return this.meterName;
        }

        @NotNull
        public final CloudbridgeMetricInfo component2() {
            return this.info;
        }

        @NotNull
        public final Key copy(@NotNull String meterName, @NotNull CloudbridgeMetricInfo info) {
            Intrinsics.checkNotNullParameter((Object)meterName, (String)"meterName");
            Intrinsics.checkNotNullParameter((Object)info, (String)"info");
            return new Key(meterName, info);
        }

        public static /* synthetic */ Key copy$default(Key key, String string, CloudbridgeMetricInfo cloudbridgeMetricInfo, int n, Object object) {
            if ((n & 1) != 0) {
                string = key.meterName;
            }
            if ((n & 2) != 0) {
                cloudbridgeMetricInfo = key.info;
            }
            return key.copy(string, cloudbridgeMetricInfo);
        }

        @NotNull
        public String toString() {
            return "Key(meterName=" + this.meterName + ", info=" + this.info + ")";
        }

        public int hashCode() {
            int result = this.meterName.hashCode();
            result = result * 31 + this.info.hashCode();
            return result;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Key)) {
                return false;
            }
            Key key = (Key)other;
            if (!Intrinsics.areEqual((Object)this.meterName, (Object)key.meterName)) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.info, (Object)key.info);
        }
    }
}

