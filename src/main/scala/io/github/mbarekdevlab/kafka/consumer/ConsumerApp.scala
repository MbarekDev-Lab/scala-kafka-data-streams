package io.github.mbarekdevlab.kafka.consumer

import java.time.{Duration, LocalTime}
import java.time.format.DateTimeFormatter
import java.util.Properties
import org.apache.kafka.clients.consumer.{ConsumerConfig, KafkaConsumer}
import org.apache.kafka.common.errors.WakeupException
import org.apache.kafka.common.serialization.StringDeserializer
import scala.jdk.CollectionConverters.*
import scala.util.{Random, Using}

object ConsumerApp:
  private val KafkaHost = "localhost:9092"
  private val Topic = "fancy-topic"
  private val GroupName = "consumer-group1"
  private val TimeFormat = DateTimeFormatter.ofPattern("ss:SSS")

  def main(args: Array[String]): Unit =
    val props = Properties()
    props.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, KafkaHost)
    props.put(ConsumerConfig.GROUP_ID_CONFIG, GroupName)

    Using.resource(KafkaConsumer(props, StringDeserializer(), StringDeserializer())) { consumer =>
      val mainThread = Thread.currentThread()
      sys.addShutdownHook {
        consumer.wakeup()
        mainThread.join()
      }

      consumer.subscribe(java.util.List.of(Topic))
      println(s"Listening to topic $Topic...")

      try
        while true do
          for msg <- consumer.poll(Duration.ofSeconds(10)).asScala do
            println(s"Consumed message: ${msg.value} partition ${msg.partition} at ${LocalTime.now.format(TimeFormat)}")
            Thread.sleep(Random.nextInt(100))
      catch case _: WakeupException => println("Shutting down consumer...")
    }
