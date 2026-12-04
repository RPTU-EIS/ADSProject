// ADS I Class Project
// Chisel Introduction
//
// Chair of Electronic Design Automation, RPTU in Kaiserslautern
// File created on 18/10/2022 by Tobias Jauch (@tojauch)

package readserial

import chisel3._
import chisel3.util._
import chisel3.experimental.ChiselEnum  

/** controller class */
class Controller extends Module{
  
  val io = IO(new Bundle {
    /* 
     * TODO: Define IO ports of a the component as stated in the documentation
     */
     val rxd = Input(Bool())
     val cnt_s = Input(Bool())
     
     val cnt_en = Output(Bool())
     val valid = Output(Bool())
    })

  // internal variables
  /* 
   * TODO: Define internal variables (registers and/or wires), if needed
   */
   object States extends ChiselEnum {
    val ready,busy = Value
    }
    
   val state = RegInit(States.ready) 
   val temp_valid = RegInit(false.B)
   
   //io.cnt_en := false.B

  // state machine
  /* 
   * TODO: Describe functionality if the controller as a state machine
   */
   switch(state){
     is(States.ready){
       when(!io.rxd){
         state := States.busy 
       }.otherwise{
         state := States.ready
       }
       temp_valid := false.B
     }
     is(States.busy){
       when(io.cnt_s){
         state := States.ready
         temp_valid := true.B
       }.otherwise{
         state := States.busy
       }
     }
   }
   
   io.cnt_en := Mux((state === States.ready) && (io.rxd === false.B), true.B, false.B)
   io.valid := temp_valid
}


/** counter class */
class Counter extends Module{
  
  val io = IO(new Bundle {
    /* 
     * TODO: Define IO ports of a the component as stated in the documentation
     */
    val cnt_en = Input(Bool())
    val cnt_s = Output(Bool())
    })

  // internal variables
  /* 
   * TODO: Define internal variables (registers and/or wires), if needed
   */
  val count = RegInit(0.U(3.W))

  object States extends ChiselEnum {
    val idle,counting = Value
    }

  val state = RegInit(States.idle)
  //io.cnt_s := false.B 
  // state machine
  /* 
   * TODO: Describe functionality if the counter as a state machine
   */
  switch(state){

    is(States.idle){
      when(io.cnt_en){
        state := States.counting
        count := 0.U
        //io.cnt_s := false.B
      }
    }

    is(States.counting){
      when(count === 7.U){
        state := States.idle
        //io.cnt_s := true.B
      } .otherwise{
        count := count + 1.U
      }
  }
  }
  
  io.cnt_s := Mux((state === States.counting) && (count === 7.U), true.B, false.B)

}

/** shift register class */
class ShiftRegister extends Module{
  
  val io = IO(new Bundle {
    /* 
     * TODO: Define IO ports of a the component as stated in the documentation
     */
     val rxd = Input(Bool())
     val data = Output(UInt(8.W))
    })

  // internal variables
  /* 
   * TODO: Define internal variables (registers and/or wires), if needed
   */
   val data_temp = RegInit(0.U(8.W))

  // functionality
  /* 
   * TODO: Describe functionality if the shift register
   */
   data_temp := Cat(data_temp(6, 0), io.rxd)
   io.data := data_temp
}

/** 
  * The last warm-up task deals with a more complex component. Your goal is to design a serial receiver.
  * It scans an input line (“serial bus”) named rxd for serial transmissions of data bytes. A transmission 
  * begins with a start bit ‘0’ followed by 8 data bits. The most significant bit (MSB) is transmitted first. 
  * There is no parity bit and no stop bit. After the last data bit has been transferred a new transmission 
  * (beginning with a start bit, ‘0’) may immediately follow. If there is no new transmission the bus line 
  * goes high (‘1’, this is considered the “idle” bus signal). In this case the receiver waits until the next 
  * transmission begins. The outputs of the design are an 8-bit parallel data signal and a valid signal. 
  * The valid signal goes high (‘1’) for one clock cycle after the last serial bit has been transmitted, 
  * indicating that a new data byte is ready.
  */
  
class ReadSerial extends Module{
  
  val io = IO(new Bundle {
    /* 
     * TODO: Define IO ports of a the component as stated in the documentation
     */
     val rxd = Input(Bool())
     val data  = Output(UInt(8.W))
     val valid = Output(Bool())
     
     
    })


  // instanciation of modules
  /* 
   * TODO: Instanciate the modules that you need
   */
   val controller = Module(new Controller)
   val counter = Module(new Counter)
   val shiftRegister = Module(new ShiftRegister)

  // connections between modules
  /* 
   * TODO: connect the signals between the modules
   */
   controller.io.rxd := io.rxd
   controller.io.cnt_s := counter.io.cnt_s
   
   counter.io.cnt_en := controller.io.cnt_en
   shiftRegister.io.rxd := io.rxd

  // global I/O 
  /* 
   * TODO: Describe output behaviour based on the input values and the internal signals
   */
   io.data := shiftRegister.io.data
   io.valid := controller.io.valid

}
