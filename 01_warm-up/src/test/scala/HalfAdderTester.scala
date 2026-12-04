package adder

import chisel3._
import chiseltest._
import org.scalatest.flatspec.AnyFlatSpec

/**
  * Half adder tester
  * Test all possible input combinations and corresponding results exhaustively.
  */
class HalfAdderTester extends AnyFlatSpec with ChiselScalatestTester {

  "HalfAdder" should "work" in {
    test(new HalfAdder).withAnnotations(Seq(WriteVcdAnnotation)) { dut =>

      // Test case 1: A=0, B=0
      dut.io.a.poke(false.B)
      dut.io.b.poke(false.B)
      dut.io.sum.expect(false.B)
      dut.io.carry.expect(false.B)
      dut.clock.step(1)

      // Test case 2: A=0, B=1
      dut.io.a.poke(false.B)
      dut.io.b.poke(true.B)
      dut.io.sum.expect(true.B)
      dut.io.carry.expect(false.B)
      dut.clock.step(1)

      // Test case 3: A=1, B=0
      dut.io.a.poke(true.B)
      dut.io.b.poke(false.B)
      dut.io.sum.expect(true.B)
      dut.io.carry.expect(false.B)
      dut.clock.step(1)

      // Test case 4: A=1, B=1
      dut.io.a.poke(true.B)
      dut.io.b.poke(true.B)
      dut.io.sum.expect(false.B)
      dut.io.carry.expect(true.B)
      dut.clock.step(1)

    }
  }
}
