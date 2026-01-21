/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.extension.service.meters.Meters
 *  io.micrometer.core.instrument.Counter
 *  kotlin.Metadata
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.metrics.eventmetrics;

import com.facebook.business.capig.extension.service.meters.Meters;
import com.facebook.business.cloudbridge.metrics.eventmetrics.InMemoryCountersUtils;
import io.micrometer.core.instrument.Counter;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004J\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004J&\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004J&\u0010\u0013\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0004J\u0016\u0010\u0015\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0004J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0018"}, d2={"Lcom/facebook/business/cloudbridge/metrics/eventmetrics/InMemoryCountersUtils;", "", "()V", "CATEGORY_DELIMITER", "", "EVENT_DELIMITER", "PIXEL_ID_DELIMITER", "logger", "Lmu/KLogger;", "decode", "data", "encode", "getPixelDomainCounter", "Lio/micrometer/core/instrument/Counter;", "meters", "Lcom/facebook/business/capig/extension/service/meters/Meters;", "category", "pixelID", "domainName", "getPixelEventCounter", "eventName", "getProducerCounter", "incProducerEvent", "", "signals.cloudbridge.v2.services.extension.service.extension-service-meters.jar-java17"})
public final class InMemoryCountersUtils {
    @NotNull
    public static final InMemoryCountersUtils INSTANCE = new InMemoryCountersUtils();
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);
    @NotNull
    public static final String CATEGORY_DELIMITER = "category";
    @NotNull
    public static final String PIXEL_ID_DELIMITER = "pixel";
    @NotNull
    public static final String EVENT_DELIMITER = "event";

    private InMemoryCountersUtils() {
    }

    @NotNull
    public final Counter getProducerCounter(@NotNull Meters meters, @NotNull String category) {
        Intrinsics.checkNotNullParameter((Object)meters, (String)"meters");
        Intrinsics.checkNotNullParameter((Object)category, (String)CATEGORY_DELIMITER);
        String[] stringArray = new String[]{CATEGORY_DELIMITER, category};
        return meters.counter("counter", stringArray);
    }

    @NotNull
    public final Counter getPixelEventCounter(@NotNull Meters meters, @NotNull String category, @NotNull String pixelID, @NotNull String eventName) {
        Intrinsics.checkNotNullParameter((Object)meters, (String)"meters");
        Intrinsics.checkNotNullParameter((Object)category, (String)CATEGORY_DELIMITER);
        Intrinsics.checkNotNullParameter((Object)pixelID, (String)"pixelID");
        Intrinsics.checkNotNullParameter((Object)eventName, (String)"eventName");
        String[] stringArray = new String[]{PIXEL_ID_DELIMITER, pixelID, CATEGORY_DELIMITER, category, EVENT_DELIMITER, this.encode(eventName)};
        return meters.counter("counter", stringArray);
    }

    @NotNull
    public final Counter getPixelDomainCounter(@NotNull Meters meters, @NotNull String category, @NotNull String pixelID, @NotNull String domainName) {
        Intrinsics.checkNotNullParameter((Object)meters, (String)"meters");
        Intrinsics.checkNotNullParameter((Object)category, (String)CATEGORY_DELIMITER);
        Intrinsics.checkNotNullParameter((Object)pixelID, (String)"pixelID");
        Intrinsics.checkNotNullParameter((Object)domainName, (String)"domainName");
        String[] stringArray = new String[]{PIXEL_ID_DELIMITER, pixelID, CATEGORY_DELIMITER, category, EVENT_DELIMITER, this.encode(domainName)};
        return meters.counter("domainCounter", stringArray);
    }

    public final void incProducerEvent(@NotNull Meters meters, @NotNull String category) {
        Intrinsics.checkNotNullParameter((Object)meters, (String)"meters");
        Intrinsics.checkNotNullParameter((Object)category, (String)CATEGORY_DELIMITER);
        this.getProducerCounter(meters, category).increment();
        logger.trace((Function0)new Function0<Object>(category){
            final /* synthetic */ String $category;
            {
                this.$category = $category;
                super(0);
            }

            public final Object invoke() {
                return "Incrementing producer counter: category=" + this.$category;
            }
        });
    }

    @NotNull
    public final String encode(@NotNull String data) {
        Intrinsics.checkNotNullParameter((Object)data, (String)"data");
        return StringsKt.replace$default((String)StringsKt.replace$default((String)data, (String)"~", (String)"~0", (boolean)false, (int)4, null), (String)".", (String)"~1", (boolean)false, (int)4, null);
    }

    @NotNull
    public final String decode(@NotNull String data) {
        Intrinsics.checkNotNullParameter((Object)data, (String)"data");
        return StringsKt.replace$default((String)StringsKt.replace$default((String)data, (String)"~1", (String)".", (boolean)false, (int)4, null), (String)"~0", (String)"~", (boolean)false, (int)4, null);
    }
}

