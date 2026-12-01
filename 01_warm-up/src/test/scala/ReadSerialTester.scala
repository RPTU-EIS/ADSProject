// ADS I Class Project
// Chisel Introduction
//
// Chair of Electronic Design Automation, RPTU in Kaiserslautern
// File created on 18/10/2022 by Tobias Jauch (@tojauch)

package readserial

import chisel3._
import chiseltest._
import org.scalatest.flatspec.AnyFlatSpec


/** 
  *read serial tester
  */
class ReadSerialTester extends AnyFlatSpec with ChiselScalatestTester {

  // Sends start bit + 8 data bits (MSB first). Ends one cycle after the last bit.
  def sendByte(dut: ReadSerial, byte: Int): Unit = {
    dut.io.rxd.poke(false.B)                 // start bit
    dut.clock.step()
    for (i <- 7 to 0 by -1) {
      dut.io.valid.expect(false.B)           // no valid while receiving
      dut.io.rxd.poke((((byte >> i) & 1) == 1).B)
      dut.clock.step()
    }
  }

  def idle(dut: ReadSerial, cycles: Int): Unit = {
    dut.io.rxd.poke(true.B)
    for (_ <- 0 until cycles) {
      dut.clock.step()
      dut.io.valid.expect(false.B)
    }
  }

  "ReadSerial" should "receive a single byte" in {
    test(new ReadSerial).withAnnotations(Seq(WriteVcdAnnotation)) { dut =>
      idle(dut, 3)
      sendByte(dut, 0xB2)                    // 10110010
      dut.io.valid.expect(true.B)            // the cycle right after the last bit
      dut.io.data.expect(0xB2.U)
      idle(dut, 3)                           // valid drops and stays low
    }
  }

  it should "receive back-to-back bytes" in {
    test(new ReadSerial).withAnnotations(Seq(WriteVcdAnnotation)) { dut =>
      idle(dut, 2)
      sendByte(dut, 0xA5)
      dut.io.valid.expect(true.B)
      dut.io.data.expect(0xA5.U)
      sendByte(dut, 0x3C)                    // start bit sent in the same cycle valid is high
      dut.io.valid.expect(true.B)
      dut.io.data.expect(0x3C.U)
      idle(dut, 2)
    }
  }

  it should "handle all-zero and all-one bytes" in {
    test(new ReadSerial) { dut =>
      idle(dut, 2)
      sendByte(dut, 0x00)
      dut.io.valid.expect(true.B); dut.io.data.expect(0x00.U)
      sendByte(dut, 0xFF)
      dut.io.valid.expect(true.B); dut.io.data.expect(0xFF.U)
      idle(dut, 2)
    }
  }
}