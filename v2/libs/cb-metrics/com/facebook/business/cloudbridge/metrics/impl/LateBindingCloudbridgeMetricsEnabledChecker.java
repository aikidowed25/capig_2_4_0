/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.inject.Inject
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.metrics.impl;

import com.facebook.business.cloudbridge.metrics.impl.CloudbridgeMetricsEnabledChecker;
import java.util.concurrent.atomic.AtomicReference;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Singleton
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0002J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007H\u0016J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0001R\u000e\u0010\u0003\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"}, d2={"Lcom/facebook/business/cloudbridge/metrics/impl/LateBindingCloudbridgeMetricsEnabledChecker;", "Lcom/facebook/business/cloudbridge/metrics/impl/CloudbridgeMetricsEnabledChecker;", "()V", "bootstrappingChecker", "checkerRef", "Ljava/util/concurrent/atomic/AtomicReference;", "isEnabled", "", "name", "", "defaultEnabled", "setChecker", "", "checker", "signals.cloudbridge.v2.libs.cb-metrics.jar-java17"})
public final class LateBindingCloudbridgeMetricsEnabledChecker
implements CloudbridgeMetricsEnabledChecker {
    @NotNull
    private final CloudbridgeMetricsEnabledChecker bootstrappingChecker = LateBindingCloudbridgeMetricsEnabledChecker::bootstrappingChecker$lambda$0;
    @NotNull
    private final AtomicReference<CloudbridgeMetricsEnabledChecker> checkerRef = new AtomicReference<CloudbridgeMetricsEnabledChecker>(this.bootstrappingChecker);

    @Inject
    public LateBindingCloudbridgeMetricsEnabledChecker() {
    }

    @Override
    public boolean isEnabled(@NotNull String name, boolean defaultEnabled) {
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        return this.checkerRef.get().isEnabled(name, defaultEnabled);
    }

    public final void setChecker(@NotNull CloudbridgeMetricsEnabledChecker checker) {
        Intrinsics.checkNotNullParameter((Object)checker, (String)"checker");
        if (!this.checkerRef.compareAndSet(this.bootstrappingChecker, checker)) {
            String string = "Check failed.";
            throw new IllegalStateException(string.toString());
        }
    }

    private static final boolean bootstrappingChecker$lambda$0(String string, boolean bl) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"<anonymous parameter 0>");
        return bl;
    }
}

