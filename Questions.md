1️⃣ What is a Kafka Producer?
Answer:-A Kafka Producer is a client application that publishes messages (events) to Kafka topics. Producers send records to Kafka brokers, which store them in partitions of a topic.
In microservices architecture, producers are used to publish events asynchronously so other services can consume them.

2️⃣ How does a Kafka Producer send messages?
Producer flow:

Producer
↓
Serialize message
↓
Partition selection
↓
Send to Kafka broker
↓
Broker stores in topic partition

Producer uses TCP connection to send records to the broker.