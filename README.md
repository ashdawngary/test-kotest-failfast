# Kotest failfast regression demo

This repository is a minimal Kotlin project that reproduces the behavior where Kotest no longer honors `failfast` when it is enabled at the spec (root) level. The example targets Kotest `5.6.1` and uses both `FunSpec` and `FreeSpec` styles to show the difference between root-level and container-level failfast.

## Test layout
- `FunSpecRootFailfastSpec` and `FreeSpecRootFailfastSpec` set `failfast = true` on the spec itself. Each spec contains:
  - A passing root test (`expected-ok Test 1`)
  - An intentionally failing root test (`expected-err Test 2`)
  - Additional root and nested tests that should be skipped when failfast works (`expected-skip ...`)
- `FunSpecContainerFailfastSpec` and `FreeSpecContainerFailfastSpec` use `config(failfast = true)` on an inner context to show that container-scoped failfast still behaves as expected.

## Reproducing the issue
```bash
./gradlew test
```

With Kotest `5.6.1`, you will see that the container-scoped specs stop after the first failure inside the configured block, but the root-level specs keep executing (and failing) tests that are marked `expected-skip`, for example:

```
FreeSpecRootFailfastSpec > expected-err Test 2 FAILED
FreeSpecRootFailfastSpec > expected-skip Test 3 FAILED
FreeSpecRootFailfastSpec > a > expected-skip Test 4 FAILED
```

Those `expected-skip` cases demonstrate the regression: once `expected-err Test 2` fails, no further root or nested tests should run when `failfast` is active on the spec.

The generated report at `build/reports/tests/test/index.html` contains the full run details in case you need them for comparisons across Kotest versions.
