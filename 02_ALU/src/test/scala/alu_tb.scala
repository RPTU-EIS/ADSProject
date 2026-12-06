// ADS I Class Project
// Pipelined RISC-V Core with Hazard Detection and Resolution
//
// Chair of Electronic Design Automation, RPTU in Kaiserslautern
// File created on 10/31/2025 by Tobias Jauch (tobias.jauch@rptu.de)

import chisel3._
import chiseltest._
import org.scalatest.flatspec.AnyFlatSpec

import Assignment02._

// Test ADD operation
class ALUAddTest extends AnyFlatSpec with ChiselScalatestTester {
  "ALU_Add_Tester" should "test ADD operation" in {
    test(new ALU).withAnnotations(Seq(WriteVcdAnnotation)) { dut =>
      dut.clock.setTimeout(0)

      /*dut.io.operandA.poke(10.U)
      dut.io.operandB.poke(10.U)
      dut.io.operation.poke(ALUOp.ADD)
      dut.io.aluResult.expect(20.U)
      dut.clock.step(1)*/

      //ToDo: add more test cases for ADD operation
      
      // Test 1: Basic addition
      dut.io.operandA.poke(10.U)
      dut.io.operandB.poke(10.U)
      dut.io.operation.poke(ALUOp.ADD)
      dut.io.aluResult.expect(20.U)
      println("PASS: Test 1 - Basic addition (10 + 10 = 20)")
      dut.clock.step(1)

      // Test 2: Zero + Zero
      dut.io.operandA.poke(0.U)
      dut.io.operandB.poke(0.U)
      dut.io.aluResult.expect(0.U)
      println("PASS: Test 2 - Zero addition (0 + 0 = 0)")
      dut.clock.step(1)

      // Test 3: Zero + Positive
      dut.io.operandA.poke(0.U)
      dut.io.operandB.poke(25.U)
      dut.io.aluResult.expect(25.U)
      println("PASS: Test 3 - Zero + Positive (0 + 25 = 25)")
      dut.clock.step(1)

      // Test 4: Normal addition
      dut.io.operandA.poke(100.U)
      dut.io.operandB.poke(200.U)
      dut.io.aluResult.expect(300.U)
      println("PASS: Test 4 - Normal addition (100 + 200 = 300)")
      dut.clock.step(1)

      // Test 5: Unsigned wraparound
      dut.io.operandA.poke("h00000001".U)
      dut.io.operandB.poke("hFFFFFFFF".U)
      dut.io.aluResult.expect("h00000000".U)
      println("PASS: Test 5 - Unsigned wraparound (1 + 0xFFFFFFFF = 0)")
      dut.clock.step(1)

      // Test 6: Signed overflow
      dut.io.operandA.poke("h7FFFFFFF".U)
      dut.io.operandB.poke("h00000001".U)
      dut.io.aluResult.expect("h80000000".U)
      println("PASS: Test 6 - Signed overflow (0x7FFFFFFF + 1 = 0x80000000)")
      dut.clock.step(1)

      // Test 7: Maximum unsigned operands
      dut.io.operandA.poke("hFFFFFFFF".U)
      dut.io.operandB.poke("hFFFFFFFF".U)
      dut.io.aluResult.expect("hFFFFFFFE".U)
      println("PASS: Test 7 - Maximum unsigned operands")

      dut.clock.step(1)

      println("---------------------------------------")
      println("ALL 7 ADD TEST CASES PASSED SUCCESSFULLY")
      println("---------------------------------------")
    }
  }
}

// ---------------------------------------------------
// ToDo: Add test classes for all other ALU operations
//---------------------------------------------------
class ALUSubTest extends AnyFlatSpec with ChiselScalatestTester {

