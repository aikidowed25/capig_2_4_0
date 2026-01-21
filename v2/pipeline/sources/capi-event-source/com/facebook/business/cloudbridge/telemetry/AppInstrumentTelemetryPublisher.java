/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.telemetry.app.AppInstrumentTelemetryProcessor
 *  io.vertx.core.json.JsonObject
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.telemetry;

import com.facebook.business.cloudbridge.telemetry.AppInstrumentTelemetryPublisher;
import com.facebook.business.cloudbridge.telemetry.app.AppInstrumentTelemetryProcessor;
import io.vertx.core.json.JsonObject;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0086@\u00a2\u0006\u0002\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/telemetry/AppInstrumentTelemetryPublisher;", "", "appInstrumentTelemetryProcessor", "Lcom/facebook/business/cloudbridge/telemetry/app/AppInstrumentTelemetryProcessor;", "(Lcom/facebook/business/cloudbridge/telemetry/app/AppInstrumentTelemetryProcessor;)V", "log", "", "event", "Lio/vertx/core/json/JsonObject;", "(Lio/vertx/core/json/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.pipeline.sources.capi-event-source.jar-java17"})
public class AppInstrumentTelemetryPublisher {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final AppInstrumentTelemetryProcessor appInstrumentTelemetryProcessor;
    @NotNull
    private static final String ID = "id";
    @NotNull
    private static final String CRASH_SHIELD_KEY = "crash_shield";
    @NotNull
    private static final String CRASH_REPORT_KEY = "crash_reports";
    @NotNull
    private static final String TELEMETRY_REPORT_KEY = "telemetry_report";
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public AppInstrumentTelemetryPublisher(@NotNull AppInstrumentTelemetryProcessor appInstrumentTelemetryProcessor) {
        Intrinsics.checkNotNullParameter((Object)appInstrumentTelemetryProcessor, (String)"appInstrumentTelemetryProcessor");
        this.appInstrumentTelemetryProcessor = appInstrumentTelemetryProcessor;
    }

    @Nullable
    public final Object log(@NotNull JsonObject event, @NotNull Continuation<? super Unit> $completion) {
        if (!event.containsKey(ID) || !event.containsKey(CRASH_SHIELD_KEY) && !event.containsKey(CRASH_REPORT_KEY) && !event.containsKey(TELEMETRY_REPORT_KEY)) {
            logger.warn((Function0)new Function0<Object>(event){
                final /* synthetic */ JsonObject $event;
                {
                    this.$event = $event;
                    super(0);
                }

                public final Object invoke() {
                    return "App instrument received invalid data " + this.$event;
                }
            });
            return Unit.INSTANCE;
        }
        logger.info((Function0)new Function0<Object>(event){
            final /* synthetic */ JsonObject $event;
            {
                this.$event = $event;
                super(0);
            }

            public final Object invoke() {
                return "App instrument received data " + this.$event;
            }
        });
        if (event.containsKey(CRASH_REPORT_KEY) || event.containsKey(CRASH_SHIELD_KEY)) {
            Object object = this.appInstrumentTelemetryProcessor.processCrashData(event, $completion);
            if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return object;
            }
            return Unit.INSTANCE;
        }
        Object object = this.appInstrumentTelemetryProcessor.processTelemetryData(event, $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2={"Lcom/facebook/business/cloudbridge/telemetry/AppInstrumentTelemetryPublisher$Companion;", "", "()V", "CRASH_REPORT_KEY", "", "CRASH_SHIELD_KEY", "ID", "TELEMETRY_REPORT_KEY", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.pipeline.sources.capi-event-source.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

