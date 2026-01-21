/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.collections.MapsKt
 *  kotlin.collections.SetsKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.versioning.versions;

import com.facebook.business.cloudbridge.versioning.ApiVersionChanges;
import com.facebook.business.cloudbridge.versioning.ApiVersions;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\u0014\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006H\u0016J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\tH\u0016J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\tH\u0016J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\tH\u0016\u00a8\u0006\f"}, d2={"Lcom/facebook/business/cloudbridge/versioning/versions/ApiVersionChangesV1;", "Lcom/facebook/business/cloudbridge/versioning/ApiVersionChanges;", "()V", "getAPIVersion", "Lcom/facebook/business/cloudbridge/versioning/ApiVersions;", "getChangeDescriptionsMap", "", "", "getChangedBehaviorChangeNames", "", "getDeprecationChangeNames", "getNewFeatureChangeNames", "signals.cloudbridge.v2.pipeline.sources.capi-event-source.jar-java17"})
public final class ApiVersionChangesV1
implements ApiVersionChanges {
    @Inject
    public ApiVersionChangesV1() {
    }

    @NotNull
    public final ApiVersions getAPIVersion() {
        return ApiVersions.V1_0;
    }

    @Override
    @NotNull
    public Set<String> getChangedBehaviorChangeNames() {
        return SetsKt.emptySet();
    }

    @Override
    @NotNull
    public Set<String> getNewFeatureChangeNames() {
        return SetsKt.emptySet();
    }

    @Override
    @NotNull
    public Set<String> getDeprecationChangeNames() {
        return SetsKt.emptySet();
    }

    @Override
    @NotNull
    public Map<String, String> getChangeDescriptionsMap() {
        return MapsKt.emptyMap();
    }
}

