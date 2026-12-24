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

      dut.io.operandA.poke(10.U)
      dut.io.operandB.poke(10.U)
      dut.io.operation.poke(ALUOp.ADD)
      dut.io.aluResult.expect(20.U)
      dut.clock.step(1)

      //ToDo: add more test cases for ADD operation
      // Test 1: Basic addition
      dut.io.operandA.poke(BigInt("FFFFFFEC", 16).U) // -20
      dut.io.operandB.poke(30.U)
      dut.io.operation.poke(ALUOp.ADD)
      dut.io.aluResult.expect(10.U)

      // Test 2: Addition with zero
      dut.io.operandA.poke(BigInt("FFFFFFFF",16).U) //-1
      dut.io.operandB.poke(1.U) // 1
      dut.io.operation.poke(ALUOp.ADD)
      dut.io.aluResult.expect(0.U)

      // Test 3: Both operands are zero
      dut.io.operandA.poke(0.U)
      dut.io.operandB.poke(0.U)
      dut.io.operation.poke(ALUOp.ADD)
      dut.io.aluResult.expect(0.U)

      // Test 4: Maximum unsigned value + 1
      dut.io.operandA.poke(4294967295L.U)
      dut.io.operandB.poke(1.U)
      dut.io.operation.poke(ALUOp.ADD)
      dut.io.aluResult.expect(0.U)

      // Test 5: Maximum positive signed integer + 1
      dut.io.operandA.poke(2147483647L.U)
      dut.io.operandB.poke(1.U)
      dut.io.operation.poke(ALUOp.ADD)
      dut.io.aluResult.expect(2147483648L.U)

      // Test 6: Addition of two larger values
      dut.io.operandA.poke(1000000000L.U)
      dut.io.operandB.poke(1000000000L.U)
      dut.io.operation.poke(ALUOp.ADD)
      dut.io.aluResult.expect(2000000000L.U)

      // Test 7: Addition of -1 + -1 = -2
      dut.io.operandA.poke(BigInt("FFFFFFFF", 16).U) //-1
      dut.io.operandB.poke(BigInt("FFFFFFFF", 16).U) // -1
      dut.io.operation.poke(ALUOp.ADD)
      dut.io.aluResult.expect(BigInt("FFFFFFFE", 16).U) //-2
    }
  }
}

// ---------------------------------------------------
// ToDo: Add test classes for all other ALU operations
//---------------------------------------------------

// Test SUB operation
class ALUSubTest extends AnyFlatSpec with ChiselScalatestTester {
  "ALU_Sub_Tester" should "test SUB operation" in {
    test(new ALU).withAnnotations(Seq(WriteVcdAnnotation)) { dut =>
      dut.clock.setTimeout(0)

      // Test 1: Basic subtraction
      // 10 - 5 = 5
      dut.io.operandA.poke(10.U)
      dut.io.operandB.poke(5.U)
      dut.io.operation.poke(ALUOp.SUB)
      dut.io.aluResult.expect(5.U)

      // Test 2: Subtraction resulting in a negative value
      // 5 - 10 = -5
      dut.io.operandA.poke(5.U)
      dut.io.operandB.poke(10.U)
      dut.io.operation.poke(ALUOp.SUB)
      dut.io.aluResult.expect(BigInt("FFFFFFFB", 16).U) //-5

      // Test 3: Subtracting from zero
      // 0 - 15 = -15
      dut.io.operandA.poke(0.U)
      dut.io.operandB.poke(15.U)
      dut.io.operation.poke(ALUOp.SUB)
      dut.io.aluResult.expect(BigInt("FFFFFFF1", 16).U)

      // Test 4: Both operands are zero
      // 0 - 0 = 0
      dut.io.operandA.poke(0.U)
      dut.io.operandB.poke(0.U)
      dut.io.operation.poke(ALUOp.SUB)
      dut.io.aluResult.expect(0.U)

      // Test 5: Maximum unsigned value minus one
      // 0xFFFFFFFF(-1) - 1 = 0xFFFFFFFE (-2)
      dut.io.operandA.poke(BigInt("FFFFFFFF", 16).U)
      dut.io.operandB.poke(1.U)
      dut.io.operation.poke(ALUOp.SUB)
      dut.io.aluResult.expect(BigInt("FFFFFFFE", 16).U) // -2

      // Test 6: Maximum positive signed integer minus one
      // 2147483647 - 1 = 2147483646
      dut.io.operandA.poke(2147483647L.U)
      dut.io.operandB.poke(1.U)
      dut.io.operation.poke(ALUOp.SUB)
      dut.io.aluResult.expect(2147483646.U)

      // Test 7: Subtracting two equal large values
      // 1000000000 - 1000000000 = 0
      dut.io.operandA.poke(1000000000L.U)
      dut.io.operandB.poke(1000000000L.U)
      dut.io.operation.poke(ALUOp.SUB)
      dut.io.aluResult.expect(0.U)
    }
  }
}


