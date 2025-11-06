import io.kotest.core.spec.style.FreeSpec

class FreeSpecRootFailfastSpec : FreeSpec() {
    init {
        failfast = true

        "expected-ok Test 1" {
            println("FreeSpec root failfast -> first root test ran")
        }

        "expected-err Test 2" {
            error("FreeSpec root failfast -> intentional failure at root")
        }

        "expected-skip Test 3" {
            error("FreeSpec root failfast -> this root test should have been skipped")
        }

        "a" - {
            "expected-skip Test 4" {
                error("FreeSpec root failfast -> nested test should not execute")
            }
        }
    }
}
