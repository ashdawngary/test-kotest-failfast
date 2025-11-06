import io.kotest.core.spec.style.FreeSpec

class FreeSpecContainerFailfastSpec : FreeSpec() {
    init {
        "expected-ok Test 1" {
            println("FreeSpec container failfast -> outer test executed before container")
        }

        "b".config(failfast = true) - {
            "expected-ok Test 2" {
                println("FreeSpec container failfast -> first test ran")
            }

            "expected-err Test 3" {
                error("FreeSpec container failfast -> intentional failure")
            }

            "expected-skip Test 4" {
                error("FreeSpec container failfast -> should have been skipped inside container")
            }

            "a" - {
                "expected-skip Test 5" {
                    error("FreeSpec container failfast -> nested test should not execute")
                }
            }
        }

        "expected-ok Test 6" {
            println("FreeSpec container failfast -> outer test after container executed")
        }
    }
}
