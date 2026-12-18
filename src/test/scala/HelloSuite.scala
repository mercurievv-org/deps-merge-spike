class HelloSuite extends munit.FunSuite {
  test("greet") {
    assertEquals(Hello.greet("x"), "Hello, x!")
  }
  test("both") {
    assertEquals(Hello.both(Some(1), Some(2)), Some(3))
  }
}
