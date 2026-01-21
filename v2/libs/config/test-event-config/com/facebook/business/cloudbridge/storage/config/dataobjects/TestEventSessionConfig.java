/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.BaseConfigObject
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import com.facebook.business.cloudbridge.storage.config.dataobjects.BaseConfigObject;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u00d6\u0003J\b\u0010\u0012\u001a\u00020\u0005H\u0016J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001J\t\u0010\u0015\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0016"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/TestEventSessionConfig;", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/BaseConfigObject;", "expireSeconds", "", "sessionCode", "", "(JLjava/lang/String;)V", "getExpireSeconds", "()J", "getSessionCode", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "getKey", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.config.test-event-config.jar-java17"})
public final class TestEventSessionConfig
extends BaseConfigObject {
    private final long expireSeconds;
    @NotNull
    private final String sessionCode;

    public TestEventSessionConfig(@JsonProperty(value="EXPIRE_SECONDS") long expireSeconds, @JsonProperty(value="SESSION_CODE") @NotNull String sessionCode) {
        Intrinsics.checkNotNullParameter((Object)sessionCode, (String)"sessionCode");
        this.expireSeconds = expireSeconds;
        this.sessionCode = sessionCode;
    }

    public final long getExpireSeconds() {
        return this.expireSeconds;
    }

    @NotNull
    public final String getSessionCode() {
        return this.sessionCode;
    }

    @NotNull
    public String getKey() {
        return "TEST_EVENT_SESSION_CONFIG";
    }

    public final long component1() {
        return this.expireSeconds;
    }

    @NotNull
    public final String component2() {
        return this.sessionCode;
    }

    @NotNull
    public final TestEventSessionConfig copy(@JsonProperty(value="EXPIRE_SECONDS") long expireSeconds, @JsonProperty(value="SESSION_CODE") @NotNull String sessionCode) {
        Intrinsics.checkNotNullParameter((Object)sessionCode, (String)"sessionCode");
        return new TestEventSessionConfig(expireSeconds, sessionCode);
    }

    public static /* synthetic */ TestEventSessionConfig copy$default(TestEventSessionConfig testEventSessionConfig, long l, String string, int n, Object object) {
        if ((n & 1) != 0) {
            l = testEventSessionConfig.expireSeconds;
        }
        if ((n & 2) != 0) {
            string = testEventSessionConfig.sessionCode;
        }
        return testEventSessionConfig.copy(l, string);
    }

    @NotNull
    public String toString() {
        return "TestEventSessionConfig(expireSeconds=" + this.expireSeconds + ", sessionCode=" + this.sessionCode + ")";
    }

    public int hashCode() {
        int result = Long.hashCode(this.expireSeconds);
        result = result * 31 + this.sessionCode.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TestEventSessionConfig)) {
            return false;
        }
        TestEventSessionConfig testEventSessionConfig = (TestEventSessionConfig)((Object)other);
        if (this.expireSeconds != testEventSessionConfig.expireSeconds) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.sessionCode, (Object)testEventSessionConfig.sessionCode);
    }
}

