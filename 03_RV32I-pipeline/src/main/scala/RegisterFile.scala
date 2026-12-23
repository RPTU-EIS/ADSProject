// ADS I Class Project
// Pipelined RISC-V Core - Register File
//
// Chair of Electronic Design Automation, RPTU in Kaiserslautern
// File created on 01/09/2026 by Tobias Jauch (@tojauch)

package core_tile

import chisel3._

/*
Register File Module: 32x32-bit dual-read single-write register file

Memory:
    regFile: Register file according to the RISC-V 32I specification

Ports:
    req_1, resp_1: first read port
        req_1.addr: read address for register x[0-31]
        resp_1.data: register data output
    req_2, resp_2: second read port
        req_2.addr: read address for register x[0-31]
        resp_2.data: register data output
    req_3: write port
        req_3.addr: write destination address
        req_3.data: data to write
        req_3.wr_en: write enable signal

Functionality:
    Two read ports allow simultaneous reading of two operands
    Synchronous write updates register if wr_en is asserted
*/

// -----------------------------------------
// Register File
// -----------------------------------------

class regFileReadReq extends Bundle {
    //ToDo: implement bundle for read request
    val addr = UInt(5.W)     //Address input to determin read register
}

class regFileReadResp extends Bundle {
    //ToDo: implement bundle for read response
    val data = UInt(32.W)    //output data
}

class regFileWriteReq extends Bundle {
    //ToDo: implement bundle for write request
    val addr = UInt(5.W)       //Address input to determin write destination
    val data = UInt(32.W)      //Data input to write on destinatio
    val wr_en = Bool()         // write enable signal
}

class regFile extends Module {
  val io = IO(new Bundle {
    //ToDo: Add I/O ports
    // Read port 1
    val req_1 = Input(new regFileReadReq)     //Address input to determine read register1 
    val resp_1 = Output(new regFileReadResp)  // register 1 output data
     // Read port 2                                         
    val req_2 = Input(new regFileReadReq)     //Address inputs to determin read register2
    val resp_2 = Output(new regFileReadResp)   //register 2 output data
    // Write port
    val req_3 = Input(new regFileWriteReq)     //the write request addr, data, write enable
})

//ToDo: Add your implementation according to the specification above here

    // 32 registers, each 32 bits wide
    val regFile = Reg(Vec(32, UInt(32.W)))
    // initialze register#0 with value zero
    regFile(0) := 0.U

    //read operation
    io.resp_1.data := regFile(io.req_1.addr)
    io.resp_2.data := regFile(io.req_2.addr)

    //write operation, and prevent writing on register#0
    when(io.req_3.wr_en && io.req_3.addr =/= 0){
        regFile(io.req_3.addr) := io.req_3.data
    }

}
