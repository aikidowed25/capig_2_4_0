/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.versioning.providers;

import com.facebook.business.cloudbridge.versioning.ApiVersionProvider;
import com.facebook.business.cloudbridge.versioning.ApiVersions;
import com.facebook.business.cloudbridge.versioning.versions.ApiVersionChangesV1;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J \u0010\u0005\u001a\u001a\u0012\u0004\u0012\u00020\u0007\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00060\u0006H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/versioning/providers/SDKApiVersionProviders;", "Lcom/facebook/business/cloudbridge/versioning/ApiVersionProvider;", "apiVersionChanges", "Lcom/facebook/business/cloudbridge/versioning/versions/ApiVersionChangesV1;", "(Lcom/facebook/business/cloudbridge/versioning/versions/ApiVersionChangesV1;)V", "getVersionToChangeMap", "", "Lcom/facebook/business/cloudbridge/versioning/ApiVersions;", "", "signals.cloudbridge.v2.pipeline.sources.capi-event-source.jar-java17"})
public final class SDKApiVersionProviders
implements ApiVersionProvider {
    @NotNull
    private final ApiVersionChangesV1 apiVersionChanges;

    @Inject
    public SDKApiVersionProviders(@NotNull ApiVersionChangesV1 apiVersionChanges) {
        Intrinsics.checkNotNullParameter((Object)apiVersionChanges, (String)"apiVersionChanges");
        this.apiVersionChanges = apiVersionChanges;
    }

    @Override
    @NotNull
    public Map<ApiVersions, Map<String, String>> getVersionToChangeMap() {
        Pair[] pairArray = new Pair[]{TuplesKt.to((Object)((Object)ApiVersions.V1_0), this.apiVersionChanges.getChangeDescriptionsMap())};
        Map map = MapsKt.mutableMapOf((Pair[])pairArray);
        return map;
    }
}