// Test AND operation
class ALUAndTest extends AnyFlatSpec with ChiselScalatestTester {
  "ALU_AND_Tester" should "test AND operation" in {
    test(new ALU).withAnnotations(Seq(WriteVcdAnnotation)) { dut =>
      dut.clock.setTimeout(0)

      //test 1: both operands are all zero
      dut.io.operandA.poke(0.U)
      dut.io.operandB.poke(0.U)
      dut.io.operation.poke(ALUOp.AND)
      dut.io.aluResult.expect(0.U)
      dut.clock.step(1)

      //test 2: both operands are all ones
      dut.io.operandA.poke(4294967295L.U)
      dut.io.operandB.poke(4294967295L.U)
      dut.io.operation.poke(ALUOp.AND)
      dut.io.aluResult.expect(4294967295L.U)
      dut.clock.step(1)

      //test 3: one operand is all ones & the other is zero
      dut.io.operandA.poke(4294967295L.U)
      dut.io.operandB.poke(0.U)
      dut.io.operation.poke(ALUOp.AND)
      dut.io.aluResult.expect(0.U)
      dut.clock.step(1)

      //test 4: Alternating bits, no overlap - 0xAAAAAAAA & 0x55555555
      dut.io.operandA.poke(2863311530L.U)
      dut.io.operandB.poke(1431655765L.U)
      dut.io.operation.poke(ALUOp.AND)
      dut.io.aluResult.expect(0.U)
      dut.clock.step(1)

      //test 5: Normal bitwise operation - 0x12345678 & 0x00FF00FF = 0x00340078
      dut.io.operandA.poke(305419896L.U)
      dut.io.operandB.poke(16711935L.U)
      dut.io.operation.poke(ALUOp.AND)
      dut.io.aluResult.expect(3407992L.U)
      dut.clock.step(1)

    }
  }
}


// Test OR operation
class ALUOrTest extends AnyFlatSpec with ChiselScalatestTester {
  "ALU_OR_Tester" should "test OR operation" in {
    test(new ALU).withAnnotations(Seq(WriteVcdAnnotation)) { dut =>
      dut.clock.setTimeout(0)

      // test 1: both operands are all zero
      dut.io.operandA.poke(0.U)
      dut.io.operandB.poke(0.U)
      dut.io.operation.poke(ALUOp.OR)
      dut.io.aluResult.expect(0.U)

      // test 2: both operands are all ones
      dut.io.operandA.poke(4294967295L.U)
      dut.io.operandB.poke(4294967295L.U)
      dut.io.operation.poke(ALUOp.OR)
      dut.io.aluResult.expect(4294967295L.U)

      // test 3: one operand is all ones & the other is zero
      dut.io.operandA.poke(4294967295L.U)
      dut.io.operandB.poke(0.U)
      dut.io.operation.poke(ALUOp.OR)
      dut.io.aluResult.expect(4294967295L.U)

      // test 4: alternating bits, no overlap - 0xAAAAAAAA | 0x55555555 = 0xFFFFFFFF
      dut.io.operandA.poke(2863311530L.U)
      dut.io.operandB.poke(1431655765L.U)
      dut.io.operation.poke(ALUOp.OR)
      dut.io.aluResult.expect(4294967295L.U)

      // test 5: normal bitwise operation - 0x12345678 | 0x00FF00FF = 0x12FF56FF
      dut.io.operandA.poke(305419896L.U)
      dut.io.operandB.poke(16711935L.U)
      dut.io.operation.poke(ALUOp.OR)
      dut.io.aluResult.expect(318723839L.U)
    }
  }
}


