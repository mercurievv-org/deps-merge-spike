import cats.syntax.all._

object Hello {
  def greet(name: String): String = s"Hello, $name!"
  def both(a: Option[Int], b: Option[Int]): Option[Int] = (a, b).mapN(_ + _)
}

object Extras1A { val v = 1 }

object Extras2A { val v = 1 }
