/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.serialization.InitJsonKt
 *  io.vertx.core.Vertx
 *  io.vertx.core.VertxOptions
 *  io.vertx.core.file.FileSystemOptions
 *  io.vertx.core.logging.SLF4JLogDelegateFactory
 *  io.vertx.core.metrics.MetricsOptions
 *  kotlin.Metadata
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.Intrinsics
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.vertx;

import com.facebook.business.cloudbridge.serialization.InitJsonKt;
import com.facebook.business.cloudbridge.vertx.CloudbridgeVertxFactory;
import io.vertx.core.Vertx;
import io.vertx.core.VertxOptions;
import io.vertx.core.file.FileSystemOptions;
import io.vertx.core.logging.SLF4JLogDelegateFactory;
import io.vertx.core.metrics.MetricsOptions;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0006H\u0002J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/vertx/CloudbridgeVertxFactory;", "", "()V", "logger", "Lmu/KLogger;", "setupLogger", "", "startVertx", "Lio/vertx/core/Vertx;", "metricsOptions", "Lio/vertx/core/metrics/MetricsOptions;", "signals.cloudbridge.cloudbridge-root.cloudbridge-utils.cloudbridge-apps.jar-java17"})
public final class CloudbridgeVertxFactory {
    @NotNull
    public static final CloudbridgeVertxFactory INSTANCE = new CloudbridgeVertxFactory();
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);

    private CloudbridgeVertxFactory() {
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final Vertx startVertx(@NotNull MetricsOptions metricsOptions) {
        Vertx vertx2;
        void $this$startVertx_u24lambda_u241_u24lambda_u240;
        FileSystemOptions fileSystemOptions;
        VertxOptions vertxOptions;
        Intrinsics.checkNotNullParameter((Object)metricsOptions, (String)"metricsOptions");
        this.setupLogger();
        InitJsonKt.initJson();
        VertxOptions $this$startVertx_u24lambda_u241 = vertxOptions = new VertxOptions();
        boolean bl = false;
        $this$startVertx_u24lambda_u241.setMetricsOptions(metricsOptions);
        FileSystemOptions fileSystemOptions2 = fileSystemOptions = new FileSystemOptions();
        VertxOptions vertxOptions2 = $this$startVertx_u24lambda_u241;
        boolean bl2 = false;
        $this$startVertx_u24lambda_u241_u24lambda_u240.setClassPathResolvingEnabled(true);
        $this$startVertx_u24lambda_u241_u24lambda_u240.setFileCachingEnabled(true);
        vertxOptions2.setFileSystemOptions(fileSystemOptions);
        VertxOptions vertxOpts = vertxOptions;
        try {
            vertx2 = Vertx.vertx((VertxOptions)vertxOpts);
        }
        catch (Throwable t) {
            logger.error(t, (Function0)startVertx.vertx.1.INSTANCE);
            System.exit(1);
            throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
        }
        Vertx vertx3 = vertx2;
        vertx3.exceptionHandler(CloudbridgeVertxFactory::startVertx$lambda$2);
        Intrinsics.checkNotNull((Object)vertx3);
        return vertx3;
    }

    private final void setupLogger() {
        String logFactory = System.getProperty("vertx.logger-delegate-factory-class-name");
        if (logFactory == null) {
            System.setProperty("vertx.logger-delegate-factory-class-name", SLF4JLogDelegateFactory.class.getName());
            logger.debug((Function0)setupLogger.1.INSTANCE);
        } else {
            logger.debug((Function0)new Function0<Object>(logFactory){
                final /* synthetic */ String $logFactory;
                {
                    this.$logFactory = $logFactory;
                    super(0);
                }

                public final Object invoke() {
                    return "LogFactory already set " + this.$logFactory;
                }
            });
        }
    }

    private static final void startVertx$lambda$2(Throwable evt) {
        logger.error(evt, (Function0)startVertx.1.1.INSTANCE);
    }
}