// Test XOR operation
class ALUXorTest extends AnyFlatSpec with ChiselScalatestTester {
  "ALU_XOR_Tester" should "test XOR operation" in {
    test(new ALU).withAnnotations(Seq(WriteVcdAnnotation)) { dut =>
      dut.clock.setTimeout(0)

      // test 1: both operands are all zero
      dut.io.operandA.poke(0.U)
      dut.io.operandB.poke(0.U)
      dut.io.operation.poke(ALUOp.XOR)
      dut.io.aluResult.expect(0.U)

      // test 2: both operands are all ones
      dut.io.operandA.poke(4294967295L.U)
      dut.io.operandB.poke(4294967295L.U)
      dut.io.operation.poke(ALUOp.XOR)
      dut.io.aluResult.expect(0.U)

      // test 3: one operand is all ones & the other is zero
      dut.io.operandA.poke(4294967295L.U)
      dut.io.operandB.poke(0.U)
      dut.io.operation.poke(ALUOp.XOR)
      dut.io.aluResult.expect(4294967295L.U)

      // test 4: alternating bits, no overlap - 0xAAAAAAAA ^ 0x55555555 = 0xFFFFFFFF
      dut.io.operandA.poke(2863311530L.U)
      dut.io.operandB.poke(1431655765L.U)
      dut.io.operation.poke(ALUOp.XOR)
      dut.io.aluResult.expect(4294967295L.U)

      // test 5: normal bitwise operation - 0x12345678 ^ 0x00FF00FF = 0x12CB5687
      dut.io.operandA.poke(305419896L.U)
      dut.io.operandB.poke(16711935L.U)
      dut.io.operation.poke(ALUOp.XOR)
      dut.io.aluResult.expect(315315847L.U)
    }
  }
}

// Test SLL (Shif Left Logical) operation
class ALUSllTest extends AnyFlatSpec with ChiselScalatestTester {
  "ALU_SLL_Tester" should "test SLL operation" in {
    test(new ALU).withAnnotations(Seq(WriteVcdAnnotation)) { dut =>
      dut.clock.setTimeout(0)

      // Test 1: Shift by zero
      // 5 << 0 = 5
      dut.io.operandA.poke(5.U)
      dut.io.operandB.poke(0.U)
      dut.io.operation.poke(ALUOp.SLL)
      dut.io.aluResult.expect(5.U)

      // Test 2: Shift by one
      // 5 << 1 = 10
      dut.io.operandA.poke(5.U)
      dut.io.operandB.poke(1.U)
      dut.io.operation.poke(ALUOp.SLL)
      dut.io.aluResult.expect(10.U)

      // Test 3: Shift by two
      // 5 << 2 = 20
      dut.io.operandA.poke(5.U)
      dut.io.operandB.poke(2.U)
      dut.io.operation.poke(ALUOp.SLL)
      dut.io.aluResult.expect(20.U)

      // Test 4: Shift by 31
      // 1 << 31 = 0x80000000
      dut.io.operandA.poke(1.U)
      dut.io.operandB.poke(31.U)
      dut.io.operation.poke(ALUOp.SLL)
      dut.io.aluResult.expect(BigInt("80000000", 16).U)

      // Test 5: Shift amount uses only the lower five bits
      // 5 << 33 = 5 << 1 = 10
      dut.io.operandA.poke(5.U)
      dut.io.operandB.poke(33.U)
      dut.io.operation.poke(ALUOp.SLL)
      dut.io.aluResult.expect(10.U)
    }
  }
}

// Test SRL (Shift Right Logical) operation
class ALUSrlTest extends AnyFlatSpec with ChiselScalatestTester {
  "ALU_SRL_Tester" should "test SRL operation" in {
    test(new ALU).withAnnotations(Seq(WriteVcdAnnotation)) { dut =>
      dut.clock.setTimeout(0)

      // Test 1: Shift by zero
      // 20 >> 0 = 20
      dut.io.operandA.poke(20.U)
      dut.io.operandB.poke(0.U)
      dut.io.operation.poke(ALUOp.SRL)
      dut.io.aluResult.expect(20.U)

      // Test 2: Shift by one
      // 20 >> 1 = 10
      dut.io.operandA.poke(20.U)
      dut.io.operandB.poke(1.U)
      dut.io.operation.poke(ALUOp.SRL)
      dut.io.aluResult.expect(10.U)

      // Test 3: Shift by two
      // 20 >> 2 = 5
      dut.io.operandA.poke(20.U)
      dut.io.operandB.poke(2.U)
      dut.io.operation.poke(ALUOp.SRL)
      dut.io.aluResult.expect(5.U)

      // Test 4: Shift by 31
      // 0x80000000 >> 31 = 1
      dut.io.operandA.poke(BigInt("80000000", 16).U)
      dut.io.operandB.poke(31.U)
      dut.io.operation.poke(ALUOp.SRL)
      dut.io.aluResult.expect(1.U)

      // Test 5: Shift amount uses only lower five bits
      // 20 >> 33 = 20 >> 1 = 10
      dut.io.operandA.poke(20.U)
      dut.io.operandB.poke(33.U)
      dut.io.operation.poke(ALUOp.SRL)
      dut.io.aluResult.expect(10.U)

      // Test 6: MSB is shifted in with zeros
      // 0xFFFFFFFF >> 1 = 0x7FFFFFFF
      dut.io.operandA.poke(BigInt("FFFFFFFF", 16).U)
      dut.io.operandB.poke(1.U)
      dut.io.operation.poke(ALUOp.SRL)
      dut.io.aluResult.expect(BigInt("7FFFFFFF", 16).U)
    }
  }
}