  "ALU_Sub_Tester" should "test SUB operation" in {

    test(new ALU).withAnnotations(Seq(WriteVcdAnnotation)) { dut =>

      dut.clock.setTimeout(0)

      // Test 1: Basic subtraction
      dut.io.operandA.poke(20.U)
      dut.io.operandB.poke(10.U)
      dut.io.operation.poke(ALUOp.SUB)
      dut.io.aluResult.expect(10.U)
      println("PASS: Test 1 - Basic subtraction (20 - 10 = 10)")
      dut.clock.step(1)

      // Test 2: Zero - Zero
      dut.io.operandA.poke(0.U)
      dut.io.operandB.poke(0.U)
      dut.io.aluResult.expect(0.U)
      println("PASS: Test 2 - Zero subtraction (0 - 0 = 0)")
      dut.clock.step(1)

      // Test 3: Positive - Zero
      dut.io.operandA.poke(25.U)
      dut.io.operandB.poke(0.U)
      dut.io.aluResult.expect(25.U)
      println("PASS: Test 3 - Positive - Zero (25 - 0 = 25)")
      dut.clock.step(1)

      // Test 4: Larger - Smaller
      dut.io.operandA.poke(200.U)
      dut.io.operandB.poke(100.U)
      dut.io.aluResult.expect(100.U)
      println("PASS: Test 4 - Larger - Smaller (200 - 100 = 100)")
      dut.clock.step(1)

      // Test 5: Smaller - Larger (Negative result)
      dut.io.operandA.poke(10.U)
      dut.io.operandB.poke(20.U)
      dut.io.aluResult.expect("hFFFFFFF6".U)
      println("PASS: Test 5 - Negative result (10 - 20 = -10)")
      dut.clock.step(1)

      // Test 6: Unsigned underflow
      dut.io.operandA.poke("h00000000".U)
      dut.io.operandB.poke("h00000001".U)
      dut.io.aluResult.expect("hFFFFFFFF".U)
      println("PASS: Test 6 - Unsigned underflow (0 - 1 = 0xFFFFFFFF)")
      dut.clock.step(1)

      // Test 7: Maximum unsigned value - Maximum unsigned value
      dut.io.operandA.poke("hFFFFFFFF".U)
      dut.io.operandB.poke("hFFFFFFFF".U)
      dut.io.aluResult.expect("h00000000".U)
      println("PASS: Test 7 - Maximum unsigned subtraction")

      dut.clock.step(1)

      println("---------------------------------------")
      println("ALL 7 SUB TEST CASES PASSED SUCCESSFULLY")
      println("---------------------------------------")
    }
  }
}


class ALUAndTest extends AnyFlatSpec with ChiselScalatestTester {

  "ALU_AND_Tester" should "test AND operation" in {

    test(new ALU).withAnnotations(Seq(WriteVcdAnnotation)) { dut =>

      dut.clock.setTimeout(0)

      // Test 1: Basic AND
      dut.io.operandA.poke("h0000000C".U)
      dut.io.operandB.poke("h0000000A".U)
      dut.io.operation.poke(ALUOp.AND)
      dut.io.aluResult.expect("h00000008".U)
      println("PASS: Test 1 - Basic AND (0xC & 0xA = 0x8)")
      dut.clock.step(1)

      // Test 2: AND with zero
      dut.io.operandA.poke("hFFFFFFFF".U)
      dut.io.operandB.poke("h00000000".U)
      dut.io.aluResult.expect("h00000000".U)
      println("PASS: Test 2 - AND with zero")
      dut.clock.step(1)

      // Test 3: AND with all ones
      dut.io.operandA.poke("h12345678".U)
      dut.io.operandB.poke("hFFFFFFFF".U)
      dut.io.aluResult.expect("h12345678".U)
      println("PASS: Test 3 - AND with all ones")
      dut.clock.step(1)

      // Test 4: Identical operands
      dut.io.operandA.poke("hAAAAAAAA".U)
      dut.io.operandB.poke("hAAAAAAAA".U)
      dut.io.aluResult.expect("hAAAAAAAA".U)
      println("PASS: Test 4 - Identical operands")
      dut.clock.step(1)

      // Test 5: No common set bits
      dut.io.operandA.poke("h55555555".U)
      dut.io.operandB.poke("hAAAAAAAA".U)
      dut.io.aluResult.expect("h00000000".U)
      println("PASS: Test 5 - No common set bits")
      dut.clock.step(1)

      println("---------------------------------------")
      println("ALL 5 AND TEST CASES PASSED SUCCESSFULLY")
      println("---------------------------------------")
    }
  }
}


// Test OR operation
class ALUOrTest extends AnyFlatSpec with ChiselScalatestTester {

