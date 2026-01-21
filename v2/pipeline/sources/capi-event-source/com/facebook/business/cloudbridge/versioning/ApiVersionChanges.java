/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.versioning;

import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003H&J\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006H&J\u000e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006H&J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006H&\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/versioning/ApiVersionChanges;", "", "getChangeDescriptionsMap", "", "", "getChangedBehaviorChangeNames", "", "getDeprecationChangeNames", "getNewFeatureChangeNames", "signals.cloudbridge.v2.pipeline.sources.capi-event-source.jar-java17"})
public interface ApiVersionChanges {
    @NotNull
    public Set<String> getChangedBehaviorChangeNames();

    @NotNull
    public Set<String> getNewFeatureChangeNames();

    @NotNull
    public Set<String> getDeprecationChangeNames();

    @NotNull
    public Map<String, String> getChangeDescriptionsMap();
}

