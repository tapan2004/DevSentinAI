package com.devsent.api.model;

public enum Enums {;
    public enum ReviewStatus {
        PENDING,
        IN_PROGRESS,
        COMPLETED,
        FAILED
    }
    public enum Severity {
        CRITICAL,
        WARNING,
        INFO
    }
    public enum Category {
        SECURITY,
        PERFORMANCE,
        CLEAN_CODE,
        BUG
    }
}