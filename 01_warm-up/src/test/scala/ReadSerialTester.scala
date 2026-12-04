// ADS I Class Project
// Chisel Introduction
//
// Chair of Electronic Design Automation, RPTU in Kaiserslautern
// File created on 18/10/2022 by Tobias Jauch (@tojauch)

/*package readserial

import chisel3._
import chiseltest._
import org.scalatest.flatspec.AnyFlatSpec


/** 
  *read serial tester
  */
class ReadSerialTester extends AnyFlatSpec with ChiselScalatestTester {

  "ReadSerial" should "work" in {
    test(new ReadSerial).withAnnotations(Seq(WriteVcdAnnotation)) { dut =>

        /*dut.io.rxd.poke(...)
         *dut.clock.step(...)
         *dut.io.valid.expect(...)
         *dut.io.data.expect("b11111111".U) 
         *...
         *TODO: Add your testcases here
         */
        }
    } 
}
*/

// ADS I Class Project
// Read Serial Tester

/*package readserial

import chisel3._
import chiseltest._
import org.scalatest.flatspec.AnyFlatSpec

class ReadSerialTester extends AnyFlatSpec with ChiselScalatestTester {

  "ReadSerial" should "receive serial data correctly" in {
    test(new ReadSerial).withAnnotations(Seq(WriteVcdAnnotation)) { dut =>

      // --------------------------------
      // 1. Reset
      // --------------------------------

      dut.reset.poke(true.B)
      dut.io.rxd.poke(true.B)

      dut.clock.step(1)

      dut.reset.poke(false.B)

      // Initially, valid should be low
      dut.io.valid.expect(false.B)

      // --------------------------------
      // 2. Testcase: Receive 0xA5
      // --------------------------------

      // Start bit
      dut.io.rxd.poke(false.B)
      dut.clock.step(1)

      // Send 8 data bits, MSB first
      val data = 0xA5

      for (i <- 7 to 0 by -1) {
        val bit = ((data >> i) & 1) == 1

        dut.io.rxd.poke(bit.B)
        dut.clock.step(1)
      }

      // Check received parallel data
      dut.io.data.expect(data.U(8.W))

      // Valid should be high after the eighth data bit
      dut.io.valid.expect(true.B)

      // --------------------------------
      // 3. Check valid pulse
      // --------------------------------

      // Bus returns to idle
      dut.io.rxd.poke(true.B)
      dut.clock.step(1)

      // Valid should return to zero
      dut.io.valid.expect(false.B)

      // --------------------------------
      // 4. Testcase: Receive 0x3C
      // --------------------------------

      // Start bit
      dut.io.rxd.poke(false.B)
      dut.clock.step(1)

      val data2 = 0x3C

      // Send 8 data bits, MSB first
      for (i <- 7 to 0 by -1) {
        val bit = ((data2 >> i) & 1) == 1

        dut.io.rxd.poke(bit.B)
        dut.clock.step(1)
      }

      // Check received data
      dut.io.data.expect(data2.U(8.W))
      dut.io.valid.expect(true.B)

      // Check valid goes low again
      dut.io.rxd.poke(true.B)
      dut.clock.step(1)

      dut.io.valid.expect(false.B)

      println("ReadSerial test completed successfully!")

    }
  }
}
*/
package readserial

import chisel3._
import chiseltest._
import org.scalatest.flatspec.AnyFlatSpec

class ReadSerialTester extends AnyFlatSpec with ChiselScalatestTester {

  "ReadSerial" should "receive serial data correctly" in {

    test(new ReadSerial).withAnnotations(Seq(WriteVcdAnnotation)) { dut =>

      // Helper function to transmit one byte
      // Transmission format: start bit (0), followed by 8 data bits (MSB first)

      def sendByte(value: Int): Unit = {

        // Send start bit
        dut.io.rxd.poke(false.B)
        dut.clock.step(1)

        // Valid must remain low after the start bit
        dut.io.valid.expect(false.B)

        // Send 8 data bits, MSB first
        for (i <- 7 to 0 by -1) {

          val bit = ((value >> i) & 1) == 1

          dut.io.rxd.poke(bit.B)
          dut.clock.step(1)

          // Valid must remain low until the eighth bit
          if (i != 0) {
            dut.io.valid.expect(false.B)
          }
        }

        // Check received byte
        dut.io.data.expect(value.U(8.W))

        // Valid must be high after receiving all 8 bits
        dut.io.valid.expect(true.B)
      }

      // ------------------------------------------------
      // TEST 1: Reset
      // ------------------------------------------------

      dut.reset.poke(true.B)
      dut.io.rxd.poke(true.B)
      dut.clock.step(1)
      dut.reset.poke(false.B)

      dut.io.valid.expect(false.B)
      dut.io.data.expect(0.U(8.W))


      // ------------------------------------------------
      // TEST 2: Idle condition
      // ------------------------------------------------

      dut.io.rxd.poke(true.B)

      for (i <- 0 until 5) {
        dut.clock.step(1)
        dut.io.valid.expect(false.B)
      }


      // ------------------------------------------------
      // TEST 3: Basic data reception
      // ------------------------------------------------

      sendByte(0xA5)  // 10100101


      // ------------------------------------------------
      // TEST 4: All zeros
      // ------------------------------------------------

      sendByte(0x00)  // 00000000


      // ------------------------------------------------
      // TEST 5: All ones
      // ------------------------------------------------

      sendByte(0xFF)  // 11111111


      // ------------------------------------------------
      // TEST 6: Alternating bit patterns
      // ------------------------------------------------

      sendByte(0xAA)  // 10101010
      sendByte(0x55)  // 01010101


      // ------------------------------------------------
      // TEST 7: Back-to-back transmissions
      // ------------------------------------------------

      // No idle cycle between these two bytes
      sendByte(0x96)
      sendByte(0x69)


      // ------------------------------------------------
      // TEST 8: Valid signal returns low
      // ------------------------------------------------

      dut.io.rxd.poke(true.B)
      dut.clock.step(1)

      dut.io.valid.expect(false.B)


      // ------------------------------------------------
      // TEST 9: Reset during incomplete transmission
      // ------------------------------------------------

      // Start a new transmission
      dut.io.rxd.poke(false.B)
      dut.clock.step(1)

      // Send only three data bits
      dut.io.rxd.poke(true.B)
      dut.clock.step(1)

      dut.io.rxd.poke(false.B)
      dut.clock.step(1)

      dut.io.rxd.poke(true.B)
      dut.clock.step(1)

      // Assert reset before the byte is complete
      dut.reset.poke(true.B)
      dut.clock.step(1)

      dut.reset.poke(false.B)
      dut.io.rxd.poke(true.B)

      // Check that the receiver has returned to its initial state
      dut.io.valid.expect(false.B)
      dut.io.data.expect(0.U(8.W))


      // ------------------------------------------------
      // TEST 10: Receiver works after reset
      // ------------------------------------------------

      sendByte(0xC3)

      println("All ReadSerial tests completed successfully!")
    }
  }
}
