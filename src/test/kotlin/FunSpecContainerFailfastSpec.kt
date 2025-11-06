import io.kotest.core.spec.style.FunSpec

class FunSpecContainerFailfastSpec : FunSpec() {
    init {
        test("expected-ok Test 1") {
            println("FunSpec container failfast -> outer test executed")
        }

        context("a").config(failfast = true) {
            test("expected-ok Test 2") {
                println("FunSpec container failfast -> first test ran")
            }

            test("expected-err Test 3") {
                error("FunSpec container failfast -> intentional failure")
            }

            test("expected-skip Test 4") {
                error("FunSpec container failfast -> should have been skipped inside container")
            }

            context("a") {
                test("expected-skip Test 5") {
                    error("FunSpec container failfast -> nested test should not execute")
                }
            }
        }

        test("expected-ok Test 6") {
            println("FunSpec container failfast -> outer test after container executed")
        }
    }
}
