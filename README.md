# Reproducer: Surefire TXT report shows `Tests run: 0` for outer class with `@Nested` tests

Minimal reproducer for a Maven Surefire 3.5.5 bug where the `.txt` surefire report
for an outer test class shows `Tests run: 0` while the XML report correctly counts all tests.

## Bug

When all test methods live inside `@Nested` inner classes (none at the outer level),
`target/surefire-reports/<OuterClass>.txt` reports `Tests run: 0` regardless of
whether tests pass, fail, or error. The corresponding XML always shows the correct count.

## Trigger condition

All test methods are inside `@Nested` classes — none at the outer level.

## Test cases

| Class | Purpose |
|---|---|
| `NestedPassingTest` | Primary reproducer — all tests pass, TXT still shows 0 |
| `BeforeEachThrowsTest` | Shows error-hiding impact — XML shows `errors="3"`, TXT still shows 0 |

## How to reproduce

```
mvn test
```

Expected (per XML): 3 tests, 0 errors in `NestedPassingTest`; 3 errors in `BeforeEachThrowsTest`.

Actual TXT reports:

```
Tests run: 0, Failures: 0, Errors: 0  -- probe.NestedPassingTest.txt
Tests run: 0, Failures: 0, Errors: 0  -- probe.BeforeEachThrowsTest.txt
```

## Environment

- `maven-surefire-plugin`: 3.5.5
- JUnit Jupiter: 5.11.4
- Java: 17

## Related issues

- [SUREFIRE-2194 / #2682](https://github.com/apache/maven-surefire/issues/2682) — same root cause
- [SUREFIRE-2298 / #2601](https://github.com/apache/maven-surefire/issues/2601) — related XML regression, fixed in 3.5.4
