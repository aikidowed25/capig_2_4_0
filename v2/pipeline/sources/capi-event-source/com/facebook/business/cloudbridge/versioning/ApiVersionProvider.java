/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.versioning;

import com.facebook.business.cloudbridge.versioning.ApiVersions;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00030\u0003H&\u00a8\u0006\u0006"}, d2={"Lcom/facebook/business/cloudbridge/versioning/ApiVersionProvider;", "", "getVersionToChangeMap", "", "Lcom/facebook/business/cloudbridge/versioning/ApiVersions;", "", "signals.cloudbridge.v2.pipeline.sources.capi-event-source.jar-java17"})
public interface ApiVersionProvider {
    @NotNull
    public Map<ApiVersions, Map<String, String>> getVersionToChangeMap();
}