// Test SRA (Shift Right Arithmetic) operation
class ALUSraTest extends AnyFlatSpec with ChiselScalatestTester {
  "ALU_SRA_Tester" should "test SRA operation" in {
    test(new ALU).withAnnotations(Seq(WriteVcdAnnotation)) { dut =>
      dut.clock.setTimeout(0)

      // Test 1: Shift positive number by one
      // 20 >>> 1 = 10
      dut.io.operandA.poke(20.U)
      dut.io.operandB.poke(1.U)
      dut.io.operation.poke(ALUOp.SRA)
      dut.io.aluResult.expect(10.U)

      // Test 2: Shift negative number by one
      // 0xFFFFFFFF >>> 1 = 0xFFFFFFFF
      dut.io.operandA.poke(BigInt("FFFFFFFF", 16).U)
      dut.io.operandB.poke(1.U)
      dut.io.operation.poke(ALUOp.SRA)
      dut.io.aluResult.expect(BigInt("FFFFFFFF", 16).U)

      // Test 3: Shift negative number by two
      // 0x80000000 >>> 2 = 0xE0000000
      dut.io.operandA.poke(BigInt("80000000", 16).U)
      dut.io.operandB.poke(2.U)
      dut.io.operation.poke(ALUOp.SRA)
      dut.io.aluResult.expect(BigInt("E0000000", 16).U)

      // Test 4: Shift by zero
      dut.io.operandA.poke(BigInt("80000000", 16).U)
      dut.io.operandB.poke(0.U)
      dut.io.operation.poke(ALUOp.SRA)
      dut.io.aluResult.expect(BigInt("80000000", 16).U)

      // Test 5: Shift by 31
      // 0x80000000 >>> 31 = 0xFFFFFFFF
      dut.io.operandA.poke(BigInt("80000000", 16).U)
      dut.io.operandB.poke(31.U)
      dut.io.operation.poke(ALUOp.SRA)
      dut.io.aluResult.expect(BigInt("FFFFFFFF", 16).U)

      // Test 6: Shift amount uses only lower five bits
      // 0xFFFFFFFF >>> 33 = 0xFFFFFFFF >>> 1
      dut.io.operandA.poke(BigInt("FFFFFFFF", 16).U)
      dut.io.operandB.poke(33.U)
      dut.io.operation.poke(ALUOp.SRA)
      dut.io.aluResult.expect(BigInt("FFFFFFFF", 16).U)
    }
  }
}

// Test PASSB operation
class ALUPassBTest extends AnyFlatSpec with ChiselScalatestTester {
  "ALU_PASSB_Tester" should "test PASSB operation" in {
    test(new ALU).withAnnotations(Seq(WriteVcdAnnotation)) { dut =>
      dut.clock.setTimeout(0)

      // test 1: both operands are zero
      dut.io.operandA.poke(0.U)
      dut.io.operandB.poke(0.U)
      dut.io.operation.poke(ALUOp.PASSB)
      dut.io.aluResult.expect(0.U)

      // test 2: basic test
      dut.io.operandA.poke(100.U)
      dut.io.operandB.poke(200.U)
      dut.io.operation.poke(ALUOp.PASSB)
      dut.io.aluResult.expect(200.U)

      // test 3: operandA is all ones
      dut.io.operandA.poke(4294967295L.U)
      dut.io.operandB.poke(123.U)
      dut.io.operation.poke(ALUOp.PASSB)
      dut.io.aluResult.expect(123.U)

      // test 4: operandB is all ones
      dut.io.operandA.poke(123.U)
      dut.io.operandB.poke(4294967295L.U)
      dut.io.operation.poke(ALUOp.PASSB)
      dut.io.aluResult.expect(4294967295L.U)

      // test 5: different bit patterns
      dut.io.operandA.poke(2863311530L.U)
      dut.io.operandB.poke(1431655765L.U)
      dut.io.operation.poke(ALUOp.PASSB)
      dut.io.aluResult.expect(1431655765L.U)
    }
  }
}


