package io.github.mbarekdevlab.kafka.producer

import java.util.Properties
import org.apache.kafka.clients.producer.{KafkaProducer, ProducerConfig, ProducerRecord}
import org.apache.kafka.common.serialization.StringSerializer
import scala.util.Using

object ProducerApp:
  private val KafkaHost = "localhost:9092"
  private val Topic = "fancy-topic"

  def main(args: Array[String]): Unit =
    val props = Properties()
    props.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, KafkaHost)

    Using.resource(KafkaProducer(props, StringSerializer(), StringSerializer())) { producer =>
      Iterator.from(0).foreach { i =>
        val value = s"message #$i"
        // get() waits for the broker, like Sarama's SyncProducer
        val meta = producer.send(ProducerRecord(Topic, i.toString, value)).get()
        println(s"Sent message: $value, partition: ${meta.partition}, offset: ${meta.offset}")
        Thread.sleep(1000)
      }
    }
