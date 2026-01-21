/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.data.domainmanage;

import com.facebook.business.cloudbridge.hub.graphql.data.domainmanage.ContentSecurityPolicy;
import com.facebook.business.cloudbridge.hub.graphql.data.domainmanage.ContentSecurityPolicyCheckType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\bH\u00c6\u0003J1\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bH\u00c6\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0019\u001a\u00020\u001aH\u00d6\u0001J\t\u0010\u001b\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\r\u00a8\u0006\u001c"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/domainmanage/ContentSecurityPolicyCheckResult;", "", "sourceDomain", "", "targetDomain", "status", "Lcom/facebook/business/cloudbridge/hub/graphql/data/domainmanage/ContentSecurityPolicyCheckType;", "evaluatedPolicy", "Lcom/facebook/business/cloudbridge/hub/graphql/data/domainmanage/ContentSecurityPolicy;", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/hub/graphql/data/domainmanage/ContentSecurityPolicyCheckType;Lcom/facebook/business/cloudbridge/hub/graphql/data/domainmanage/ContentSecurityPolicy;)V", "getEvaluatedPolicy", "()Lcom/facebook/business/cloudbridge/hub/graphql/data/domainmanage/ContentSecurityPolicy;", "getSourceDomain", "()Ljava/lang/String;", "getStatus", "()Lcom/facebook/business/cloudbridge/hub/graphql/data/domainmanage/ContentSecurityPolicyCheckType;", "getTargetDomain", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class ContentSecurityPolicyCheckResult {
    @NotNull
    private final String sourceDomain;
    @NotNull
    private final String targetDomain;
    @NotNull
    private final ContentSecurityPolicyCheckType status;
    @NotNull
    private final ContentSecurityPolicy evaluatedPolicy;

    public ContentSecurityPolicyCheckResult(@NotNull String sourceDomain, @NotNull String targetDomain, @NotNull ContentSecurityPolicyCheckType status2, @NotNull ContentSecurityPolicy evaluatedPolicy) {
        Intrinsics.checkNotNullParameter((Object)sourceDomain, (String)"sourceDomain");
        Intrinsics.checkNotNullParameter((Object)targetDomain, (String)"targetDomain");
        Intrinsics.checkNotNullParameter((Object)((Object)status2), (String)"status");
        Intrinsics.checkNotNullParameter((Object)((Object)evaluatedPolicy), (String)"evaluatedPolicy");
        this.sourceDomain = sourceDomain;
        this.targetDomain = targetDomain;
        this.status = status2;
        this.evaluatedPolicy = evaluatedPolicy;
    }

    @NotNull
    public final String getSourceDomain() {
        return this.sourceDomain;
    }

    @NotNull
    public final String getTargetDomain() {
        return this.targetDomain;
    }

    @NotNull
    public final ContentSecurityPolicyCheckType getStatus() {
        return this.status;
    }

    @NotNull
    public final ContentSecurityPolicy getEvaluatedPolicy() {
        return this.evaluatedPolicy;
    }

    @NotNull
    public final String component1() {
        return this.sourceDomain;
    }

    @NotNull
    public final String component2() {
        return this.targetDomain;
    }

    @NotNull
    public final ContentSecurityPolicyCheckType component3() {
        return this.status;
    }

    @NotNull
    public final ContentSecurityPolicy component4() {
        return this.evaluatedPolicy;
    }

    @NotNull
    public final ContentSecurityPolicyCheckResult copy(@NotNull String sourceDomain, @NotNull String targetDomain, @NotNull ContentSecurityPolicyCheckType status2, @NotNull ContentSecurityPolicy evaluatedPolicy) {
        Intrinsics.checkNotNullParameter((Object)sourceDomain, (String)"sourceDomain");
        Intrinsics.checkNotNullParameter((Object)targetDomain, (String)"targetDomain");
        Intrinsics.checkNotNullParameter((Object)((Object)status2), (String)"status");
        Intrinsics.checkNotNullParameter((Object)((Object)evaluatedPolicy), (String)"evaluatedPolicy");
        return new ContentSecurityPolicyCheckResult(sourceDomain, targetDomain, status2, evaluatedPolicy);
    }

    public static /* synthetic */ ContentSecurityPolicyCheckResult copy$default(ContentSecurityPolicyCheckResult contentSecurityPolicyCheckResult, String string, String string2, ContentSecurityPolicyCheckType contentSecurityPolicyCheckType, ContentSecurityPolicy contentSecurityPolicy, int n, Object object) {
        if ((n & 1) != 0) {
            string = contentSecurityPolicyCheckResult.sourceDomain;
        }
        if ((n & 2) != 0) {
            string2 = contentSecurityPolicyCheckResult.targetDomain;
        }
        if ((n & 4) != 0) {
            contentSecurityPolicyCheckType = contentSecurityPolicyCheckResult.status;
        }
        if ((n & 8) != 0) {
            contentSecurityPolicy = contentSecurityPolicyCheckResult.evaluatedPolicy;
        }
        return contentSecurityPolicyCheckResult.copy(string, string2, contentSecurityPolicyCheckType, contentSecurityPolicy);
    }

    @NotNull
    public String toString() {
        return "ContentSecurityPolicyCheckResult(sourceDomain=" + this.sourceDomain + ", targetDomain=" + this.targetDomain + ", status=" + this.status + ", evaluatedPolicy=" + this.evaluatedPolicy + ")";
    }

    public int hashCode() {
        int result2 = this.sourceDomain.hashCode();
        result2 = result2 * 31 + this.targetDomain.hashCode();
        result2 = result2 * 31 + this.status.hashCode();
        result2 = result2 * 31 + this.evaluatedPolicy.hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContentSecurityPolicyCheckResult)) {
            return false;
        }
        ContentSecurityPolicyCheckResult contentSecurityPolicyCheckResult = (ContentSecurityPolicyCheckResult)other;
        if (!Intrinsics.areEqual((Object)this.sourceDomain, (Object)contentSecurityPolicyCheckResult.sourceDomain)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.targetDomain, (Object)contentSecurityPolicyCheckResult.targetDomain)) {
            return false;
        }
        if (this.status != contentSecurityPolicyCheckResult.status) {
            return false;
        }
        return this.evaluatedPolicy == contentSecurityPolicyCheckResult.evaluatedPolicy;
    }
}

