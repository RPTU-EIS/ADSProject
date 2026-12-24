// ADS I Class Project
// Assignment 02: Arithmetic Logic Unit and UVM Testbench
//
// Chair of Electronic Design Automation, RPTU University Kaiserslautern-Landau
// File created on 09/21/2025 by Tharindu Samarakoon (gug75kex@rptu.de)
// File updated on 10/31/2025 by Tobias Jauch (tobias.jauch@rptu.de)

`include "uvm_macros.svh"
import uvm_pkg::*;
import alu_tb_config_pkg::*;

class alu_seq_item extends uvm_sequence_item;

    //ToDo: define the fields of the sequence item
    // This item represents one ALU operation sent by the testbench.
    // These fields hold its two inputs and selected operation.
    // The rand keyword lets UVM choose new values during randomization.
    rand bit [31:0] operandA;
    rand bit [31:0] operandB;
    rand ALUOp operation;

    // The scoreboard records the result produced by the design here.
    // This field is not randomized because it stores an observed result.
    bit [31:0] aluResult;

    //ToDo: register the class with the factory
    // Register this class with the UVM factory so other UVM components can
    // create it by type. The field macros also let UVM print, copy, and
    // compare the values stored in an item.
    `uvm_object_utils_begin(alu_seq_item)
         // Register each 32-bit operand as an ordinary integer field.
         `uvm_field_int(operandA, UVM_ALL_ON)
         `uvm_field_int(operandB, UVM_ALL_ON)
         // Register the operation as an enum and keep its ALUOp type.
         `uvm_field_enum(ALUOp, operation, UVM_ALL_ON)
         // Include the recorded result in UVM object operations.
         `uvm_field_int(aluResult, UVM_ALL_ON)
    `uvm_object_utils_end

    //ToDo: add constraint for operation field

      // Limit random choices to operations supported by this ALU.
      // This prevents tests from generating an unsupported enum value.
      constraint aluOp_constraint {
        operation inside {
          ADD,
          SUB,
          AND,
          OR,
          XOR,
          SLL,
          SRL,
          SRA,
          SLT,
          SLTU,
          PASSB
        };
      }

    virtual function string convert2str();
        return $sformatf("operandA: 0x%0x, operandB: 0x%0x, operation: %0p, aluResult: 0x%0x", operandA, operandB, operation, aluResult);
    endfunction

    function new(string name = "alu_seq_item"); 
        super.new(name);
    endfunction   

endclass