// Test SLT operation
class ALUSltTest extends AnyFlatSpec with ChiselScalatestTester {
  "ALU_SLT_Tester" should "test SLT operation" in {
    test(new ALU).withAnnotations(Seq(WriteVcdAnnotation)) { dut =>
      dut.clock.setTimeout(0)

      // test 1: both operands are zero -  0 < 0 = false
      dut.io.operandA.poke(0.U)
      dut.io.operandB.poke(0.U)
      dut.io.operation.poke(ALUOp.SLT)
      dut.io.aluResult.expect(0.U)

      // test 2: positive numbers -  10 < 20 = true
      dut.io.operandA.poke(10.U)
      dut.io.operandB.poke(20.U)
      dut.io.operation.poke(ALUOp.SLT)
      dut.io.aluResult.expect(1.U)

      // test 3: positive numbers - 20 < 10 = false
      dut.io.operandA.poke(20.U)
      dut.io.operandB.poke(10.U)
      dut.io.operation.poke(ALUOp.SLT)
      dut.io.aluResult.expect(0.U)

      // test 4: negative number compared with positive number - -1 < 1 = true
      dut.io.operandA.poke(4294967295L.U)
      dut.io.operandB.poke(1.U)
      dut.io.operation.poke(ALUOp.SLT)
      dut.io.aluResult.expect(1.U)

      // test 5: positive number compared with negative number -  1 < -1 = false
      dut.io.operandA.poke(1.U)
      dut.io.operandB.poke(4294967295L.U)
      dut.io.operation.poke(ALUOp.SLT)
      dut.io.aluResult.expect(0.U)

      // test 6:minimum signed integer compared with maximum signed integer
      // -2147483648 < 2147483647 = true
      dut.io.operandA.poke(2147483648L.U)
      dut.io.operandB.poke(2147483647L.U)
      dut.io.operation.poke(ALUOp.SLT)
      dut.io.aluResult.expect(1.U)

    }
  }
}

// Test SLTU operation
class ALUSltuTest extends AnyFlatSpec with ChiselScalatestTester {
  "ALU_SLTU_Tester" should "test SLTU operation" in {
    test(new ALU).withAnnotations(Seq(WriteVcdAnnotation)) { dut =>
      dut.clock.setTimeout(0)

      // test 1: both operands are zero - 0 < 0 = false
      dut.io.operandA.poke(0.U)
      dut.io.operandB.poke(0.U)
      dut.io.operation.poke(ALUOp.SLTU)
      dut.io.aluResult.expect(0.U)

      // test 2: A is smaller than B - 10 < 20 = true
      dut.io.operandA.poke(10.U)
      dut.io.operandB.poke(20.U)
      dut.io.operation.poke(ALUOp.SLTU)
      dut.io.aluResult.expect(1.U)

      // test 3: A is greater than B - 20 < 10 = false
      dut.io.operandA.poke(20.U)
      dut.io.operandB.poke(10.U)
      dut.io.operation.poke(ALUOp.SLTU)
      dut.io.aluResult.expect(0.U)

      // test 4: maximum unsigned value - 4294967295 < 1 = false
      dut.io.operandA.poke(4294967295L.U)
      dut.io.operandB.poke(1.U)
      dut.io.operation.poke(ALUOp.SLTU)
      dut.io.aluResult.expect(0.U)

      // test 5:maximum unsigned  - value 1 < 4294967295 = true
      dut.io.operandA.poke(1.U)
      dut.io.operandB.poke(4294967295L.U)
      dut.io.operation.poke(ALUOp.SLTU)
      dut.io.aluResult.expect(1.U)

      // test 6: 2147483648 < 2147483647 = false 
      dut.io.operandA.poke(2147483648L.U)
      dut.io.operandB.poke(2147483647L.U)
      dut.io.operation.poke(ALUOp.SLTU)
      dut.io.aluResult.expect(0.U)

    }
  }
}

