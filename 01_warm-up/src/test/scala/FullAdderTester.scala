/*
// ADS I Class Project
// Chisel Introduction
//
// Chair of Electronic Design Automation, RPTU in Kaiserslautern
// File created on 18/10/2022 by Tobias Jauch (@tojauch)

package adder

import chisel3._
import chiseltest._
import org.scalatest.flatspec.AnyFlatSpec


/** 
  * Full adder tester
  * Use the truth table from the exercise sheet to test all possible input combinations and the corresponding results exhaustively
  */
class FullAdderTester extends AnyFlatSpec with ChiselScalatestTester {

  "FullAdder" should "work" in {
    test(new FullAdder).withAnnotations(Seq(WriteVcdAnnotation)) { dut =>

          /*dut.io.a.poke(...)
           *dut.io.b.poke(...)
           *dut.io.ci.pokse(...)
           *dut.io.s.expect(...)
           *dut.io.co.expect(...)
           *...
           *TODO: Insert your test cases
           */
           dut.io.a.poke(false.B)
           dut.io.b.poke(false.B)
           dut.io.carryin.poke(false.B)
           dut.io.sum.expect(false.B)
           dut.io.carryout.expect(false.B)

      // Test case 2: A=0, B=0, CI=1
           dut.io.a.poke(false.B)
           dut.io.b.poke(false.B)
           dut.io.carryin.poke(true.B)
           dut.io.sum.expect(true.B)
           dut.io.carryout.expect(false.B)

      // Test case 3: A=0, B=1, CI=0
           dut.io.a.poke(false.B)
           dut.io.b.poke(true.B)
           dut.io.carryin.poke(false.B)
           dut.io.sum.expect(true.B)
           dut.io.carryout.expect(false.B)

      // Test case 4: A=0, B=1, CI=1
           dut.io.a.poke(false.B)
           dut.io.b.poke(true.B)
           dut.io.carryin.poke(true.B)
           dut.io.sum.expect(false.B)
           dut.io.carryout.expect(true.B)

      // Test case 5: A=1, B=0, CI=0
           dut.io.a.poke(true.B)
           dut.io.b.poke(false.B)
           dut.io.carryin.poke(false.B)
           dut.io.sum.expect(true.B)
           dut.io.carryout.expect(false.B)

      // Test case 6: A=1, B=0, CI=1
           dut.io.a.poke(true.B)
           dut.io.b.poke(false.B)
           dut.io.carryin.poke(true.B)
           dut.io.sum.expect(false.B)
           dut.io.carryout.expect(true.B)

      // Test case 7: A=1, B=1, CI=0
           dut.io.a.poke(true.B)
           dut.io.b.poke(true.B)
           dut.io.carryin.poke(false.B)
           dut.io.sum.expect(false.B)
           dut.io.carryout.expect(true.B)

      // Test case 8: A=1, B=1, CI=1
           dut.io.a.poke(true.B)
           dut.io.b.poke(true.B)
           dut.io.carryin.poke(true.B)
           dut.io.sum.expect(true.B)
           dut.io.carryout.expect(true.B)
    

        }
    } 
}
*/
package adder

import chisel3._
import chiseltest._
import org.scalatest.flatspec.AnyFlatSpec

/**
  * Full adder tester
  * Test all possible input combinations and corresponding results.
  */
class FullAdderTester extends AnyFlatSpec with ChiselScalatestTester {

  "FullAdder" should "work" in {
    test(new FullAdder).withAnnotations(Seq(WriteVcdAnnotation)) { dut =>

      // Test case 1: A=0, B=0, CI=0
      dut.io.a.poke(false.B)
      dut.io.b.poke(false.B)
      dut.io.carryin.poke(false.B)
      dut.io.sum.expect(false.B)
      dut.io.carryout.expect(false.B)
      dut.clock.step(1)

      // Test case 2: A=0, B=0, CI=1
      dut.io.a.poke(false.B)
      dut.io.b.poke(false.B)
      dut.io.carryin.poke(true.B)
      dut.io.sum.expect(true.B)
      dut.io.carryout.expect(false.B)
      dut.clock.step(1)

      // Test case 3: A=0, B=1, CI=0
      dut.io.a.poke(false.B)
      dut.io.b.poke(true.B)
      dut.io.carryin.poke(false.B)
      dut.io.sum.expect(true.B)
      dut.io.carryout.expect(false.B)
      dut.clock.step(1)

      // Test case 4: A=0, B=1, CI=1
      dut.io.a.poke(false.B)
      dut.io.b.poke(true.B)
      dut.io.carryin.poke(true.B)
      dut.io.sum.expect(false.B)
      dut.io.carryout.expect(true.B)
      dut.clock.step(1)

      // Test case 5: A=1, B=0, CI=0
      dut.io.a.poke(true.B)
      dut.io.b.poke(false.B)
      dut.io.carryin.poke(false.B)
      dut.io.sum.expect(true.B)
      dut.io.carryout.expect(false.B)
      dut.clock.step(1)

      // Test case 6: A=1, B=0, CI=1
      dut.io.a.poke(true.B)
      dut.io.b.poke(false.B)
      dut.io.carryin.poke(true.B)
      dut.io.sum.expect(false.B)
      dut.io.carryout.expect(true.B)
      dut.clock.step(1)

      // Test case 7: A=1, B=1, CI=0
      dut.io.a.poke(true.B)
      dut.io.b.poke(true.B)
      dut.io.carryin.poke(false.B)
      dut.io.sum.expect(false.B)
      dut.io.carryout.expect(true.B)
      dut.clock.step(1)

      // Test case 8: A=1, B=1, CI=1
      dut.io.a.poke(true.B)
      dut.io.b.poke(true.B)
      dut.io.carryin.poke(true.B)
      dut.io.sum.expect(true.B)
      dut.io.carryout.expect(true.B)
      dut.clock.step(1)

    }
  }
}
