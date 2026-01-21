/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.commons.constants;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"}, d2={"Lcom/facebook/business/cloudbridge/commons/constants/TestConstants;", "", "()V", "TEST_BUSINESS_ID", "", "TEST_EVENT_TYPE_BLOCKED", "TEST_LONG_TIMEOUT", "", "TEST_NON_ONBOARDED_PIXEL_ID", "TEST_PIXEL_ID", "TEST_PIXEL_ID_DEACTIVATED", "TEST_SHORT_TIMEOUT", "TEST_TARGET_ID", "TEST_TENANT_ID", "signals.cloudbridge.v2.libs.common.v2-common-constants.jar-java17"})
public final class TestConstants {
    @NotNull
    public static final TestConstants INSTANCE = new TestConstants();
    @NotNull
    public static final String TEST_PIXEL_ID = "1234123412341001";
    @NotNull
    public static final String TEST_NON_ONBOARDED_PIXEL_ID = "999999999999";
    @NotNull
    public static final String TEST_BUSINESS_ID = "1111111";
    @NotNull
    public static final String TEST_PIXEL_ID_DEACTIVATED = "1234123412342001";
    @NotNull
    public static final String TEST_TENANT_ID = "testTenant";
    @NotNull
    public static final String TEST_TARGET_ID = "111222333";
    @NotNull
    public static final String TEST_EVENT_TYPE_BLOCKED = "Microdata";
    public static final long TEST_LONG_TIMEOUT = 100L;
    public static final long TEST_SHORT_TIMEOUT = 5L;

    private TestConstants() {
    }
}

