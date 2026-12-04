package academy.level2.m2_1_applied_oop;

/** One test result. Already complete. A record is immutable: nobody can change it after creating it. */
public record Result(String name, Status status, long durationMs) {}