  "ALU_OR_Tester" should "test OR operation" in {

    test(new ALU).withAnnotations(Seq(WriteVcdAnnotation)) { dut =>

      dut.clock.setTimeout(0)

      // Test 1: Basic OR
      dut.io.operandA.poke("h0000000C".U)
      dut.io.operandB.poke("h0000000A".U)
      dut.io.operation.poke(ALUOp.OR)
      dut.io.aluResult.expect("h0000000E".U)
      println("PASS: Test 1 - Basic OR (0xC | 0xA = 0xE)")
      dut.clock.step(1)

      // Test 2: OR with zero
      dut.io.operandA.poke("h12345678".U)
      dut.io.operandB.poke("h00000000".U)
      dut.io.aluResult.expect("h12345678".U)
      println("PASS: Test 2 - OR with zero")
      dut.clock.step(1)

      // Test 3: OR with all ones
      dut.io.operandA.poke("h12345678".U)
      dut.io.operandB.poke("hFFFFFFFF".U)
      dut.io.aluResult.expect("hFFFFFFFF".U)
      println("PASS: Test 3 - OR with all ones")
      dut.clock.step(1)

      // Test 4: Identical operands
      dut.io.operandA.poke("hAAAAAAAA".U)
      dut.io.operandB.poke("hAAAAAAAA".U)
      dut.io.aluResult.expect("hAAAAAAAA".U)
      println("PASS: Test 4 - Identical operands")
      dut.clock.step(1)

      // Test 5: Complementary operands
      dut.io.operandA.poke("h55555555".U)
      dut.io.operandB.poke("hAAAAAAAA".U)
      dut.io.aluResult.expect("hFFFFFFFF".U)
      println("PASS: Test 5 - Complementary operands")
      dut.clock.step(1)

      // Test 6: Both operands zero
      dut.io.operandA.poke("h00000000".U)
      dut.io.operandB.poke("h00000000".U)
      dut.io.aluResult.expect("h00000000".U)
      println("PASS: Test 6 - Both operands zero")
      dut.clock.step(1)

      println("---------------------------------------")
      println("ALL 6 OR TEST CASES PASSED SUCCESSFULLY")
      println("---------------------------------------")
    }
  }
}


// Test XOR operation
class ALUXorTest extends AnyFlatSpec with ChiselScalatestTester {

  "ALU_XOR_Tester" should "test XOR operation" in {

    test(new ALU).withAnnotations(Seq(WriteVcdAnnotation)) { dut =>

      dut.clock.setTimeout(0)

      // Test 1: Basic XOR
      dut.io.operandA.poke("h0000000C".U)
      dut.io.operandB.poke("h0000000A".U)
      dut.io.operation.poke(ALUOp.XOR)
      dut.io.aluResult.expect("h00000006".U)
      dut.clock.step(1)
      println("PASS: Test 1 - Basic XOR")

      // Test 2: XOR with zero
      dut.io.operandA.poke("h12345678".U)
      dut.io.operandB.poke("h00000000".U)
      dut.io.aluResult.expect("h12345678".U)
      dut.clock.step(1)
      println("PASS: Test 2 - XOR with zero")

      // Test 3: XOR with all ones
      dut.io.operandA.poke("h12345678".U)
      dut.io.operandB.poke("hFFFFFFFF".U)
      dut.io.aluResult.expect("hEDCBA987".U)
      dut.clock.step(1)
      println("PASS: Test 3 - XOR with all ones")

      // Test 4: Identical operands
      dut.io.operandA.poke("hAAAAAAAA".U)
      dut.io.operandB.poke("hAAAAAAAA".U)
      dut.io.aluResult.expect("h00000000".U)
      dut.clock.step(1)
      println("PASS: Test 4 - Identical operands")

      // Test 5: Complementary operands
      dut.io.operandA.poke("h55555555".U)
      dut.io.operandB.poke("hAAAAAAAA".U)
      dut.io.aluResult.expect("hFFFFFFFF".U)
      dut.clock.step(1)
      println("PASS: Test 5 - Complementary operands")

      // Test 6: Both operands zero
      dut.io.operandA.poke("h00000000".U)
      dut.io.operandB.poke("h00000000".U)
      dut.io.aluResult.expect("h00000000".U)
      dut.clock.step(1)
      println("PASS: Test 6 - Both operands zero")

      println("---------------------------------------")
      println("ALL 6 XOR TEST CASES PASSED SUCCESSFULLY")
      println("---------------------------------------")
    }
  }
}

// Test SLL operation
class ALUSllTest extends AnyFlatSpec with ChiselScalatestTester {

