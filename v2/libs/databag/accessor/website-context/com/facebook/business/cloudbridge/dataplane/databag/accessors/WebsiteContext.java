/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.dataplane.databag.accessors;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J!\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/WebsiteContext;", "", "location", "", "referrer", "(Ljava/lang/String;Ljava/lang/String;)V", "getLocation", "()Ljava/lang/String;", "getReferrer", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.databag.accessor.website-context.jar-java17"})
public final class WebsiteContext {
    @Nullable
    private final String location;
    @Nullable
    private final String referrer;

    public WebsiteContext(@Nullable String location, @Nullable String referrer) {
        this.location = location;
        this.referrer = referrer;
    }

    public /* synthetic */ WebsiteContext(String string, String string2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            string = null;
        }
        if ((n & 2) != 0) {
            string2 = null;
        }
        this(string, string2);
    }

    @Nullable
    public final String getLocation() {
        return this.location;
    }

    @Nullable
    public final String getReferrer() {
        return this.referrer;
    }

    @Nullable
    public final String component1() {
        return this.location;
    }

    @Nullable
    public final String component2() {
        return this.referrer;
    }

    @NotNull
    public final WebsiteContext copy(@Nullable String location, @Nullable String referrer) {
        return new WebsiteContext(location, referrer);
    }

    public static /* synthetic */ WebsiteContext copy$default(WebsiteContext websiteContext, String string, String string2, int n, Object object) {
        if ((n & 1) != 0) {
            string = websiteContext.location;
        }
        if ((n & 2) != 0) {
            string2 = websiteContext.referrer;
        }
        return websiteContext.copy(string, string2);
    }

    @NotNull
    public String toString() {
        return "WebsiteContext(location=" + this.location + ", referrer=" + this.referrer + ")";
    }

    public int hashCode() {
        int result = this.location == null ? 0 : this.location.hashCode();
        result = result * 31 + (this.referrer == null ? 0 : this.referrer.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WebsiteContext)) {
            return false;
        }
        WebsiteContext websiteContext = (WebsiteContext)other;
        if (!Intrinsics.areEqual((Object)this.location, (Object)websiteContext.location)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.referrer, (Object)websiteContext.referrer);
    }

    public WebsiteContext() {
        this(null, null, 3, null);
    }
}

