/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.metrics.eventmetrics.Counters
 *  com.meta.business.cloudbridge.pipeline.observers.DiagnosticEventCode
 *  io.vertx.core.json.JsonObject
 *  io.vertx.ext.web.RoutingContext
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.versioning;

import com.facebook.business.cloudbridge.metrics.eventmetrics.Counters;
import com.facebook.business.cloudbridge.versioning.AhSdkApiVersioningHelper;
import com.facebook.business.cloudbridge.versioning.ApiVersions;
import com.meta.business.cloudbridge.pipeline.observers.DiagnosticEventCode;
import io.vertx.core.json.JsonObject;
import io.vertx.ext.web.RoutingContext;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u001e\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0006R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u00020\u0006X\u0086D\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u0006X\u0086D\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u0014\u0010\u000b\u001a\u00020\u0006X\u0086D\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\b\u00a8\u0006\u0019"}, d2={"Lcom/facebook/business/cloudbridge/versioning/AhSdkApiVersioningHelper;", "", "counters", "Lcom/facebook/business/cloudbridge/metrics/eventmetrics/Counters;", "(Lcom/facebook/business/cloudbridge/metrics/eventmetrics/Counters;)V", "invalidServerVersionMessage", "", "getInvalidServerVersionMessage", "()Ljava/lang/String;", "serverNewerMessage", "getServerNewerMessage", "serverOlderMessage", "getServerOlderMessage", "buildVersionResponseForAhSdkOrDefault", "ctx", "Lio/vertx/ext/web/RoutingContext;", "userAgent", "success", "", "getVersionMismatchMessage", "logMismatchVersionForDiagnosticTool", "", "datasetID", "requestApiVersion", "Companion", "signals.cloudbridge.v2.pipeline.sources.capi-event-source.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAhSdkApiVersioningHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AhSdkApiVersioningHelper.kt\ncom/facebook/business/cloudbridge/versioning/AhSdkApiVersioningHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,77:1\n1#2:78\n*E\n"})
public final class AhSdkApiVersioningHelper {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final Counters counters;
    @NotNull
    private final String serverOlderMessage;
    @NotNull
    private final String serverNewerMessage;
    @NotNull
    private final String invalidServerVersionMessage;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public AhSdkApiVersioningHelper(@NotNull Counters counters) {
        Intrinsics.checkNotNullParameter((Object)counters, (String)"counters");
        this.counters = counters;
        this.serverOlderMessage = "Request was sent to a version of the server that is newer than the currently installed server version. Consider updating the server.";
        this.serverNewerMessage = "Request was sent to a version of the server that is older than the currently installed server version. Consider updating the SDK.";
        this.invalidServerVersionMessage = "Request was sent to an invalid version of the server.";
    }

    @NotNull
    public final String getServerOlderMessage() {
        return this.serverOlderMessage;
    }

    @NotNull
    public final String getServerNewerMessage() {
        return this.serverNewerMessage;
    }

    @NotNull
    public final String getInvalidServerVersionMessage() {
        return this.invalidServerVersionMessage;
    }

    @NotNull
    public final String buildVersionResponseForAhSdkOrDefault(@NotNull RoutingContext ctx, @NotNull String userAgent, boolean success) {
        String string;
        Intrinsics.checkNotNullParameter((Object)ctx, (String)"ctx");
        Intrinsics.checkNotNullParameter((Object)userAgent, (String)"userAgent");
        if (StringsKt.contains$default((CharSequence)userAgent, (CharSequence)"AHiOSSDK", (boolean)false, (int)2, null)) {
            String versionMsg = this.getVersionMismatchMessage(ctx);
            Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"success", (Object)String.valueOf(success))};
            Map responseMap = MapsKt.mutableMapOf((Pair[])pairArray);
            String string2 = versionMsg;
            if (string2 != null) {
                String it = string2;
                boolean bl = false;
                if (success) {
                    logger.info((Function0)new Function0<Object>(it){
                        final /* synthetic */ String $it;
                        {
                            this.$it = $it;
                            super(0);
                        }

                        public final Object invoke() {
                            return this.$it;
                        }
                    });
                } else {
                    logger.error((Function0)new Function0<Object>(it){
                        final /* synthetic */ String $it;
                        {
                            this.$it = $it;
                            super(0);
                        }

                        public final Object invoke() {
                            return this.$it;
                        }
                    });
                }
                responseMap.put("info", it);
            }
            String string3 = new JsonObject(responseMap).toString();
            Intrinsics.checkNotNull((Object)string3);
            string = string3;
        } else {
            String string4 = JsonObject.of((String)"success", (Object)String.valueOf(success)).toString();
            Intrinsics.checkNotNull((Object)string4);
            string = string4;
        }
        return string;
    }

    public final void logMismatchVersionForDiagnosticTool(@NotNull String datasetID, @NotNull String requestApiVersion) {
        block4: {
            String code;
            Intrinsics.checkNotNullParameter((Object)datasetID, (String)"datasetID");
            Intrinsics.checkNotNullParameter((Object)requestApiVersion, (String)"requestApiVersion");
            int versionDifference = ApiVersions.Companion.compareVersions(ApiVersions.Companion.getCurrentVersion().getVersionNumber(), requestApiVersion);
            String string = code = (switch (versionDifference) {
                case 1 -> String.valueOf(DiagnosticEventCode.SDK_VERSION_OUTDATED.getCode());
                case -1 -> String.valueOf(DiagnosticEventCode.SERVER_VERSION_OUTDATED.getCode());
                default -> null;
            });
            if (string == null) break block4;
            String it = string;
            boolean bl = false;
            this.counters.incSDKSourceEventError(datasetID, it);
        }
    }

    private final String getVersionMismatchMessage(RoutingContext ctx) {
        String string;
        try {
            String version = ctx.pathParam("version");
            int versionDifference = ApiVersions.Companion.compareVersions(ApiVersions.Companion.getCurrentVersion().getVersionNumber(), version);
            string = switch (versionDifference) {
                case 1 -> this.serverNewerMessage;
                case -1 -> this.serverOlderMessage;
                default -> null;
            };
        }
        catch (IllegalArgumentException e) {
            logger.error((Throwable)e, (Function0)getVersionMismatchMessage.1.INSTANCE);
            string = this.invalidServerVersionMessage;
        }
        catch (Exception e) {
            logger.error((Throwable)e, (Function0)getVersionMismatchMessage.2.INSTANCE);
            string = null;
        }
        return string;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/versioning/AhSdkApiVersioningHelper$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.pipeline.sources.capi-event-source.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