  "ALU_SLL_Tester" should "test SLL operation" in {

    test(new ALU).withAnnotations(Seq(WriteVcdAnnotation)) { dut =>

      dut.clock.setTimeout(0)

      // Test 1: Basic left shift
      dut.io.operandA.poke("h00000005".U)
      dut.io.operandB.poke(2.U)
      dut.io.operation.poke(ALUOp.SLL)
      dut.io.aluResult.expect("h00000014".U)
      dut.clock.step(1)
      println("PASS: Test 1 - Basic left shift")

      // Test 2: Shift by zero
      dut.io.operandA.poke("h12345678".U)
      dut.io.operandB.poke(0.U)
      dut.io.aluResult.expect("h12345678".U)
      dut.clock.step(1)
      println("PASS: Test 2 - Shift by zero")

      // Test 3: Maximum effective shift amount
      dut.io.operandA.poke("h00000001".U)
      dut.io.operandB.poke(31.U)
      dut.io.aluResult.expect("h80000000".U)
      dut.clock.step(1)
      println("PASS: Test 3 - Shift by 31")

      // Test 4: Overflow truncation
      dut.io.operandA.poke("h80000000".U)
      dut.io.operandB.poke(1.U)
      dut.io.aluResult.expect("h00000000".U)
      dut.clock.step(1)
      println("PASS: Test 4 - Overflow truncation")

      // Test 5: Shift amount masking (32)
      dut.io.operandA.poke("h12345678".U)
      dut.io.operandB.poke(32.U)
      dut.io.aluResult.expect("h12345678".U)
      dut.clock.step(1)
      println("PASS: Test 5 - Shift by 32")

      // Test 6: Shift amount masking (33)
      dut.io.operandA.poke("h00000001".U)
      dut.io.operandB.poke(33.U)
      dut.io.aluResult.expect("h00000002".U)
      dut.clock.step(1)
      println("PASS: Test 6 - Shift by 33")

      // Test 7: Shifting a zero operand
      dut.io.operandA.poke("h00000000".U)
      dut.io.operandB.poke(5.U)
      dut.io.aluResult.expect("h00000000".U)
      dut.clock.step(1)
      println("PASS: Test 7 - Shifting zero")

      println("---------------------------------------")
      println("ALL 7 SLL TEST CASES PASSED SUCCESSFULLY")
      println("---------------------------------------")
    }
  }
}


// Test SRL operation
class ALUSrlTest extends AnyFlatSpec with ChiselScalatestTester {

  "ALU_SRL_Tester" should "test SRL operation" in {

    test(new ALU).withAnnotations(Seq(WriteVcdAnnotation)) { dut =>

      dut.clock.setTimeout(0)

      // Test 1: Basic right shift
      dut.io.operandA.poke("h00000014".U)
      dut.io.operandB.poke(2.U)
      dut.io.operation.poke(ALUOp.SRL)
      dut.io.aluResult.expect("h00000005".U)
      dut.clock.step(1)
      println("PASS: Test 1 - Basic right shift")

      // Test 2: Shift by zero
      dut.io.operandA.poke("h12345678".U)
      dut.io.operandB.poke(0.U)
      dut.io.aluResult.expect("h12345678".U)
      dut.clock.step(1)
      println("PASS: Test 2 - Shift by zero")

      // Test 3: Maximum effective shift amount
      dut.io.operandA.poke("h80000000".U)
      dut.io.operandB.poke(31.U)
      dut.io.aluResult.expect("h00000001".U)
      dut.clock.step(1)
      println("PASS: Test 3 - Shift by 31")

      // Test 4: Logical zero filling
      dut.io.operandA.poke("hFFFFFFFF".U)
      dut.io.operandB.poke(1.U)
      dut.io.aluResult.expect("h7FFFFFFF".U)
      dut.clock.step(1)
      println("PASS: Test 4 - Logical zero filling")

      // Test 5: Shift amount masking (32)
      dut.io.operandA.poke("h12345678".U)
      dut.io.operandB.poke(32.U)
      dut.io.aluResult.expect("h12345678".U)
      dut.clock.step(1)
      println("PASS: Test 5 - Shift by 32")

      // Test 6: Shift amount masking (33)
      dut.io.operandA.poke("h80000000".U)
      dut.io.operandB.poke(33.U)
      dut.io.aluResult.expect("h40000000".U)
      dut.clock.step(1)
      println("PASS: Test 6 - Shift by 33")

      // Test 7: Shifting a zero operand
      dut.io.operandA.poke("h00000000".U)
      dut.io.operandB.poke(5.U)
      dut.io.aluResult.expect("h00000000".U)
      dut.clock.step(1)
      println("PASS: Test 7 - Shifting zero")

      println("---------------------------------------")
      println("ALL 7 SRL TEST CASES PASSED SUCCESSFULLY")
      println("---------------------------------------")
    }
  }
}