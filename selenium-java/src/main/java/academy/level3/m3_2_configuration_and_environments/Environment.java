package academy.level3.m3_2_configuration_and_environments;

/**
 * The configuration of one environment. Already complete.
 *
 * @param retries      retries in CI. Always 0 locally so failures show up right away
 * @param allowsWrites are tests that create or delete data allowed? Not in staging
 */
public record Environment(String name, String baseUrl, int retries, boolean allowsWrites) {}
