/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.assisted.AssistedFactory
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl;

import com.facebook.business.cloudbridge.cb.telemetry.impl.drivers.NamespacedPodsMeticsDriver;
import dagger.assisted.AssistedFactory;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@AssistedFactory
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\u001b\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&\u00a2\u0006\u0002\u0010\u0007\u00a8\u0006\b"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/NamespacedPodMeticsDriverFactory;", "", "create", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/drivers/NamespacedPodsMeticsDriver;", "namespaces", "", "", "([Ljava/lang/String;)Lcom/facebook/business/cloudbridge/cb/telemetry/impl/drivers/NamespacedPodsMeticsDriver;", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
public interface NamespacedPodMeticsDriverFactory {
    @NotNull
    public NamespacedPodsMeticsDriver create(@NotNull String[] var1);
}

