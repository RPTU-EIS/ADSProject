// ADS I Class Project
// Chisel Introduction
//
// Chair of Electronic Design Automation, RPTU in Kaiserslautern
// File created on 18/10/2022 by Tobias Jauch (@tojauch)

package readserial

import chisel3._
import chisel3.util._


/** controller class */
class Controller extends Module{

  val io = IO(new Bundle {
    //TODO: Define IO ports of a the component as stated in the documentation
      val rxd = Input(Bool())
      val counterDone = Input(Bool())

      val clearCounter = Output(Bool())
      val incrementCounter = Output(Bool())
      val shiftEnable = Output(Bool())
      val valid = Output(Bool())
    })

  // internal variables
  // TODO: Define internal variables (registers and/or wires), if needed

    val idle :: receiving :: done :: Nil = Enum(3) //finite state defination
    val state = RegInit(idle) //current state or variable which always remembers which state we are in

  // state machine
  // TODO: Describe functionality if the controller as a state machine
    when(state === idle) {
      when(!io.rxd) {
        state := receiving
      }
    }.elsewhen(state === receiving) {
      when(io.counterDone) {
        state := done // the 8th bit is shifted in during this same cycle, so valid comes right after it
      }
    }.elsewhen(state === done) {
      // a new transmission may follow immediately: if rxd is 0 here, it is the next start bit
      state := Mux(!io.rxd, receiving, idle)
    }
  // Control outputs
  io.clearCounter := (state === idle || state === done) && !io.rxd // start bit seen (also right after a byte)
  io.incrementCounter := state === receiving
  io.shiftEnable := state === receiving
  io.valid := state === done

}


/** counter class
 * helps us keep track of how many bits have come, but adding 1 everytime we shiftin a new bit
*/
class Counter extends Module {
  val io = IO(new Bundle {
    val clear     = Input(Bool()) //reset counter to zero
    val increment = Input(Bool()) //increase the counter by one.
    val done      = Output(Bool()) //tells the Controller that the 8th bit is being received in this cycle.
  })

  val count = RegInit(0.U(4.W)) //counts 0..8, so we need 4 bits (8 is binary 1000)

  when(io.clear) {
    count := 0.U
  }.elsewhen(io.increment) {
    count := count + 1.U //adds one to the current counter value on the next clock.
  }

  // count = 7 means 7 bits are already stored and the 8th (last) bit is on rxd right now.
  // Signalling here (instead of at 8) lets valid go high in the cycle right after the last bit.
  io.done := count === 7.U
}

/** shift register class */
class ShiftRegister extends Module {

  val io = IO(new Bundle {
    val rxd    = Input(Bool()) // incoming serial bit, at =0 start, move to receving
    val enable = Input(Bool()) // tells the register when to shift
    val data   = Output(UInt(8.W)) //final output (8bit data)
  })

  // Store the received bits
  /*
  RegInit = a register with initial values
  0.U = unsigned hardware integer with value 0
  8.W = 8 bits wide.
  */
  val reg = RegInit(0.U(8.W))

  // Shift left and insert the incoming bit
  when(io.enable) {
    /*
    #reg(6,0)
    reg had 8bit (0-7), reg(6,0) tells us to consider from bit 6 to bit 0
    eg if the bit is 10011001, reg(6,0) gives 0011001 (ignores the leftmost bit)

    #Cat() = concatenate, adds io.rxd to the right of reg.
    since reg is defined as 8 bit wide, reg(6,0) is 7 bit and io.rxd addsand becomes 8 bit
    */
    reg := Cat(reg(6, 0), io.rxd)
  }

  // Connect register to output
  io.data := reg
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
      val data = Output(UInt(8.W))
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
  // Counter connections
  counter.io.clear := controller.io.clearCounter
  counter.io.increment := controller.io.incrementCounter

  // Controller connections
  controller.io.counterDone := counter.io.done
  controller.io.rxd := io.rxd

  // ShiftRegister connections
  shiftRegister.io.rxd := io.rxd
  shiftRegister.io.enable := controller.io.shiftEnable

  // External outputs
  io.data := shiftRegister.io.data
  io.valid := controller.io.valid
  // global I/O
  /*
   * TODO: Describe output behaviour based on the input values and the internal signals
   */

}