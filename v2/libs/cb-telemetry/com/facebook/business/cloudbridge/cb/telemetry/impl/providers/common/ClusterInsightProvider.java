/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cb.telemetry.MetricsProvider
 *  com.facebook.business.cloudbridge.infra.core.BuildType
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  io.vertx.core.json.JsonObject
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.ArraysKt
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.Charsets
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl.providers.common;

import com.facebook.business.cloudbridge.cb.telemetry.MetricsProvider;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.common.ClusterInsightProvider;
import com.facebook.business.cloudbridge.infra.core.BuildType;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import io.vertx.core.json.JsonObject;
import java.security.MessageDigest;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\u000e\u0010\b\u001a\u00020\tH\u0096@\u00a2\u0006\u0002\u0010\nJ\b\u0010\u000b\u001a\u00020\u0006H\u0016J\b\u0010\f\u001a\u00020\u0006H\u0002J\b\u0010\r\u001a\u00020\u0006H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/common/ClusterInsightProvider;", "Lcom/facebook/business/cloudbridge/cb/telemetry/MetricsProvider;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "(Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;)V", "getBuildType", "", "getClusterName", "getMetrics", "Lio/vertx/core/json/JsonObject;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getName", "getProjectId", "getRegion", "Companion", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
public final class ClusterInsightProvider
implements MetricsProvider {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private static final String HASH_ALGO = "MD5";

    @Inject
    public ClusterInsightProvider(@NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        this.clusterMetadata = clusterMetadata;
    }

    @NotNull
    public String getName() {
        return "cluster_insight_provider";
    }

    private final String getRegion() {
        return this.clusterMetadata.getClusterRegion();
    }

    private final String getClusterName() {
        return this.clusterMetadata.getClusterName();
    }

    private final String getProjectId() {
        String string;
        if (((CharSequence)this.clusterMetadata.getProjectID()).length() == 0) {
            string = "";
        } else {
            MessageDigest messageDigest = MessageDigest.getInstance(HASH_ALGO);
            String string2 = this.clusterMetadata.getProjectID();
            byte[] byArray = string2.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue((Object)byArray, (String)"getBytes(...)");
            byte[] byArray2 = messageDigest.digest(byArray);
            Intrinsics.checkNotNullExpressionValue((Object)byArray2, (String)"digest(...)");
            string = ArraysKt.joinToString$default((byte[])byArray2, (CharSequence)"", null, null, (int)0, null, (Function1)getProjectId.1.INSTANCE, (int)30, null);
        }
        return string;
    }

    private final String getBuildType() {
        return this.clusterMetadata.getBuildType() == BuildType.UNKNOWN ? "" : this.clusterMetadata.getBuildType().getValue();
    }

    @Nullable
    public Object getMetrics(@NotNull Continuation<? super JsonObject> $completion) {
        Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"region", (Object)this.getRegion()), TuplesKt.to((Object)"cluster_name", (Object)this.getClusterName()), TuplesKt.to((Object)"top_diff", (Object)this.clusterMetadata.getTopDiff())};
        Map metrics = MapsKt.mutableMapOf((Pair[])pairArray);
        if (((CharSequence)this.getProjectId()).length() > 0) {
            metrics.put("project_id", this.getProjectId());
        }
        if (((CharSequence)this.getBuildType()).length() > 0) {
            metrics.put("build_type", this.getBuildType());
        }
        return new JsonObject(MapsKt.toMap((Map)metrics));
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/common/ClusterInsightProvider$Companion;", "", "()V", "HASH_ALGO", "", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

