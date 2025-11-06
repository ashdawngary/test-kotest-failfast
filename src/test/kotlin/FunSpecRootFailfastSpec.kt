import io.kotest.core.spec.style.FunSpec

@OptIn(io.kotest.common.ExperimentalKotest::class)
class FunSpecRootFailfastSpec : FunSpec() {
    init {
        failfast = true

        test("expected-ok Test 1") {
            println("FunSpec root failfast -> first root test ran")
        }

        test("expected-err Test 2") {
            error("FunSpec root failfast -> intentional failure at root")
        }

        test("expected-skip Test 3") {
            error("FunSpec root failfast -> this root test should have been skipped")
        }

        context("a") {
            test("expected-skip Test 4") {
                error("FunSpec root failfast -> nested test should not execute")
            }
        }
    }
}
