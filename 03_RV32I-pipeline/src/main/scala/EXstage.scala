// ADS I Class Project
// Pipelined RISC-V Core - EX Stage
//
// Chair of Electronic Design Automation, RPTU in Kaiserslautern
// File created on 01/09/2026 by Tobias Jauch (@tojauch)

/*
Instruction Execute (EX) Stage: ALU operations and exception detection

Instantiated Modules:
    ALU: Integrate your module from Assignment02 for arithmetic/logical operations

ALU Interface:
    alu.io.operandA: first operand input
    alu.io.operandB: second operand input
    alu.io.operation: operation code controlling ALU function
    alu.io.aluResult: computation result output

Internal Signals:
    Map uopc codes to ALUOp values

Functionality:
    Map instruction uop to ALU operation code
    Pass operands to ALU
    Output results to pipeline

Outputs:
    aluResult: computation result from ALU
    exception: pass exception flag
*/

package core_tile

import chisel3._
import chisel3.util._
import Assignment02.{ALU, ALUOp}
import uopc._

// -----------------------------------------
// Execute Stage
// -----------------------------------------

//ToDo: Add your implementation according to the specification above here
class EX extends Module {
  val io = IO(new Bundle {
    // Inputs from ID stage / ID barrier
    val inUOP = Input(uopc())
    val inOperandA = Input(UInt(32.W))
    val inOperandB = Input(UInt(32.W))
    val inXcptInvalid = Input(Bool())

    // Outputs to EX barrier
    val aluResult = Output(UInt(32.W))
    val exception = Output(Bool())
  })

  // Instantiate Assignment 02 ALU
  val alu = Module(new ALU)

  // Connect operands
  alu.io.operandA := io.inOperandA
  alu.io.operandB := io.inOperandB

  // Default ALU operation
  alu.io.operation := ALUOp.PASSB

  // Map processor micro-operations to ALU operations
  switch(io.inUOP) {

    is(uopc.ADD)  { alu.io.operation := ALUOp.ADD }
    is(uopc.ADDI) { alu.io.operation := ALUOp.ADD }

    is(uopc.SUB)  { alu.io.operation := ALUOp.SUB }

    is(uopc.AND)  { alu.io.operation := ALUOp.AND }
    is(uopc.ANDI) { alu.io.operation := ALUOp.AND }

    is(uopc.OR)   { alu.io.operation := ALUOp.OR }
    is(uopc.ORI)  { alu.io.operation := ALUOp.OR }

    is(uopc.XOR)  { alu.io.operation := ALUOp.XOR }
    is(uopc.XORI) { alu.io.operation := ALUOp.XOR }

    is(uopc.SLL)  { alu.io.operation := ALUOp.SLL }
    is(uopc.SLLI) { alu.io.operation := ALUOp.SLL }

    is(uopc.SRL)  { alu.io.operation := ALUOp.SRL }
    is(uopc.SRLI) { alu.io.operation := ALUOp.SRL }

    is(uopc.SRA)  { alu.io.operation := ALUOp.SRA }
    is(uopc.SRAI) { alu.io.operation := ALUOp.SRA }

    is(uopc.SLT)  { alu.io.operation := ALUOp.SLT }
    is(uopc.SLTI) { alu.io.operation := ALUOp.SLT }

    is(uopc.SLTU)  { alu.io.operation := ALUOp.SLTU }
    is(uopc.SLTIU) { alu.io.operation := ALUOp.SLTU }

    is(uopc.NOP) { alu.io.operation := ALUOp.PASSB }
  }

  // Forward ALU result
  io.aluResult := alu.io.aluResult

  // Forward exception flag
  io.exception := io.inXcptInvalid
}
